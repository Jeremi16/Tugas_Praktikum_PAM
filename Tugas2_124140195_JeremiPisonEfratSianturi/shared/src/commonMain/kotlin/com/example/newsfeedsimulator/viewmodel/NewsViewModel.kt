package com.example.newsfeedsimulator.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.newsfeedsimulator.model.Berita
import com.example.newsfeedsimulator.model.BeritaTampil
import com.example.newsfeedsimulator.model.Kategori
import com.example.newsfeedsimulator.repository.NewsRepository
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.Job
import kotlinx.coroutines.async
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.filter
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.launch

data class DetailState(
    val loading: Boolean = false,
    val berita: Berita? = null,
    val komentar: Int = 0,
    val error: String? = null
)

class NewsViewModel(private val repo: NewsRepository = NewsRepository()) : ViewModel() {

    private val _feed = MutableStateFlow<List<BeritaTampil>>(emptyList())
    val feed: StateFlow<List<BeritaTampil>> = _feed.asStateFlow()

    private val _filter = MutableStateFlow<Kategori?>(null)
    val filter: StateFlow<Kategori?> = _filter.asStateFlow()

    // StateFlow jumlah berita yang sudah dibaca
    private val _jumlahDibaca = MutableStateFlow(0)
    val jumlahDibaca: StateFlow<Int> = _jumlahDibaca.asStateFlow()

    private val _detail = MutableStateFlow(DetailState())
    val detail: StateFlow<DetailState> = _detail.asStateFlow()

    private val _error = MutableStateFlow<String?>(null)
    val error: StateFlow<String?> = _error.asStateFlow()

    private val sudahDibaca = mutableSetOf<Int>()
    private var urutan = 0
    private var feedJob: Job? = null
    private var detailJob: Job? = null

    init { mulaiFeed() }

    private fun mulaiFeed() {
        feedJob?.cancel()
        feedJob = viewModelScope.launch {
            repo.beritaStream()
                .onEach { println("Berita masuk: ${it.judul}") }        // logging
                .filter { _filter.value == null || it.kategori == _filter.value } // filter kategori
                .map { b ->                                               // transform
                    urutan++
                    BeritaTampil(b.id, b.judul.uppercase(), b.kategori, b.ringkasan, urutan)
                }
                .catch { e -> _error.value = "Feed error: ${e.message}" } // error handling
                .collect { item -> _feed.value = (listOf(item) + _feed.value).take(20) }
        }
    }

    fun pilihKategori(k: Kategori?) {
        if (_filter.value == k) return
        _filter.value = k
        _feed.value = emptyList()
        mulaiFeed()
    }

    fun bukaDetail(id: Int) {
        detailJob?.cancel()
        detailJob = viewModelScope.launch {
            _detail.value = DetailState(loading = true)
            try {
                val beritaDef = async { repo.ambilDetail(id) }
                val komentarDef = async { repo.ambilJumlahKomentar(id) }
                val berita = beritaDef.await()
                val komentar = komentarDef.await()
                _detail.value = DetailState(berita = berita, komentar = komentar)
                if (sudahDibaca.add(id)) _jumlahDibaca.value += 1
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                _detail.value = DetailState(error = e.message)
            }
        }
    }

    fun tutupDetail() {
        detailJob?.cancel()
        _detail.value = DetailState()
    }
}

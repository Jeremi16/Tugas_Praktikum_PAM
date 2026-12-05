package com.example.newsfeedsimulator.repository

import com.example.newsfeedsimulator.data.NewsDataSource
import com.example.newsfeedsimulator.model.Berita
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow

class NewsRepository {

    fun beritaStream(): Flow<Berita> = NewsDataSource.streamBerita()

    /** Simulasi ambil detail berita (seolah dari server). */
    suspend fun ambilDetail(id: Int): Berita {
        delay(1200)
        return NewsDataSource.cari(id) ?: error("Berita id=$id tidak ditemukan")
    }

    /** Simulasi ambil jumlah komentar, dijalankan paralel dengan ambilDetail. */
    suspend fun ambilJumlahKomentar(id: Int): Int {
        delay(800)
        return id * 7 % 50 + 3
    }
}

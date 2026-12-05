package com.example.newsfeedsimulator.ui

import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.newsfeedsimulator.model.Kategori
import com.example.newsfeedsimulator.viewmodel.NewsViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FeedScreen(vm: NewsViewModel) {
    val feed by vm.feed.collectAsState()
    val filter by vm.filter.collectAsState()
    val dibaca by vm.jumlahDibaca.collectAsState()
    val error by vm.error.collectAsState()

    Scaffold(
        modifier = Modifier.safeDrawingPadding(),
        topBar = {
            TopAppBar(
                title = { Text("NewsFeedSimulator", fontWeight = FontWeight.Bold) },
                actions = {
                    AssistChip(onClick = {}, label = { Text("Dibaca: $dibaca") })
                    Spacer(Modifier.width(8.dp))
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primary,
                    titleContentColor = MaterialTheme.colorScheme.onPrimary
                )
            )
        }
    ) { pad ->
        Column(Modifier.padding(pad).fillMaxSize()) {
            Row(Modifier.horizontalScroll(rememberScrollState()).padding(8.dp)) {
                FilterChip(selected = filter == null, onClick = { vm.pilihKategori(null) }, label = { Text("Semua") })
                Kategori.entries.forEach { k ->
                    Spacer(Modifier.width(6.dp))
                    FilterChip(selected = filter == k, onClick = { vm.pilihKategori(k) }, label = { Text(k.label) })
                }
            }
            error?.let { Text(it, color = MaterialTheme.colorScheme.error, modifier = Modifier.padding(8.dp)) }
            if (feed.isEmpty()) {
                Box(Modifier.fillMaxWidth().padding(24.dp)) { Text("Menunggu berita masuk...") }
            }
            LazyColumn(contentPadding = PaddingValues(12.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                items(feed, key = { it.urutan }) { b ->
                    Card(Modifier.fillMaxWidth().clickable { vm.bukaDetail(b.id) }) {
                        Column(Modifier.padding(14.dp)) {
                            Text("#${b.urutan} • ${b.kategori.label}", style = MaterialTheme.typography.labelMedium,
                                color = MaterialTheme.colorScheme.secondary)
                            Text(b.judul, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.SemiBold)
                            Spacer(Modifier.height(4.dp))
                            Text(b.ringkasan, style = MaterialTheme.typography.bodyMedium)
                        }
                    }
                }
            }
        }
    }
}

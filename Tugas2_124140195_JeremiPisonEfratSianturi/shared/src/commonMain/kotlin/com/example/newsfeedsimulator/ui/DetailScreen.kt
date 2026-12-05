package com.example.newsfeedsimulator.ui

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.newsfeedsimulator.viewmodel.NewsViewModel

@Composable
fun DetailScreen(vm: NewsViewModel) {
    val state by vm.detail.collectAsState()
    Column(Modifier.fillMaxSize().safeDrawingPadding().padding(16.dp).verticalScroll(rememberScrollState())) {
        TextButton(onClick = { vm.tutupDetail() }) { Text("← Kembali") }
        when {
            state.loading -> Column(Modifier.fillMaxWidth().padding(40.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                CircularProgressIndicator()
                Spacer(Modifier.height(12.dp))
                Text("Memuat detail berita...")
            }
            state.error != null -> Text("Gagal: ${state.error}", color = MaterialTheme.colorScheme.error)
            state.berita != null -> {
                val b = state.berita!!
                Text(b.kategori.label, color = MaterialTheme.colorScheme.secondary)
                Text(b.judul, style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold)
                Text("Oleh ${b.penulis} • ${state.komentar} komentar", style = MaterialTheme.typography.labelMedium)
                HorizontalDivider(Modifier.padding(vertical = 12.dp))
                Text(b.isi, style = MaterialTheme.typography.bodyLarge)
            }
        }
    }
}

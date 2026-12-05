package com.example.newsfeedsimulator

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.graphics.Color
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.newsfeedsimulator.ui.DetailScreen
import com.example.newsfeedsimulator.ui.FeedScreen
import com.example.newsfeedsimulator.viewmodel.NewsViewModel

@Composable
fun App() {
    MaterialTheme(colorScheme = lightColorScheme(primary = Color(0xFF00695C), secondary = Color(0xFFFF8F00))) {
        val vm: NewsViewModel = viewModel { NewsViewModel() }
        val detail by vm.detail.collectAsState()
        if (detail.loading || detail.berita != null || detail.error != null) DetailScreen(vm) else FeedScreen(vm)
    }
}

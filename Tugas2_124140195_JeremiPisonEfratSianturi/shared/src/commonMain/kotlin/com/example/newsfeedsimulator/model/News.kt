package com.example.newsfeedsimulator.model

enum class Kategori(val label: String) {
    TEKNO("Tekno"),
    SPORT("Sport"),
    KAMPUS("Kampus"),
    BISNIS("Bisnis")
}

data class Berita(
    val id: Int,
    val judul: String,
    val kategori: Kategori,
    val ringkasan: String,
    val isi: String,
    val penulis: String
)

/** Model siap tampil hasil operator map(). */
data class BeritaTampil(
    val id: Int,
    val judul: String,
    val kategori: Kategori,
    val ringkasan: String,
    val urutan: Int
)

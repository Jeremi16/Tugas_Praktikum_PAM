package com.example.newsfeedsimulator.data

import com.example.newsfeedsimulator.model.Berita
import com.example.newsfeedsimulator.model.Kategori
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow

/** Data dummy lokal + Flow yang mengeluarkan satu berita tiap 2 detik. */
object NewsDataSource {

    val daftarBerita = listOf(
        Berita(1, "ITERA Resmikan Laboratorium IoT Baru", Kategori.KAMPUS,
            "Lab baru dilengkapi perangkat sensor dan mikrokontroler terbaru.",
            "Institut Teknologi Sumatera meresmikan laboratorium Internet of Things yang dapat digunakan mahasiswa Teknik Informatika dan Teknik Elektro untuk praktikum maupun riset tugas akhir.", "Redaksi Kampus"),
        Berita(2, "Kotlin Multiplatform Makin Populer", Kategori.TEKNO,
            "Banyak startup memakai KMP untuk berbagi logika Android dan iOS.",
            "Kotlin Multiplatform memungkinkan developer menulis logika bisnis sekali dan memakainya di Android maupun iOS. Compose Multiplatform juga sudah stabil untuk iOS sehingga UI pun dapat dibagikan.", "Tim Tekno"),
        Berita(3, "Bhayangkara FC Menang Tipis di Kandang", Kategori.SPORT,
            "Gol tunggal di menit 88 memastikan tiga poin.",
            "Pertandingan berlangsung alot sejak babak pertama. Gol tunggal di menit-menit akhir lewat sundulan memastikan kemenangan dan membawa tim naik ke papan tengah klasemen.", "Desk Olahraga"),
        Berita(4, "UMKM Kopi Lampung Tembus Pasar Ekspor", Kategori.BISNIS,
            "Kopi robusta Lampung dikirim ke Jepang dan Korea Selatan.",
            "Sejumlah pelaku UMKM kopi di Lampung berhasil menembus pasar ekspor setelah mengikuti program kurasi produk. Permintaan robusta premium terus naik setiap kuartal.", "Desk Ekonomi"),
        Berita(5, "Rilis Android Terbaru Fokus pada Privasi", Kategori.TEKNO,
            "Fitur izin sementara dan sandbox data diperluas.",
            "Versi Android terbaru menghadirkan kontrol privasi yang lebih ketat, termasuk izin akses sementara untuk lokasi dan foto, serta dashboard yang menampilkan aplikasi mana saja yang mengakses data.", "Tim Tekno"),
        Berita(6, "Mahasiswa IF Juara Hackathon Nasional", Kategori.KAMPUS,
            "Aplikasi pemantau banjir berbasis sensor raih juara satu.",
            "Tim mahasiswa Teknik Informatika meraih juara pertama hackathon nasional dengan aplikasi pemantau ketinggian air yang mengirim notifikasi dini kepada warga sekitar sungai.", "Redaksi Kampus"),
        Berita(7, "Timnas Voli Putri Lolos Semifinal", Kategori.SPORT,
            "Kemenangan 3-1 atas lawan kuat di perempat final.",
            "Timnas voli putri tampil disiplin dan unggul dalam servis serta blok. Pelatih menyebut konsistensi menjadi kunci menuju laga semifinal pekan depan.", "Desk Olahraga"),
        Berita(8, "Pembayaran QRIS Naik Dua Kali Lipat", Kategori.BISNIS,
            "Transaksi digital di pasar tradisional terus meningkat.",
            "Penggunaan QRIS di pasar tradisional meningkat dua kali lipat dibanding tahun lalu. Pedagang menilai pembayaran digital mempercepat transaksi dan mengurangi masalah uang kembalian.", "Desk Ekonomi")
    )

    /** Flow builder: emit satu berita lalu delay 2 detik, berputar terus. */
    fun streamBerita(): Flow<Berita> = flow {
        var i = 0
        while (true) {
            emit(daftarBerita[i % daftarBerita.size])
            i++
            delay(2000)
        }
    }

    fun cari(id: Int): Berita? = daftarBerita.firstOrNull { it.id == id }
}

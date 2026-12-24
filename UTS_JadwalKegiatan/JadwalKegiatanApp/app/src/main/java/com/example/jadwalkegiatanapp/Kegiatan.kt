package com.example.jadwalkegiatanapp

data class Kegiatan(
    val id: Int = 0,
    val judul: String,
    val catatan: String,
    val tanggal: Int,
    val bulan: Int,
    val tahun: Int,
    val jam: Int,
    val menit: Int
)
package com.faid.post4_339.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "warga")
data class Warga(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val nik: String,
    val nama: String,
    val tempatLahir: String,
    val tanggalLahir: String,
    val bulanLahir: String,
    val tahunLahir: String,
    val umur: String,
    val jenisKelamin: String,
    val kabupaten: String,
    val kecamatan: String,
    val kota: String,
    val rt: String,
    val rw: String,
    val alamat: String,
    val statusPernikahan: String,
    val golonganDarah: String
)

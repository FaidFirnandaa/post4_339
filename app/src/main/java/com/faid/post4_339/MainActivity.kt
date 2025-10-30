package com.faid.post4_339

import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.room.Room
import com.faid.post4_339.data.Warga
import com.faid.post4_339.data.WargaDatabase
import com.faid.post4_339.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private lateinit var db: WargaDatabase

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        db = Room.databaseBuilder(applicationContext, WargaDatabase::class.java, "warga_database")
            .allowMainThreadQueries()
            .build()

        val bulanList = listOf("Januari", "Februari", "Maret", "April", "Mei", "Juni", "Juli", "Agustus", "September", "Oktober", "November", "Desember")
        binding.spBulan.adapter = ArrayAdapter(this, android.R.layout.simple_spinner_dropdown_item, bulanList)

        val statusList = listOf("Belum Menikah", "Menikah", "Cerai Hidup", "Cerai Mati")
        binding.spStatus.adapter = ArrayAdapter(this, android.R.layout.simple_spinner_dropdown_item, statusList)

        val darahList = listOf("A", "B", "AB", "O")
        binding.spDarah.adapter = ArrayAdapter(this, android.R.layout.simple_spinner_dropdown_item, darahList)

        binding.btnSimpan.setOnClickListener { simpanData() }
        binding.btnReset.setOnClickListener {
            db.wargaDao().deleteAll()
            tampilkanData()
        }

        tampilkanData()
    }

    private fun simpanData() {
        val nik = binding.etNIK.text.toString()
        val nama = binding.etNama.text.toString()
        val tempat = binding.etTempatLahir.text.toString()
        val tanggal = binding.etTanggalLahir.text.toString()
        val bulan = binding.spBulan.selectedItem.toString()
        val tahun = binding.etTahunLahir.text.toString()
        val umur = binding.etUmur.text.toString()
        val gender = when {
            binding.rbLaki.isChecked -> "Laki-Laki"
            binding.rbPerempuan.isChecked -> "Perempuan"
            else -> ""
        }
        val kab = binding.etKabupaten.text.toString()
        val kec = binding.etKecamatan.text.toString()
        val kota = binding.etKota.text.toString()
        val rt = binding.etRT.text.toString()
        val rw = binding.etRW.text.toString()
        val alamat = binding.etAlamat.text.toString()
        val status = binding.spStatus.selectedItem.toString()
        val darah = binding.spDarah.selectedItem.toString()

        if (nik.isEmpty() || nama.isEmpty() || tempat.isEmpty() || tanggal.isEmpty() || tahun.isEmpty() || umur.isEmpty()
            || gender.isEmpty() || kab.isEmpty() || kec.isEmpty() || kota.isEmpty() || rt.isEmpty() || rw.isEmpty() || alamat.isEmpty()) {
            Toast.makeText(this, "Semua field wajib diisi!", Toast.LENGTH_SHORT).show()
            return
        }

        val warga = Warga(
            nik = nik,
            nama = nama,
            tempatLahir = tempat,
            tanggalLahir = tanggal,
            bulanLahir = bulan,
            tahunLahir = tahun,
            umur = umur,
            jenisKelamin = gender,
            kabupaten = kab,
            kecamatan = kec,
            kota = kota,
            rt = rt,
            rw = rw,
            alamat = alamat,
            statusPernikahan = status,
            golonganDarah = darah
        )

        db.wargaDao().insert(warga)
        Toast.makeText(this, "Data berhasil disimpan", Toast.LENGTH_SHORT).show()
        tampilkanData()
    }

    private fun tampilkanData() {
        val list = db.wargaDao().getAll()
        if (list.isEmpty()) {
            binding.tvOutput.text = "Belum ada data yang tersimpan."
        } else {
            val text = buildString {
                list.forEach {
                    append("NIK: ${it.nik}\nNama: ${it.nama}\nTempat Lahir: ${it.tempatLahir}\nTanggal: ${it.tanggalLahir} ${it.bulanLahir} ${it.tahunLahir}\nUmur: ${it.umur}\nJenis Kelamin: ${it.jenisKelamin}\nAlamat: ${it.alamat}, RT ${it.rt}/RW ${it.rw}, ${it.kecamatan}, ${it.kabupaten}, ${it.kota}\nStatus: ${it.statusPernikahan}\nGolongan Darah: ${it.golonganDarah}\n\n")
                }
            }
            binding.tvOutput.text = text
        }
    }
}

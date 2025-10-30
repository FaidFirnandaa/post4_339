package com.faid.post4_339.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query

@Dao
interface WargaDao {
    @Insert
    fun insert(warga: Warga)

    @Query("SELECT * FROM warga")
    fun getAll(): List<Warga>

    @Query("DELETE FROM warga")
    fun deleteAll()
}

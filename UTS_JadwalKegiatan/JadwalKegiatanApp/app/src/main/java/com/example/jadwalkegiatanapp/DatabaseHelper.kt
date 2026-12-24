package com.example.jadwalkegiatanapp

import android.content.ContentValues
import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper

class DatabaseHelper(context: Context) : SQLiteOpenHelper(context, "jadwal.db", null, 2) {

    override fun onCreate(db: SQLiteDatabase) {
        db.execSQL("""
            CREATE TABLE kegiatan (
                id INTEGER PRIMARY KEY AUTOINCREMENT,
                judul TEXT,
                catatan TEXT,
                tanggal INTEGER,
                bulan INTEGER,
                tahun INTEGER,
                jam INTEGER,
                menit INTEGER
            )
        """.trimIndent())
    }

    override fun onUpgrade(db: SQLiteDatabase, oldVersion: Int, newVersion: Int) {
        db.execSQL("DROP TABLE IF EXISTS kegiatan")
        onCreate(db)
    }

    fun tambahKegiatan(k: Kegiatan): Long {
        val values = ContentValues().apply {
            put("judul", k.judul)
            put("catatan", k.catatan)
            put("tanggal", k.tanggal)
            put("bulan", k.bulan)
            put("tahun", k.tahun)
            put("jam", k.jam)
            put("menit", k.menit)
        }
        return writableDatabase.insert("kegiatan", null, values)
    }

    fun ambilSemuaKegiatan(): List<Kegiatan> {
        val list = mutableListOf<Kegiatan>()
        val cursor = readableDatabase.rawQuery(
            "SELECT * FROM kegiatan ORDER BY tahun ASC, bulan ASC, tanggal ASC, jam ASC, menit ASC",
            null
        )
        if (cursor.moveToFirst()) {
            do {
                list.add(
                    Kegiatan(
                        id = cursor.getInt(0),
                        judul = cursor.getString(1),
                        catatan = cursor.getString(2),
                        tanggal = cursor.getInt(3),
                        bulan = cursor.getInt(4),
                        tahun = cursor.getInt(5),
                        jam = cursor.getInt(6),
                        menit = cursor.getInt(7)
                    )
                )
            } while (cursor.moveToNext())
        }
        cursor.close()
        return list
    }

    fun updateKegiatan(k: Kegiatan): Int {
        val values = ContentValues().apply {
            put("judul", k.judul)
            put("catatan", k.catatan)
            put("tanggal", k.tanggal)
            put("bulan", k.bulan)
            put("tahun", k.tahun)
            put("jam", k.jam)
            put("menit", k.menit)
        }
        return writableDatabase.update("kegiatan", values, "id = ?", arrayOf(k.id.toString()))
    }

    fun hapusKegiatan(id: Int): Int {
        return writableDatabase.delete("kegiatan", "id = ?", arrayOf(id.toString()))
    }
}
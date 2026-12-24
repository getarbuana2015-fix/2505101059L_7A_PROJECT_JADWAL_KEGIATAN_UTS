package com.example.jadwalkegiatanapp

import android.Manifest
import android.app.AlarmManager
import android.app.DatePickerDialog
import android.app.PendingIntent
import android.app.TimePickerDialog
import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.os.Build
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.LinearLayout
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.core.app.ActivityCompat
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.jadwalkegiatanapp.databinding.ActivityMainBinding
import java.util.Calendar
import java.util.Locale

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private lateinit var db: DatabaseHelper
    private lateinit var adapter: KegiatanAdapter

    private val kalenderSekarang = Calendar.getInstance()
    private var tahunTerpilih = kalenderSekarang.get(Calendar.YEAR)
    private var bulanTerpilih = kalenderSekarang.get(Calendar.MONTH)
    private var tanggalTerpilih = kalenderSekarang.get(Calendar.DAY_OF_MONTH)
    private var jamTerpilih = 7
    private var menitTerpilih = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        mintaIzinNotifikasi()
        db = DatabaseHelper(this)

        adapter = KegiatanAdapter(
            listKegiatan = emptyList(),
            onEdit = { kegiatan -> tampilkanDialogEdit(kegiatan) },
            onHapus = { kegiatan ->
                batalkanAlarm(kegiatan.id)
                db.hapusKegiatan(kegiatan.id)
                muatUlangData()
                Toast.makeText(this, "Jadwal & alarm dihapus", Toast.LENGTH_SHORT).show()
            }
        )

        binding.rvJadwal.layoutManager = LinearLayoutManager(this)
        binding.rvJadwal.adapter = adapter
        muatUlangData()

        // Tombol Tutup / Batal untuk menyembunyikan form input
        binding.btnTutupForm.setOnClickListener {
            binding.etJudul.text.clear()
            binding.etCatatan.text.clear()
            binding.layoutFormInput.visibility = View.GONE
        }

        // Tombol melayang (+) di pojok kanan bawah untuk membuka form kembali
        binding.btnTambahBaru.setOnClickListener {
            binding.layoutFormInput.visibility = View.VISIBLE
        }

        // Tampilkan tanggal hari ini di tombol tanggal
        perbaruiTeksTanggal()

        // Tombol Pilih Tanggal (Kalender)
        binding.btnPilihTanggal.setOnClickListener {
            DatePickerDialog(this, { _, tahun, bulan, tanggal ->
                tahunTerpilih = tahun
                bulanTerpilih = bulan
                tanggalTerpilih = tanggal
                perbaruiTeksTanggal()
            }, tahunTerpilih, bulanTerpilih, tanggalTerpilih).show()
        }

        // Tombol Pilih Jam
        binding.btnPilihJam.setOnClickListener {
            TimePickerDialog(this, { _, jam, menit ->
                jamTerpilih = jam
                menitTerpilih = menit
                binding.btnPilihJam.text = String.format(Locale.getDefault(), "⏰ Jam: %02d:%02d", jam, menit)
            }, jamTerpilih, menitTerpilih, true).show()
        }

        // Tombol Simpan & Pasang Alarm
        binding.btnSimpan.setOnClickListener {
            val judul = binding.etJudul.text.toString().trim()
            val catatan = binding.etCatatan.text.toString().trim()

            if (judul.isEmpty()) {
                Toast.makeText(this, "Isi nama kegiatan terlebih dahulu", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val kegiatanBaru = Kegiatan(
                judul = judul,
                catatan = catatan,
                tanggal = tanggalTerpilih,
                bulan = bulanTerpilih,
                tahun = tahunTerpilih,
                jam = jamTerpilih,
                menit = menitTerpilih
            )
            val idBaru = db.tambahKegiatan(kegiatanBaru).toInt()
            pasangAlarm(kegiatanBaru.copy(id = idBaru))

            binding.etJudul.text.clear()
            binding.etCatatan.text.clear()
            binding.layoutFormInput.visibility = View.GONE
            muatUlangData()
            Toast.makeText(this, "Jadwal disimpan & alarm aktif!", Toast.LENGTH_SHORT).show()
        }
    }

    private fun perbaruiTeksTanggal() {
        binding.btnPilihTanggal.text = String.format(
            Locale.getDefault(),
            "📅 Tanggal: %02d/%02d/%d",
            tanggalTerpilih, bulanTerpilih + 1, tahunTerpilih
        )
    }

    private fun muatUlangData() {
        val daftar = db.ambilSemuaKegiatan()
        adapter.updateData(daftar)
        binding.tvJumlah.text = "${daftar.size} kegiatan terjadwal"
    }

    private fun pasangAlarm(k: Kegiatan) {
        val alarmManager = getSystemService(Context.ALARM_SERVICE) as AlarmManager
        val intent = Intent(this, AlarmReceiver::class.java).apply {
            putExtra("ID", k.id)
            putExtra("JUDUL", k.judul)
            putExtra("CATATAN", k.catatan)
            putExtra("JAM", k.jam)
            putExtra("MENIT", k.menit)
        }
        val pendingIntent = PendingIntent.getBroadcast(
            this, k.id, intent, PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )

        val kalender = Calendar.getInstance().apply {
            set(Calendar.YEAR, k.tahun)
            set(Calendar.MONTH, k.bulan)
            set(Calendar.DAY_OF_MONTH, k.tanggal)
            set(Calendar.HOUR_OF_DAY, k.jam)
            set(Calendar.MINUTE, k.menit)
            set(Calendar.SECOND, 0)
        }

        if (kalender.timeInMillis > System.currentTimeMillis()) {
            try {
                alarmManager.setExactAndAllowWhileIdle(AlarmManager.RTC_WAKEUP, kalender.timeInMillis, pendingIntent)
            } catch (e: SecurityException) {
                alarmManager.set(AlarmManager.RTC_WAKEUP, kalender.timeInMillis, pendingIntent)
            }
        }
    }

    private fun batalkanAlarm(id: Int) {
        val alarmManager = getSystemService(Context.ALARM_SERVICE) as AlarmManager
        val intent = Intent(this, AlarmReceiver::class.java)
        val pendingIntent = PendingIntent.getBroadcast(
            this, id, intent, PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )
        alarmManager.cancel(pendingIntent)
    }

    private fun tampilkanDialogEdit(k: Kegiatan) {
        var tahunEdit = k.tahun
        var bulanEdit = k.bulan
        var tanggalEdit = k.tanggal
        var jamEdit = k.jam
        var menitEdit = k.menit

        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(48, 24, 48, 0)
        }
        val etJudul = EditText(this).apply { setText(k.judul); hint = "Nama Kegiatan" }
        val etCatatan = EditText(this).apply { setText(k.catatan); hint = "Catatan" }

        val btnTanggalEdit = Button(this).apply {
            text = String.format(Locale.getDefault(), "Ubah Tanggal: %02d/%02d/%d", tanggalEdit, bulanEdit + 1, tahunEdit)
            setOnClickListener {
                DatePickerDialog(this@MainActivity, { _, th, bl, tg ->
                    tahunEdit = th
                    bulanEdit = bl
                    tanggalEdit = tg
                    text = String.format(Locale.getDefault(), "Ubah Tanggal: %02d/%02d/%d", tg, bl + 1, th)
                }, tahunEdit, bulanEdit, tanggalEdit).show()
            }
        }

        val btnJamEdit = Button(this).apply {
            text = String.format(Locale.getDefault(), "Ubah Jam: %02d:%02d", jamEdit, menitEdit)
            setOnClickListener {
                TimePickerDialog(this@MainActivity, { _, j, m ->
                    jamEdit = j
                    menitEdit = m
                    text = String.format(Locale.getDefault(), "Ubah Jam: %02d:%02d", j, m)
                }, jamEdit, menitEdit, true).show()
            }
        }

        layout.addView(etJudul)
        layout.addView(etCatatan)
        layout.addView(btnTanggalEdit)
        layout.addView(btnJamEdit)

        AlertDialog.Builder(this)
            .setTitle("Edit Jadwal Kegiatan")
            .setView(layout)
            .setPositiveButton("Simpan") { _, _ ->
                val judulBaru = etJudul.text.toString().trim()
                val catatanBaru = etCatatan.text.toString().trim()
                if (judulBaru.isNotEmpty()) {
                    val kUpdate = Kegiatan(k.id, judulBaru, catatanBaru, tanggalEdit, bulanEdit, tahunEdit, jamEdit, menitEdit)
                    db.updateKegiatan(kUpdate)
                    pasangAlarm(kUpdate)
                    muatUlangData()
                    Toast.makeText(this, "Jadwal & alarm diperbarui", Toast.LENGTH_SHORT).show()
                }
            }
            .setNegativeButton("Batal", null)
            .show()
    }

    private fun mintaIzinNotifikasi() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            if (ContextCompat.checkSelfPermission(this, Manifest.permission.POST_NOTIFICATIONS) != PackageManager.PERMISSION_GRANTED) {
                ActivityCompat.requestPermissions(this, arrayOf(Manifest.permission.POST_NOTIFICATIONS), 101)
            }
        }
    }
}
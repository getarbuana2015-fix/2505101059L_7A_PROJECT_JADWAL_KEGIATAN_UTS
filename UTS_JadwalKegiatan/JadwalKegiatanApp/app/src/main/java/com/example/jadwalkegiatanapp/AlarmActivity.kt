package com.example.jadwalkegiatanapp

import android.content.Context
import android.media.Ringtone
import android.media.RingtoneManager
import android.os.Build
import android.os.Bundle
import android.os.VibrationEffect
import android.os.Vibrator
import android.os.VibratorManager
import android.view.WindowManager
import androidx.appcompat.app.AppCompatActivity
import com.example.jadwalkegiatanapp.databinding.ActivityAlarmBinding

class AlarmActivity : AppCompatActivity() {

    private lateinit var binding: ActivityAlarmBinding
    private var ringtone: Ringtone? = null
    private var vibrator: Vibrator? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O_MR1) {
            setShowWhenLocked(true)
            setTurnScreenOn(true)
        } else {
            @Suppress("DEPRECATION")
            window.addFlags(
                WindowManager.LayoutParams.FLAG_SHOW_WHEN_LOCKED or
                        WindowManager.LayoutParams.FLAG_TURN_SCREEN_ON or
                        WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON
            )
        }

        binding = ActivityAlarmBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val judul = intent.getStringExtra("JUDUL") ?: "Jadwal Kegiatan"
        val catatan = intent.getStringExtra("CATATAN") ?: "Waktunya menjalankan aktivitas!"
        val waktu = intent.getStringExtra("WAKTU") ?: ""

        binding.tvJudulAlarm.text = judul
        binding.tvCatatanAlarm.text = catatan.ifEmpty { "Waktunya menjalankan kegiatan ini." }
        binding.tvJamAlarm.text = waktu

        // 1. Bunyikan nada alarm
        val alarmUri = RingtoneManager.getDefaultUri(RingtoneManager.TYPE_ALARM)
            ?: RingtoneManager.getDefaultUri(RingtoneManager.TYPE_NOTIFICATION)
        ringtone = RingtoneManager.getRingtone(this, alarmUri)
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.P) {
            ringtone?.isLooping = true
        }
        ringtone?.play()

        // 2. Nyalakan getar HP berulang (0ms jeda, 1000ms getar, 500ms diam)
        vibrator = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
            val vm = getSystemService(Context.VIBRATOR_MANAGER_SERVICE) as VibratorManager
            vm.defaultVibrator
        } else {
            @Suppress("DEPRECATION")
            getSystemService(Context.VIBRATOR_SERVICE) as Vibrator
        }

        val polaGetar = longArrayOf(0, 1000, 500)
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            vibrator?.vibrate(VibrationEffect.createWaveform(polaGetar, 0))
        } else {
            @Suppress("DEPRECATION")
            vibrator?.vibrate(polaGetar, 0)
        }

        // 3. Matikan suara dan getar saat tombol ditekan
        binding.btnMatikanAlarm.setOnClickListener {
            hentikanAlarm()
            finish()
        }
    }

    private fun hentikanAlarm() {
        ringtone?.stop()
        vibrator?.cancel()
    }

    override fun onDestroy() {
        super.onDestroy()
        hentikanAlarm()
    }
}
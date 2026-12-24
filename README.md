# Pengumpulan UTS Pemrograman Mobile

## Identitas Mahasiswa

- Nama: -Getar Buana Amukti -Panji Tri Wahyu Utomo
- NIM: -2505101059L -2505101078L
- Kelas: 7A
- Program Studi: Teknik Informatika
- Mata Kuliah: Pemrograman Bergerak
- Tahun Akademik: 2026/2027

## Deskripsi

Repository ini berisi source code, dokumentasi, dan hasil implementasi aplikasi mobile untuk pengerjaan Ujian Tengah Semester (UTS) mata kuliah Pemrograman Mobile.

## Deskripsi Pengerjaan UTS

Aplikasi yang dibuat adalah **Jadwal Kegiatan Harian**, yaitu aplikasi mobile berbasis Android yang berfungsi untuk mencatat, mengatur, dan mengingatkan jadwal aktivitas pengguna sehari-hari. Aplikasi ini dilengkapi fitur CRUD (*Create, Read, Update, Delete*) berbasis database lokal SQLite (`jadwal.db`), pemilihan tanggal melalui kalender (`DatePickerDialog`), pemilihan waktu (`TimePickerDialog`), serta alarm layar penuh (`AlarmActivity`) dengan nada dering dan getaran otomatis saat waktu kegiatan tiba.

## Teknologi yang Digunakan

- Bahasa Pemrograman: Kotlin
- Framework: Android SDK (Native Android / XML Views & ViewBinding)
- Tools: Android Studio, Gradle, Git & GitHub
- Database: SQLite (`SQLiteOpenHelper` – `jadwal.db`)

## Fitur yang Diimplementasikan

1. **Tambah Jadwal & Set Alarm (Create):** Menambahkan judul kegiatan, catatan singkat, pemilihan tanggal kalender, pemilihan jam alarm, serta mendaftarkan pengingat otomatis ke `AlarmManager`.
2. **Daftar Jadwal Terurut (Read):** Menampilkan seluruh kegiatan yang tersimpan secara kronologis (berdasarkan tanggal dan jam terdekat) menggunakan `RecyclerView`.
3. **Edit & Hapus Jadwal (Update & Delete):** Memperbarui detail kegiatan maupun waktu alarm melalui dialog edit, serta menghapus data jadwal sekaligus membatalkan alarmnya.
4. **Alarm Layar Penuh & Getar Otomatis:** Memunculkan layar peringatan khusus (`AlarmActivity`) berisi detail kegiatan, suara dering alarm, dan getaran berulang saat waktu tiba meskipun layar dalam kondisi terkunci.

## Struktur Folder

- `uts/` : Source code dan file pendukung UTS (berisi proyek Android Studio `JadwalKegiatanApp/`, `assets/`, dan dokumentasi database).
- `uts/screenshots/` : Bukti visual hasil implementasi aplikasi (`halaman-utama.png`, `halaman-kedua.png`, dan `hasil-implementasi.png`).

## Persyaratan Menjalankan Aplikasi

- **Perangkat Lunak & Tools:** Android Studio (versi Iguana / Koala / Ladybug atau lebih baru) dan JDK 17.
- **Android SDK:** Minimum SDK API 24 (Android 7.0 Nougat) hingga Target SDK API 35/36.
- **Dependensi Utama:** `androidx.core:core-ktx`, `androidx.appcompat:appcompat`, `com.google.android.material:material`, `androidx.recyclerview:recyclerview`, dan `androidx.cardview:cardview`.
- **Perangkat Uji:** Smartphone Android fisik (dengan USB Debugging aktif) atau Android Emulator.

## Cara Menjalankan Aplikasi

1. *Clone* atau unduh repository ini ke komputer lokal:
   ```bash
   git clone https://github.com](https://github.com/getarbuana2015-fix/2505101059L_7A_PROJECT_JADWAL_KEGIATAN_UTS/blob/main/README.md
   
## Screenshot Hasil Implementasi

1. **Halaman Utama (Daftar Jadwal Kegiatan):**
   ![Halaman Utama](uts/screenshots/halaman-utama.png)

2. **Halaman Kedua (Form Input Tanggal & Jam Alarm):**
   ![Halaman Kedua](uts/screenshots/halaman-kedua.png)

3. **Hasil Implementasi (Dialog Edit & Layar Alarm Aktif):**
   ![Hasil Implementasi](uts/screenshots/hasil-implementasi.png)

## File APK

File instalasi aplikasi Android (`JadwalKegiatanApp.apk`) tersedia dan dapat diunduh langsung pada bagian **Releases** di repository GitHub ini:
- Tautan APK: https://github.com/getarbuana2015-fix/2505101059L_7A_PROJECT_JADWAL_KEGIATAN_UTS/blob/main/README.md

## Referensi

- Dokumentasi Resmi Android Developers – *Schedule Alarms (`AlarmManager`)*: https://android.com
- Dokumentasi Resmi Android Developers – *Save Data Using SQLite*: https://android.com
- Dokumentasi Resmi Android Developers – *Create Dynamic Lists with RecyclerView*: https://android.com
-

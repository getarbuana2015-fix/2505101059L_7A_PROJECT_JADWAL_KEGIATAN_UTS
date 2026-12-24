-- Struktur Database SQLite Aplikasi Jadwal Kegiatan Harian
-- Nama Database: jadwal.db (Versi 2)

DROP TABLE IF EXISTS kegiatan;

CREATE TABLE kegiatan (
    id INTEGER PRIMARY KEY AUTOINCREMENT,
    judul TEXT NOT NULL,
    catatan TEXT,
    tanggal INTEGER NOT NULL,
    bulan INTEGER NOT NULL,
    tahun INTEGER NOT NULL,
    jam INTEGER NOT NULL,
    menit INTEGER NOT NULL
);

-- Contoh Data Awal (Dummy Data)
INSERT INTO kegiatan (judul, catatan, tanggal, bulan, tahun, jam, menit) VALUES
('Olahraga Pagi', 'Jogging ringan 30 menit di sekitar rumah', 24, 11, 2026, 6, 30),
('Kuliah Pemrograman Mobile', 'Presentasi proyek UAS Android Studio', 24, 11, 2026, 9, 0),
('Istirahat & Makan Siang', 'Istirahat sejenak dan makan siang', 24, 11, 2026, 12, 30);
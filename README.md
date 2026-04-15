# UAS PBO-G

Proyek Java sederhana untuk menghitung error peramalan dengan metrik MAPE (Mean Absolute Percentage Error).

## Ringkasan Isi Kode

Project ini berisi 3 kelas Java di package `uas.pbo.g`:

1. `Main`

- Titik masuk aplikasi.
- Membuat objek `MAPE3`.
- Menyiapkan data deret waktu (`double[]`) berisi 10 angka.
- Membuat objek `Statistik` dengan data tersebut.
- Memanggil `cetakData()` untuk menampilkan tabel hasil.

2. `MAPE3`

- Menyimpan data utama dan komponen perhitungan:
  - `data`
  - `ramalan`
  - `kesalahan`
  - `PE` (Percentage Error)
  - `APE` (Absolute Percentage Error)
  - `MAPE`
- Menyediakan alur perhitungan:
  - `setRamalan()` (ramalan berbasis rata-rata kumulatif)
  - `hitungKesalahan()`
  - `hitungPE()`
  - `hitungAPE()`
  - `setHitungMape()`
- Menyediakan `cetakData()` untuk output tabel.

3. `Statistik` (extends `MAPE3`)

- Override `setRamalan()` dengan strategi ramalan konstan:
  - Ramalan = `(nilai minimum + nilai maksimum) / 2` untuk setiap indeks data.
- Override `cetakData()` untuk menampilkan tabel versi sederhana.
- Konstruktor menerima `double[] data` lalu menjalankan seluruh tahapan hitung.

## Struktur Proyek

- `src/uas/pbo/g/` : source code utama (`Main.java`, `MAPE3.java`, `Statistik.java`)
- `build.xml` : skrip build Apache Ant (NetBeans)
- `nbproject/` : metadata project NetBeans
- `manifest.mf` : manifest JAR
- `build/` : hasil kompilasi
- `test/` : folder test (saat ini belum berisi unit test)

## Requirement

- JDK 8 (sesuai `javac.source=1.8` dan `javac.target=1.8` pada `nbproject/project.properties`)
- Apache Ant (jika build via `build.xml`) atau IDE NetBeans

## Cara Menjalankan (Manual via Terminal)

```powershell
# dari root project
javac -d out src\uas\pbo\g\*.java
java -cp out uas.pbo.g.Main
```

## Kondisi Saat Ini (Hasil Baca Kode + Verifikasi Run)

Saat dijalankan, aplikasi saat ini melempar error:

```text
Exception in thread "main" java.lang.NullPointerException: Cannot read the array length because "this.data" is null
    at uas.pbo.g.MAPE3.setRamalan(MAPE3.java:39)
    at uas.pbo.g.MAPE3.<init>(MAPE3.java:23)
    at uas.pbo.g.Main.main(Main.java:15)
```

Penyebab utama:

- Di `Main`, objek `MAPE3` dibuat dengan `new MAPE3()` tanpa data.
- Konstruktor `MAPE3` langsung memanggil `setRamalan()` yang mengakses `data.length`.

## Catatan Konfigurasi

Pada `nbproject/project.properties`, nilai `main.class=uas.pbo.g.UASPBOG`, namun kelas tersebut tidak ada di source saat ini. Entry point yang ada adalah `uas.pbo.g.Main`.

## Saran Perbaikan Lanjutan

1. Ubah alur inisialisasi `MAPE3` agar wajib menerima data pada konstruktor, atau jangan panggil kalkulasi sebelum data di-set.
2. Perbaiki `main.class` pada `nbproject/project.properties` menjadi `uas.pbo.g.Main`.
3. Tambahkan unit test di folder `test/` untuk validasi perhitungan MAPE.

# Praktikum PBO 2 – Pertemuan 11
## Akses Database dengan JDBC

**Nama:** Muhammad Zihni Syauqi
**NPM:** 2410010549
**Kelas:** 5B Reguler Banjarmasin

---

## A. Hasil Praktikum

### 1. Koneksi Database

Pengujian koneksi menggunakan `UjiKoneksi.java` berhasil.

Contoh hasil:
```text
Terhubung ke MySQL 8.4.3
Database aktif: pbo2_perpustakaan
```

### 2. CRUD Buku

Program `CrudBukuKonsol.java` berhasil menjalankan operasi:
- Menampilkan seluruh data buku.
- Menambahkan buku baru dengan kode `PBO-101`.
- Mengubah stok buku.
- Mencari judul yang mengandung kata `java`.
- Menghapus buku yang baru ditambahkan.

Hasil pengujian menunjukkan `BUILD SUCCESS`.

### 3. SQL Injection

Program `DemoSqlInjection.java` menghasilkan:
```text
Username yang diketik: admin' -- 
SQL yang dikirim: SELECT COUNT(*) FROM pengguna WHERE username = 'admin' -- ' AND password_hash = SHA2('tebakan', 256)
Login dengan penggabungan String: BERHASIL
Login dengan PreparedStatement : ditolak
```

Pengujian menunjukkan bahwa penggabungan input langsung ke query SQL dapat membuat pemeriksaan kata sandi terkomentar. `PreparedStatement` memperlakukan input sebagai nilai, sehingga manipulasi tersebut tidak berhasil.

---

## B. Latihan Mandiri – CRUD Anggota

Class `CrudAnggotaKonsol.java` memiliki method:
1. `tambah` – menambahkan anggota dan mengembalikan ID dari MySQL.
2. `tampilkanSemua` – menampilkan anggota berdasarkan urutan NPM.
3. `cariNama` – mencari anggota berdasarkan bagian nama.
4. `ubahEmail` – mengubah email berdasarkan NPM.
5. `hapusNpm` – menghapus anggota berdasarkan NPM.
6. `main` – menjalankan pengujian operasi anggota.

Seluruh operasi database menggunakan `PreparedStatement` dan `try-with-resources`.

### Tangkapan Layar Output

![Hasil output CrudAnggotaKonsol](Screenshots/hasil%20output%20CrudAnggotaKonsol.png)

### Ringkasan Hasil Pengujian

- Anggota uji dengan NPM `2410099999` berhasil ditambahkan.
- Data anggota berhasil ditampilkan.
- Pencarian nama `Anggota` menemukan data `Anggota Uji`.
- Email anggota uji berhasil diubah dengan 1 baris terpengaruh.
- Anggota uji berhasil dihapus dengan 1 baris terpengaruh.
- Penghapusan anggota `2410010001` ditolak oleh MySQL karena masih direferensikan oleh tabel `peminjaman` melalui foreign key `fk_peminjaman_anggota`.
- Proses program berakhir dengan `BUILD SUCCESS`.

---

## C. Jawaban Eksperimen Praktikum 6

**Catatan:** Jawaban nomor 1–4 berikut menjelaskan hasil yang diharapkan berdasarkan kode dan struktur database pada modul. Pesan error rinci dapat berbeda menurut versi MySQL, driver, dan lingkungan komputer.

### 1. Klik Stop di Laragon, lalu jalankan `UjiKoneksi`. Pesan apa yang muncul?

Koneksi ke MySQL gagal karena layanan MySQL sedang dihentikan. Program menampilkan pesan yang diawali:

```text
Koneksi gagal:
```

Detail pesan biasanya menunjukkan kegagalan komunikasi/koneksi ke server MySQL (*communications link failure* atau *connection refused*).

### 2. Ganti nama `config.properties` menjadi `config.txt`, lalu jalankan `UjiKoneksi`. Exception apa yang terjadi dan dari method mana?

Terjadi `IllegalStateException` dengan pesan:

```text
File config.properties tidak ditemukan. Salin config.example.properties menjadi config.properties.
```

Exception tersebut dilempar dari method `bacaKonfigurasi()` pada class `KoneksiDatabase`, karena file `config.properties` tidak ditemukan. Exception diteruskan melalui method `KoneksiDatabase.buka()`. Pada `UjiKoneksi`, exception ini tidak ditangkap oleh `catch (SQLException)` karena tipenya bukan `SQLException`.

### 3. Di `CrudBukuKonsol`, ubah kode `PBO-101` menjadi `PBO-001`. Mengapa INSERT ditolak? Constraint apa yang bekerja?

INSERT ditolak karena kode `PBO-001` sudah digunakan oleh data buku yang ada. Kolom `kode` pada tabel `buku` memiliki constraint `UNIQUE`, sehingga nilai kode tidak boleh duplikat. MySQL menolak penambahan data dengan kode yang sama.

### 4. Di method `cariJudul`, apa yang terjadi jika baris `ps.setString(1, "%" + kata + "%")` dihapus?

Parameter pertama pada query `LIKE ?` tidak mendapatkan nilai. Saat `executeQuery()` dijalankan, JDBC akan menghasilkan `SQLException` karena parameter nomor 1 belum diisi (umumnya pesan: `No value specified for parameter 1`).

---

## D. Pertanyaan Refleksi

### 1. Apa perbedaan `executeQuery` dan `executeUpdate`?

`executeQuery()` digunakan untuk menjalankan perintah SQL yang menghasilkan data, seperti `SELECT`, dan mengembalikan `ResultSet`.

`executeUpdate()` digunakan untuk perintah yang mengubah data, seperti `INSERT`, `UPDATE`, dan `DELETE`. Method ini mengembalikan jumlah baris yang terpengaruh.

### 2. Mengapa nomor parameter `PreparedStatement` dimulai dari 1 dan tidak mengikuti urutan kolom tabel?

Nomor parameter pada `PreparedStatement` mengikuti urutan tanda tanya (`?`) di dalam teks SQL, bukan nomor kolom tabel. JDBC menggunakan indeks parameter yang dimulai dari 1 untuk parameter pertama.

### 3. Jelaskan dengan kata-kata sendiri mengapa input `admin' --` dapat membuat login tembus.

Pada query yang dibuat dengan penggabungan String, tanda petik menutup nilai username dan `-- ` memulai komentar SQL di MySQL. Bagian query setelah komentar, termasuk pemeriksaan password, diabaikan. Akibatnya, query hanya memeriksa username. Dengan `PreparedStatement`, input dikirim sebagai nilai parameter sehingga tidak diperlakukan sebagai sintaks SQL.

### 4. Apa akibatnya jika `Connection` tidak pernah ditutup pada aplikasi yang berjalan lama?

Koneksi database yang tidak ditutup akan terus memakai resource di aplikasi dan server database. Jika berlangsung terus-menerus, koneksi yang tersedia dapat habis, penggunaan resource meningkat, dan aplikasi bisa gagal membuka koneksi baru.

### 5. Mengapa kredensial database tidak boleh ditulis di dalam kode?

Kredensial yang ditulis langsung di kode berisiko ikut terlihat atau tersebar ketika kode dibagikan atau diunggah ke repository. Pemisahan konfigurasi ke `config.properties` membantu menjaga username dan kata sandi agar tidak ikut terunggah. File tersebut harus dicantumkan di `.gitignore`.

---

## E. Deklarasi Penggunaan AI

Saya menggunakan **ChatGPT** sebagai alat bantu untuk:
- Membantu memahami langkah-langkah praktikum JDBC berdasarkan modul.
- Membantu menjelaskan dan memeriksa kode Java.
- Membantu menganalisis hasil pengujian dan pesan error.
- Membantu menyusun jawaban eksperimen dan refleksi ke dalam README.

Seluruh kode dijalankan dan diuji pada komputer saya menggunakan NetBeans, Laragon, dan MySQL.

---

## F. Catatan Keamanan dan Repository

- File `config.properties` berisi konfigurasi lokal dan tidak boleh diunggah ke GitHub.
- Pastikan `config.properties` tercantum di `.gitignore`.
- `config.example.properties` boleh disertakan sebagai contoh konfigurasi.
- README dan screenshot output dapat disimpan bersama proyek.

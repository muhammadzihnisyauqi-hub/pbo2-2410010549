# P10 -- Class Diagram dan Struktur Proyek MVC

## Proyek: `p10-mvc-siperpus`

**Nama:** Muhammad Zihni Syauqi
**NPM:** 2410010549
**Mata Kuliah:** Pemrograman Berbasis Objek 2\
**Pertemuan:** 10 -- Class Diagram dan Struktur Proyek MVC\

------------------------------------------------------------------------

## Jawaban Eksperimen Praktikum 6

### 1. Mengganti `BukuDaoMemori.denganContoh()` menjadi `new BukuDaoMemori()`

Saat aplikasi dibuka, tabel buku akan kosong karena objek
`BukuDaoMemori` dibuat tanpa memanggil method `denganContoh()` yang
menambahkan lima data buku contoh. Tampilan tabel tetap muncul, tetapi
tidak menampilkan baris data buku.

Kelas yang perlu diubah hanya `AplikasiBuku.java`, tepatnya pada bagian
pembuatan DAO:

``` java
BukuDao dao = new BukuDaoMemori();
```

Kelas `BukuDaoMemori` tidak perlu diubah karena konstruktor default
sudah dapat membuat penyimpanan kosong. `BukuController` dan `PanelBuku`
juga tidak perlu diubah karena keduanya bekerja melalui interface
`BukuDao` dan menampilkan data yang diberikan oleh controller.

### 2. Menambahkan buku dengan kode `PBO-001`

Kode `PBO-001` sudah digunakan oleh salah satu data contoh. Ketika buku
baru disimpan dengan kode tersebut, `BukuController` memeriksa kode
melalui `dao.cariKode(isian.kode())`. Karena kode sudah terpakai,
aplikasi menampilkan pesan kesalahan bahwa kode tersebut sudah
digunakan.

Setelah pesan kesalahan ditutup, dialog tambah buku dibuka kembali
dengan nilai isian sebelumnya. Hal ini terjadi karena variabel `isian`
menyimpan hasil dari dialog, kemudian hasil tersebut diberikan kembali
sebagai parameter saat `view.tampilkanDialog("Tambah Buku", isian)`
dipanggil lagi. Dengan demikian, pengguna tidak perlu mengisi ulang
seluruh data; pengguna cukup memperbaiki kode buku yang duplikat.

### 3. Memindahkan pemanggilan `dao.hapus` ke dalam `PanelBuku`

Jika pemanggilan `dao.hapus(...)` dipindahkan ke `PanelBuku`, maka kelas
`PanelBuku` harus mengenal dan mengimpor interface `BukuDao` (serta
menggunakan objek DAO yang diberikan kepadanya).

Hal tersebut melanggar pemisahan tanggung jawab MVC karena view menjadi
bergantung langsung pada lapisan akses data. Seharusnya `PanelBuku`
hanya menangani komponen antarmuka dan menampilkan informasi, sedangkan
`BukuController` menerima aksi pengguna, memanggil DAO untuk menghapus
data, lalu meminta view memperbarui tampilan. Dengan pemisahan ini, view
tidak perlu mengetahui bagaimana data disimpan.

### 4. Menambahkan `List<Buku> stokHabis();` pada interface `BukuDao`

Kelas yang langsung gagal dikompilasi adalah `BukuDaoMemori`, karena
kelas tersebut mengimplementasikan interface `BukuDao` tetapi belum
menyediakan implementasi method baru `stokHabis()`.

Setiap kelas lain yang mengimplementasikan `BukuDao` juga wajib
menyediakan method tersebut, kecuali kelas implementasinya dinyatakan
abstract. Hal ini merupakan konsekuensi dari kontrak interface: kelas
yang mengimplementasikan interface harus memenuhi seluruh method yang
dideklarasikan di dalamnya.

### 5. Menambahkan tombol Cetak pada `PanelBuku` tanpa membuat event

Kelas yang perlu diubah adalah `BukuController`. `PanelBuku` cukup
menyediakan komponen tombol Cetak dan getter publik, misalnya
`getCetakButton()`, agar controller dapat memasang `ActionListener` pada
tombol tersebut.

Logika yang dijalankan ketika tombol Cetak ditekan ditempatkan di
controller (atau diteruskan ke kelas khusus yang menangani proses
pencetakan). Bukan di `PanelBuku`, karena view bertugas menyusun
komponen dan menampilkan data, bukan menangani proses atau logika
aplikasi. Dengan begitu, pemisahan MVC tetap terjaga.

------------------------------------------------------------------------

## Deklarasi Penggunaan AI

Saya menggunakan **ChatGPT** sebagai alat bantu untuk:

1.  Membantu memahami isi Modul Praktikum PBO 2 Pertemuan 10, khususnya
    materi MVC, DAO, dan eksperimen Praktikum 6.
2.  Membantu menganalisis dan menelusuri kesalahan kode Java pada proyek
    `p10-mvc-siperpus`.
3.  Membantu menyelesaikan jawaban eksperimen dan membantu mempersiapkan 
    tamplate README.md yang bisa di isi sesuai dengan apa yg dibutuhkan 
    seperti jawaban eksperimen, dan merapikannya ke dalam file `README.md`.

Penggunaan AI hanya sebagai alat bantu pemahaman, penelusuran kesalahan,
dan penyusunan dokumentasi. Penyesuaian kode agar yang sebelum nya tidak bisa 
menjadi bisa dijalankan, pengujian aplikasi,
serta pemeriksaan hasil akhir tetap dilakukan melalui proyek di NetBeans.

------------------------------------------------------------------------

## Cara Menjalankan Proyek

1.  Buka proyek `p10-mvc-siperpus` melalui Apache NetBeans.
2.  Pastikan dependency pada `pom.xml` berhasil dimuat.
3.  Klik kanan proyek, lalu pilih **Clean and Build**.
4.  Setelah proses build berhasil, jalankan proyek dengan **Run
    Project**.
5.  Titik masuk aplikasi adalah kelas
    `id.ac.uniska.pbo2.siperpus.AplikasiBuku`.

**Catatan:** Implementasi DAO pada proyek ini menggunakan penyimpanan di
memori (`BukuDaoMemori`). Data tidak disimpan secara permanen dan akan
kembali ke kondisi awal ketika aplikasi dijalankan ulang.

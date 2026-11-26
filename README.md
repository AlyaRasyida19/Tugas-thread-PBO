# Aplikasi Data Produk Toko Pakaian

**Nama:** Alya Rasyida Putri  
**NIM:** F1D02410002

## Deskripsi
Program ini merupakan aplikasi sederhana berbasis Java yang digunakan untuk mengelola data produk toko pakaian. Aplikasi terhubung dengan database MySQL dan memiliki fitur untuk menambah, menampilkan, mengubah, serta menghapus data produk.

## Teknologi yang Digunakan
- Java
- Java Swing untuk tampilan GUI
- MySQL sebagai database
- JDBC MySQL Connector untuk menghubungkan Java dengan database

## Fitur
1. **Tambah Produk** – Menambahkan data produk baru.
2. **Tampilkan Produk** – Menampilkan seluruh data produk dari database.
3. **Ubah Produk** – Mengubah data produk yang sudah tersimpan.
4. **Hapus Produk** – Menghapus data produk.
5. **Refresh** – Memuat ulang data produk dari database.

## Struktur Database

Database: `db_toko_pakaian`

Tabel: `produk`

Kolom yang digunakan:
- `id`
- `kode_produk`
- `nama_produk`
- `harga`
- `warna`
- `ukuran`

## Penerapan Thread dan Database

Program menggunakan `Thread` untuk menjalankan proses database agar tampilan aplikasi tidak terganggu saat proses berlangsung.

`SwingUtilities.invokeLater()` digunakan untuk memperbarui tampilan GUI setelah proses database selesai.

Saat tombol Tambah, Ubah, Hapus, atau Refresh diklik, tombol akan dinonaktifkan sementara dan label status akan menampilkan proses seperti `Saving...`, `Updating...`, atau `Loading...`.

## Screenshot Aplikasi

![Tampilan Aplikasi Data Produk](Screenshot/Output.jpeg)
![Tampilan Aplikasi Data Produk](Screenshot/Output1.jpeg)
![Tampilan Aplikasi Data Produk](Screenshot/Output2.jpeg)

## Cara Menjalankan
1. Pastikan MySQL sudah berjalan.
2. Buat database dengan nama `db_toko_pakaian`.
3. Buat tabel `produk` sesuai struktur database di atas.
4. Pastikan MySQL Connector sudah ditambahkan ke Referenced Libraries.
5. Jalankan file `App.java` melalui VS Code.
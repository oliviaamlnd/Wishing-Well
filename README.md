Olivia Amelinda Deaputri
L0125027
Informatika C 2025

# Wishlist Well — Java GUI

Aplikasi sederhana pendataan wishlist dengan tampilan GUI (Swing).

## Struktur File
- `Wishlist.java` = model 1 item wishlist (nama, harga) + konversi ke dandari CSV.
- `WishlistException.java` = exception khusus untuk data yang tidak valid.
- `WishlistManager.java` = logika CRUD, penyimpanan `ArrayList` (collections), file I/O CSV, pengurutan berdasarkan harga, dan saran wishlist sesuai budget.
- `WishlistApp.java` = tampilan GUI utama (form, tabel, tombol-tombol).
- `WishlistApp.jar` = versi yang sudah di-compile

## Notes:
Saat pertama dijalankan, file `wishlist.csv` akan otomatis dibuat di folder yang sama saat menekan tombol **Simpan CSV**, dan akan otomatis dimuat lagi saat aplikasi dibuka ulang.

## Fitur
- CRUD: Tambah, Update, dan Hapus (update dan hapus pilih baris di tabel dulu).
- Tabel: semua data ditampilkan di `JTable`, otomatis terurut dari harga termurah.
- Simpan/Muat CSV: tombol Simpan CSV dan Muat CSV.
- Budget & Saran: isi kolom Budget lalu klik Cek Saran dan aplikasi akan memilih wishlist termurah yang masuk ke dalam budget yang di input, lalu menampilkan totalnya.

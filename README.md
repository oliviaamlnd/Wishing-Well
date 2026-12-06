<img width="920" height="640" alt="Screenshot 2026-12-06 234652" src="https://github.com/user-attachments/assets/9cdfc10f-b621-4af9-8aec-c063e9cf1c95" />
<img width="920" height="640" alt="Screenshot 2026-12-06 234855" src="https://github.com/user-attachments/assets/72233c81-8e1c-4f2c-a26c-a6c39827d9e6" />

Olivia Amelinda Deaputri
L0125027
Informatika C 2025

# Wishing Well — Java GUI

Aplikasi sederhana pendataan wishlist dengan tampilan GUI (Swing).

## Struktur File
- `Wishlist.java` = model 1 item wishlist (nama, harga) + konversi ke dan dari CSV.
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

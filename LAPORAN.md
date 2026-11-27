# LAPORAN REFACTOR TOKO BUKU DENGAN PRINSIP SOLID

## 1. Single Responsibility Principle (SRP)

### a. Bagian kode awal yang melanggar

Pada class `Toko`, terdapat method `checkout()` yang menangani beberapa pekerjaan sekaligus, yaitu mencetak struk, menghitung total belanja, menghitung berat kiriman, menampilkan link unduhan, menyimpan riwayat transaksi, dan mengirim email.

Contoh bagian kode awal: `riwayat.simpan(...)` dan `email.kirim(...)` berada langsung di dalam method `checkout()`.

### b. Masalah

Class `Toko` memiliki terlalu banyak tanggung jawab. Jika salah satu proses mengalami perubahan, class yang sama harus ikut diubah. Hal ini membuat program sulit dirawat dan dikembangkan.

### c. Perbaikan

Saya memisahkan tanggung jawab ke dalam beberapa class:

- `CheckoutService` bertanggung jawab mengatur proses checkout.
- `StrukPrinter` bertanggung jawab mencetak struk.
- `FileRiwayat` bertanggung jawab menyimpan riwayat transaksi.
- `EmailSender` bertanggung jawab mengirim notifikasi email.

Dengan demikian, setiap class memiliki tanggung jawab yang lebih jelas.

## 2. Open/Closed Principle (OCP)

### a. Bagian kode awal yang melanggar

Pada class `Toko`, terdapat penggunaan `switch` untuk menentukan harga akhir berdasarkan jenis buku.

Contoh bagian kode awal: `switch (b.jenis)` dengan kondisi `CETAK`, `DIGITAL`, dan `AUDIO`.

Selain itu, terdapat penggunaan `if-else` untuk menentukan nama dan total pembayaran berdasarkan metode pembayaran.

### b. Masalah

Jika ingin menambahkan jenis buku atau metode pembayaran baru, programmer harus mengubah kode yang sudah ada. Hal ini membuat program kurang fleksibel ketika dikembangkan.

### c. Perbaikan

Saya menggunakan abstract method `hargaAkhir()` dan `keterangan()` pada class `Buku`.

Setiap turunannya memiliki implementasi masing-masing:

- `BukuCetak` menghitung harga berdasarkan ongkos kirim.
- `BukuDigital` memberikan diskon 20%.
- `BukuAudio` memberikan diskon 10%.

Untuk pembayaran, saya menggunakan interface `MetodeBayar` yang diimplementasikan oleh `Tunai`, `Transfer`, dan `EWallet`.

Dengan demikian, jenis buku dan metode pembayaran baru dapat ditambahkan tanpa mengubah proses checkout.

## 3. Liskov Substitution Principle (LSP)

### a. Bagian kode awal yang melanggar

Pada class `Buku`, terdapat method `getBeratGram()` yang menggunakan kondisi `if` dan menghasilkan `UnsupportedOperationException` jika jenis buku bukan CETAK.

Selain itu, method `linkUnduh()` dan `getDurasiMenit()` juga menghasilkan exception jika dipanggil oleh jenis buku yang tidak sesuai.

### b. Masalah

Buku digital dan buku audio tidak memiliki berat fisik seperti buku cetak. Namun, pada program awal semua jenis buku dipaksa memiliki method yang sama.

Akibatnya, ketika method yang tidak sesuai dipanggil, program dapat menghasilkan exception.

### c. Perbaikan

Saya menggunakan interface berdasarkan kemampuan masing-masing produk:

- `BisaDikirim` untuk produk yang memiliki berat dan dapat dikirim.
- `BisaDiunduh` untuk produk yang memiliki link unduhan.

`BukuCetak` mengimplementasikan `BisaDikirim`, sedangkan `BukuDigital` dan `BukuAudio` mengimplementasikan `BisaDiunduh`.

Dengan demikian, setiap jenis buku dapat digunakan sesuai kemampuan yang dimilikinya tanpa menghasilkan exception karena method yang tidak didukung.

## 4. Interface Segregation Principle (ISP)

### a. Bagian kode awal yang melanggar

Pada program awal terdapat interface `Produk` yang memiliki beberapa method sekaligus, yaitu `getJudul()`, `getPenulis()`, `getHarga()`, `getBeratGram()`, `linkUnduh()`, dan `getDurasiMenit()`.

### b. Masalah

Tidak semua jenis buku membutuhkan seluruh method tersebut.

Contohnya, buku cetak membutuhkan informasi berat, tetapi tidak membutuhkan link unduhan. Sebaliknya, buku digital membutuhkan link unduhan, tetapi tidak membutuhkan informasi berat fisik.

Hal ini membuat setiap produk dipaksa memiliki method yang sebenarnya tidak diperlukan.

### c. Perbaikan

Saya memisahkan interface berdasarkan kemampuan:

- `BisaDikirim` memiliki method `getBeratGram()`.
- `BisaDiunduh` memiliki method `linkUnduh()`.

Dengan demikian, setiap class hanya mengimplementasikan interface yang sesuai dengan kebutuhannya.

## 5. Dependency Inversion Principle (DIP)

### a. Bagian kode awal yang melanggar

Pada class `Toko`, terdapat dependency langsung terhadap class konkret, yaitu `EmailSender` dan `FileRiwayat`.

Contoh bagian kode awal: `EmailSender email = new EmailSender();` dan `FileRiwayat riwayat = new FileRiwayat();`.

### b. Masalah

Class `Toko` bergantung langsung pada implementasi tertentu. Jika cara penyimpanan riwayat atau pengiriman notifikasi berubah, class `Toko` juga perlu disesuaikan.

Hal ini membuat program memiliki ketergantungan yang terlalu kuat terhadap class konkret.

### c. Perbaikan

Saya membuat dua interface, yaitu:

- `RiwayatPenyimpan` sebagai kontrak untuk penyimpanan riwayat.
- `NotifikasiPengirim` sebagai kontrak untuk pengiriman notifikasi.

Kemudian interface tersebut diimplementasikan oleh `FileRiwayat` dan `EmailSender`.

Class `CheckoutService` menerima dependency melalui constructor, yaitu `StrukPrinter`, `RiwayatPenyimpan`, dan `NotifikasiPengirim`.

Object-object tersebut dibuat dan disusun di dalam method `main()` pada class `TokoBukuSolid`.

Dengan demikian, proses checkout tidak perlu membuat sendiri object penyimpanan riwayat maupun pengiriman notifikasi.

## 6. Penerapan YAGNI dan KISS

Menurut saya, tidak semua bagian program perlu dibuat menjadi interface atau abstract class. Contohnya, `StrukPrinter` tidak perlu memiliki interface tersendiri karena kebutuhan program saat ini hanya memiliki satu cara untuk mencetak struk. Begitu juga dengan `CheckoutService` yang cukup menggunakan satu class untuk mengatur proses checkout. Membuat abstraksi yang belum diperlukan justru dapat menambah kerumitan program. Oleh karena itu, saya menerapkan prinsip YAGNI dan KISS dengan membuat abstraksi hanya pada bagian yang memang membutuhkan fleksibilitas, seperti metode pembayaran, kemampuan pengiriman, kemampuan unduhan, penyimpanan riwayat, dan pengiriman notifikasi.

## Kesimpulan

Setelah melakukan refactoring, program Toko Buku memiliki struktur yang lebih terorganisasi dan menerapkan kelima prinsip SOLID. Setiap class memiliki tanggung jawab yang lebih jelas, penambahan jenis buku dan metode pembayaran dapat dilakukan dengan lebih mudah, interface dipisahkan berdasarkan kebutuhan, serta dependency diberikan melalui constructor. Hasil refactoring tetap mempertahankan keluaran program seperti versi awal.
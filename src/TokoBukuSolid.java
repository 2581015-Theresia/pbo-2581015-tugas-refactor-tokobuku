
public class TokoBukuSolid {

    public static void main(String[] args) {

        // Membuat keranjang
        Keranjang keranjang = new Keranjang();

        // Membuat buku cetak
        BukuCetak buku1 = new BukuCetak(
                "Pemrograman Java",
                "John Doe",
                120000,
                750
        );

        BukuCetak buku2 = new BukuCetak(
                "Algoritma Dasar",
                "Jane Smith",
                95000,
                400
        );

        // Membuat buku digital
        BukuDigital buku3 = new BukuDigital(
                "Belajar OOP",
                "Ani Wijaya",
                80000,
                12.5
        );

        // Membuat buku audio
        BukuAudio buku4 = new BukuAudio(
                "Kisah Programmer",
                "Budi Santoso",
                60000,
                240
        );

        // Memasukkan buku ke keranjang
        keranjang.tambah(buku1);
        keranjang.tambah(buku2);
        keranjang.tambah(buku3);
        keranjang.tambah(buku4);

        // Mendaftarkan kemampuan masing-masing buku
        keranjang.tambahUntukDikirim(buku1);
        keranjang.tambahUntukDikirim(buku2);

        keranjang.tambahUntukDiunduh(buku3);
        keranjang.tambahUntukDiunduh(buku4);

        // Membuat metode pembayaran
        MetodeBayar metode = new EWallet();

        // Membuat dependency checkout
        StrukPrinter printer = new StrukPrinter();
        RiwayatPenyimpan riwayat = new FileRiwayat();
        NotifikasiPengirim email = new EmailSender();

        // Constructor injection
        CheckoutService checkout = new CheckoutService(
                printer,
                riwayat,
                email
        );

        // Melakukan checkout
        checkout.checkout(
                "Sari",
                "sari@mail.com",
                metode,
                keranjang
        );
    }
}

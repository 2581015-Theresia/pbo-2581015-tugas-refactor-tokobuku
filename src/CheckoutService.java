
public class CheckoutService {

    private StrukPrinter printer;
    private RiwayatPenyimpan riwayat;
    private NotifikasiPengirim notifikasi;

    public CheckoutService(
            StrukPrinter printer,
            RiwayatPenyimpan riwayat,
            NotifikasiPengirim notifikasi) {

        this.printer = printer;
        this.riwayat = riwayat;
        this.notifikasi = notifikasi;
    }

    public void checkout(
            String pelanggan,
            String alamatEmail,
            MetodeBayar metode,
            Keranjang keranjang) {

        int total = keranjang.hitungTotal();

        int bayar = metode.totalBayar(total);

        // Mencetak struk
        printer.cetak(pelanggan, keranjang, metode, total, bayar);

        // Menyimpan riwayat
        riwayat.simpan(
                pelanggan + ";"
                        + keranjang.getIsi().size()
                        + " buku;"
                        + formatRupiah(bayar)
        );

        // Mengirim notifikasi email
        notifikasi.kirim(
                alamatEmail,
                "Terima kasih " + pelanggan
                        + ", total bayar " + formatRupiah(bayar)
        );
    }

    private String formatRupiah(int angka) {
        return String.format("Rp%,d", angka).replace(',', '.');
    }
}

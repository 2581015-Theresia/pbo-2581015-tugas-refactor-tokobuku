
public class StrukPrinter {

    public void cetak(
            String pelanggan,
            Keranjang keranjang,
            MetodeBayar metode,
            int total,
            int bayar) {

        System.out.println("================ STRUK =================");
        System.out.println("Pelanggan : " + pelanggan);

        for (Buku buku : keranjang.getIsi()) {
            System.out.println(
                    buku.getJudul() + " (" + buku.getPenulis() + ")"
            );

            System.out.println("  Harga       : "
                    + formatRupiah(buku.getHarga()));

            System.out.println("  Keterangan  : "
                    + buku.keterangan());

            System.out.println("  Harga akhir : "
                    + formatRupiah(buku.hargaAkhir()));
        }

        System.out.println("-----------------------------------------");
        System.out.println("Total belanja : " + formatRupiah(total));
        System.out.println("Metode bayar  : " + metode.nama());
        System.out.println("Total bayar   : " + formatRupiah(bayar));

        System.out.println("Berat kiriman : "
                + keranjang.hitungTotalBerat() + " gram");

        System.out.println("-------------- LINK UNDUH ---------------");

        for (BisaDiunduh buku : keranjang.getBarangUnduh()) {
            System.out.println(buku.linkUnduh());
        }

        System.out.println("-----------------------------------------");
    }

    private String formatRupiah(int angka) {
        return String.format("Rp%,d", angka).replace(',', '.');
    }
}

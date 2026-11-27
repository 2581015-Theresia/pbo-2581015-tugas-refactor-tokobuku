public abstract class Buku {

    private String judul;
    private String penulis;
    private int harga;

    public Buku(String judul, String penulis, int harga) {
        this.judul = judul;
        this.penulis = penulis;
        this.harga = harga;
    }

    public String getJudul() {
        return judul;
    }

    public String getPenulis() {
        return penulis;
    }

    public int getHarga() {
        return harga;
    }

    // Setiap jenis buku menentukan harga akhirnya sendiri
    public abstract int hargaAkhir();

    // Setiap jenis buku memiliki keterangannya sendiri
    public abstract String keterangan();

    // Mengubah angka menjadi format Rupiah
    protected static String formatRupiah(int angka) {
        String s = String.valueOf(angka);
        StringBuilder sb = new StringBuilder();
        int hitung = 0;

        for (int i = s.length() - 1; i >= 0; i--) {
            if (hitung > 0 && hitung % 3 == 0) {
                sb.append('.');
            }

            sb.append(s.charAt(i));
            hitung++;
        }

        return "Rp" + sb.reverse().toString();
    }
}

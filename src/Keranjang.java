
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Keranjang {

    private List<Buku> isi = new ArrayList<>();
    private List<BisaDikirim> barangKirim = new ArrayList<>();
    private List<BisaDiunduh> barangUnduh = new ArrayList<>();

    public void tambah(Buku buku) {
        isi.add(buku);
    }

    public void tambahUntukDikirim(BisaDikirim buku) {
        barangKirim.add(buku);
    }

    public void tambahUntukDiunduh(BisaDiunduh buku) {
        barangUnduh.add(buku);
    }

    public List<Buku> getIsi() {
        return Collections.unmodifiableList(isi);
    }

    public List<BisaDikirim> getBarangKirim() {
        return Collections.unmodifiableList(barangKirim);
    }

    public List<BisaDiunduh> getBarangUnduh() {
        return Collections.unmodifiableList(barangUnduh);
    }

    public int hitungTotal() {
        int total = 0;

        for (Buku buku : isi) {
            total += buku.hargaAkhir();
        }

        return total;
    }

    public int hitungTotalBerat() {
        int total = 0;

        for (BisaDikirim buku : barangKirim) {
            total += buku.getBeratGram();
        }

        return total;
    }
}

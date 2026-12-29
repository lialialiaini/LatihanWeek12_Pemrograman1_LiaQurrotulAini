public class Produk {
    private final String nama;
    private final int harga;
    private int stok;

    public Produk(String namaBarang, int hargaBarang, int stokAwal) {
        this.nama = namaBarang;
        this.harga = hargaBarang;
        this.stok = Math.max(0, stokAwal);
    }

    public String getNama() {
        return nama;
    }

    public boolean kurangiStok(int jumlahDiambil) {
        if (jumlahDiambil <= 0 || stok < jumlahDiambil) {
            return false;
        }
        stok = stok - jumlahDiambil;
        return true;
    }

    public void tampil() {
        System.out.println("[" + nama + "] Rp" + harga + " - sisa stok: " + stok);
    }
}

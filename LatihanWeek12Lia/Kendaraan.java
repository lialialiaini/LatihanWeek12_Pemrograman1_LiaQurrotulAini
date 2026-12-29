public class Kendaraan {
    private final String merk;
    private final int tahun;

    public Kendaraan(String merkUnit, int tahunProduksi) {
        this.merk = merkUnit;
        this.tahun = tahunProduksi;
    }

    public int umur(int tahunIni) {
        int selisih = tahunIni - tahun;
        return Math.max(0, selisih);
    }

    @Override
    public String toString() {
        return "Unit " + merk + " keluaran " + tahun;
    }
}

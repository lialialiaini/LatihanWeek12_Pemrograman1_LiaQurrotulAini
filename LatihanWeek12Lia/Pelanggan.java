public class Pelanggan {
    static int jumlahPelanggan = 0;
    private final String nama;

    public Pelanggan(String namaPelanggan) {
        this.nama = namaPelanggan;
        jumlahPelanggan += 1;
    }

    public String getNama() {
        return nama;
    }
}

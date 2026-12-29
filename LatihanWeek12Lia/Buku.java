public class Buku {
    private String judul;
    private String penulis;
    private int harga;

    public Buku(String judulBuku, String namaPenulis, int hargaSatuan) {
        judul = judulBuku;
        penulis = namaPenulis;
        harga = Math.max(0, hargaSatuan);
    }

    public String getJudul() {
        return judul;
    }

    public void tampil() {
        System.out.printf("Judul: %s | Penulis: %s | Harga: Rp%,d%n", judul, penulis, harga);
    }
}

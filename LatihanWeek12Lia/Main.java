public class Main {
    public static void main(String[] args) {
        System.out.println("-- Data Buku --");
        Buku[] koleksiBuku = {
            new Buku("Dasar OOP Java", "Raka", 90000),
            new Buku("Algoritma Lanjut", "Sinta", 110000)
        };
        for (Buku buku : koleksiBuku) {
            buku.tampil();
        }

        System.out.println("\n-- Kalkulasi Lingkaran --");
        Lingkaran lingkaran = new Lingkaran(14);
        System.out.printf("Luas: %.2f | Keliling: %.2f%n", lingkaran.luas(), lingkaran.keliling());

        System.out.println("\n-- Evaluasi Persegi Panjang --");
        PersegiPanjang bentukA = new PersegiPanjang(12, 6);
        PersegiPanjang bentukB = new PersegiPanjang(8, 8);
        cetakInfoBentuk("Bentuk A", bentukA);
        cetakInfoBentuk("Bentuk B", bentukB);

        System.out.println("\n-- Validasi IPK Mahasiswa --");
        Mahasiswa mhs = new Mahasiswa("Nadia", 3.4);
        mhs.setIpk(-0.5);
        mhs.setIpk(3.85);
        mhs.tampil();

        System.out.println("\n-- Manajemen Stok Produk --");
        Produk[] katalog = new Produk[3];
        katalog[0] = new Produk("Kopi Bubuk", 18000, 25);
        katalog[1] = new Produk("Teh Celup", 9500, 10);
        katalog[2] = new Produk("Gula Pasir", 14000, 40);

        System.out.println("Ambil 6 " + katalog[0].getNama() + ": " + katalog[0].kurangiStok(6));
        System.out.println("Ambil 15 " + katalog[1].getNama() + ": " + katalog[1].kurangiStok(15));
        for (Produk item : katalog) {
            item.tampil();
        }

        System.out.println("\n-- Informasi Kendaraan --");
        Kendaraan motor = new Kendaraan("Yamaha NMAX", 2021);
        int tahunAcuan = 2026;
        System.out.println(motor);
        System.out.println("Usia pakai (" + tahunAcuan + "): " + motor.umur(tahunAcuan) + " tahun");

        System.out.println("\n-- Rekap Pelanggan --");
        Pelanggan[] daftarMember = {
            new Pelanggan("Dimas"),
            new Pelanggan("Fani"),
            new Pelanggan("Gilang")
        };
        for (Pelanggan member : daftarMember) {
            System.out.println("- " + member.getNama());
        }
        System.out.println("Total objek Pelanggan: " + Pelanggan.jumlahPelanggan);
    }

    private static void cetakInfoBentuk(String label, PersegiPanjang bidang) {
        System.out.printf("%s -> Luas: %.1f, Keliling: %.1f, Persegi: %b%n",
                label, bidang.luas(), bidang.keliling(), bidang.persegi());
    }
}

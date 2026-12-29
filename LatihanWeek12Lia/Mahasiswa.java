public class Mahasiswa {
    private final String nama;
    private double ipk;

    public Mahasiswa(String namaMahasiswa, double ipkAwal) {
        this.nama = namaMahasiswa;
        setIpk(ipkAwal);
    }

    public double getIpk() {
        return ipk;
    }

    public void setIpk(double nilaiIpk) {
        boolean valid = nilaiIpk >= 0.0 && nilaiIpk <= 4.0;
        if (!valid) {
            System.out.println("Peringatan: IPK " + nilaiIpk + " di luar rentang 0.0 - 4.0");
            return;
        }
        this.ipk = nilaiIpk;
    }

    public void tampil() {
        System.out.printf("Mahasiswa: %s (IPK: %.2f)%n", nama, ipk);
    }
}

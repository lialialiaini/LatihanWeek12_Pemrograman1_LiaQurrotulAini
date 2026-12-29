public class PersegiPanjang {
    private final double panjang;
    private final double lebar;

    public PersegiPanjang(double panjang, double lebar) {
        this.panjang = panjang;
        this.lebar = lebar;
    }

    public double luas() {
        return panjang * lebar;
    }

    public double keliling() {
        return (panjang + lebar) * 2;
    }

    public boolean persegi() {
        return Double.compare(panjang, lebar) == 0;
    }
}

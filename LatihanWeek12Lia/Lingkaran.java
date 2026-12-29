public class Lingkaran {
    private final double jariJari;

    public Lingkaran(double jariJari) {
        this.jariJari = Math.max(0, jariJari);
    }

    public double luas() {
        return Math.PI * Math.pow(jariJari, 2);
    }

    public double keliling() {
        return 2 * Math.PI * jariJari;
    }
}

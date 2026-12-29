public class Lingkaran {

    double jariJari;

    Lingkaran(double jariJari) {
        this.jariJari = jariJari;
    }

    double luas() {
        return 3.14 * jariJari * jariJari;
    }

    double keliling() {
        return 2 * 3.14 * jariJari;
    }

    public static void main(String[] args) {

        Lingkaran l1 = new Lingkaran(7);

        System.out.println("Luas: " + l1.luas());
        System.out.println("Keliling: " + l1.keliling());
    }
}
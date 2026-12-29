public class PersegiPanjang {

    double panjang;
    double lebar;

    PersegiPanjang(double panjang, double lebar) {
        this.panjang = panjang;
        this.lebar = lebar;
    }

    double luas() {
        return panjang * lebar;
    }

    double keliling() {
        return 2 * (panjang + lebar);
    }

    boolean persegi() {
        return panjang == lebar;
    }

    public static void main(String[] args) {

        PersegiPanjang p1 = new PersegiPanjang(10, 10);

        System.out.println("Luas: " + p1.luas());
        System.out.println("Keliling: " + p1.keliling());
        System.out.println("Persegi: " + p1.persegi());
    }
}
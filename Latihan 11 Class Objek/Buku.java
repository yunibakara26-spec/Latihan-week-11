public class Buku {

    String judul;
    String penulis;
    double harga;

    // Constructor
    Buku(String judul, String penulis, int harga) {
        this.judul = judul;
        this.penulis = penulis;
        this.harga = harga;
    }

    // Method tampil
    void tampil() {
        System.out.println("Judul  : " + judul);
        System.out.println("Penulis: " + penulis);
        System.out.println("Harga  : " + harga);
    }

    public static void main(String[] args) {

        Buku b1 = new Buku("Laskar Pelangi", "Andrea Hirata", 85000);

        b1.tampil();
    }
}
public class Pelanggan {

    String nama;
    static int jumlah = 0;

    Pelanggan(String nama) {
        this.nama = nama;
        jumlah++;
    }

    void tampil() {
        System.out.println("Nama: " + nama);
    }

    public static void main(String[] args) {

        Pelanggan p1 = new Pelanggan("Andi");
        Pelanggan p2 = new Pelanggan("Budi");
        Pelanggan p3 = new Pelanggan("Citra");

        p1.tampil();
        p2.tampil();
        p3.tampil();

        System.out.println("Jumlah pelanggan: " + jumlah);
    }
}
public class Kendaraan {

    String nama;
    int tahunBeli;

    Kendaraan(String nama, int tahunBeli) {
        this.nama = nama;
        this.tahunBeli = tahunBeli;
    }

    int umur(int tahunIni) {
        return tahunIni - tahunBeli;
    }

    public String toString() {
        return "Nama: " + nama +
               ", Tahun Beli: " + tahunBeli;
    }

    public static void main(String[] args) {

        Kendaraan k1 = new Kendaraan("Avanza", 2020);

        System.out.println(k1);
        System.out.println("Umur: " + k1.umur(2026) + " tahun");
    }
}
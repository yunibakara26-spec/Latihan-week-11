public class Mahasiswa {

    String nama;
    private double ipk;

    Mahasiswa(String nama) {
        this.nama = nama;
    }

    // Setter
    void setIpk(double ipk) {
        if (ipk >= 0 && ipk <= 4) {
            this.ipk = ipk;
        } else {
            System.out.println("IPK tidak valid!");
        }
    }

    // Getter
    double getIpk() {
        return ipk;
    }

    public static void main(String[] args) {

        Mahasiswa m1 = new Mahasiswa("Yuni");

        m1.setIpk(3.8);

        System.out.println("Nama: " + m1.nama);
        System.out.println("IPK: " + m1.getIpk());

        m1.setIpk(5.0);
    }
}
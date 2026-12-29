public class Produk {

    String nama;
    int stok;

    Produk(String nama, int stok) {
        this.nama = nama;
        this.stok = stok;
    }

    void kurangiStok(int jumlah) {
        if (jumlah > 0 && jumlah <= stok) {
            stok -= jumlah;
            System.out.println("Stok berhasil dikurangi");
        } else {
            System.out.println("Stok tidak mencukupi!");
        }
    }

    void tampil() {
        System.out.println(nama + " - Stok: " + stok);
    }

    public static void main(String[] args) {

        Produk[] produk = {
            new Produk("Laptop", 10),
            new Produk("Mouse", 20),
            new Produk("Keyboard", 15)
        };

        produk[0].kurangiStok(3);

        for (int i = 0; i < produk.length; i++) {
            produk[i].tampil();
        }
    }
}
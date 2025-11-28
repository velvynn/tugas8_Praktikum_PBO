package tugas8;

public class Kasir {
    double harga;
    int jumlah;
    double diskon;

    // Constructor 1: hanya harga
    public Kasir(double harga) {
        this.harga = harga;
        this.jumlah = 1;
        this.diskon = 0;
    }

    // Constructor 2: harga dan jumlah
    public Kasir(double harga, int jumlah) {
        this.harga = harga;
        this.jumlah = jumlah;
        this.diskon = 0;
    }

    // Constructor 3: harga, jumlah, dan diskon
    public Kasir(double harga, int jumlah, double diskon) {
        this.harga = harga;
        this.jumlah = jumlah;
        this.diskon = diskon;
    }

    public double totalBayar() {
        double total = harga * jumlah;
        return total - (total * diskon / 100);
    }
}
package tugas8;

public class Persegi {
    int panjang;
    int lebar;

    public Persegi(int panjang, int lebar) {
        this.panjang = panjang;
        this.lebar = lebar;
    }

    public int luas() {
        return panjang * lebar;
    }
}
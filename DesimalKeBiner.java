package tugas8;

public class DesimalKeBiner {
    int angka;

    public DesimalKeBiner(int angka) {
        this.angka = angka;
    }

    public String konversi() {
        return Integer.toBinaryString(angka);
    }
}
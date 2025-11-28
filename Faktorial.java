package tugas8;

public class Faktorial {
    int n;

    public Faktorial(int n) {
        this.n = n;
    }

    public int hitung() {
        int hasil = 1;
        for (int i = 1; i <= n; i++) {
            hasil *= i;
        }
        return hasil;
    }
}
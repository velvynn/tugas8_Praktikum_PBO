package tugas8;

public class HitungRataRata {
    int[] nilai;

    public HitungRataRata(int[] nilai) {
        this.nilai = nilai;
    }

    public double hitung() {
        int total = 0;
        for (int i = 0; i < nilai.length; i++) {
            total += nilai[i];
        }
        return (double) total / nilai.length;
    }
}
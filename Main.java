package tugas8;

public class Main {
    public static void main(String[] args) {

        // 1. Faktorial
        Faktorial f = new Faktorial(5);
        System.out.println("Faktorial 5 = " + f.hitung());

        // 2. Pangkat
        Pangkat p = new Pangkat(2, 3);
        System.out.println("2 pangkat 3 = " + p.hitung());

        // 3. Desimal ke Biner
        DesimalKeBiner b = new DesimalKeBiner(10);
        System.out.println("Biner dari 10 = " + b.konversi());

        // 4. Kasir
        Kasir k = new Kasir(10000, 2, 10);
        System.out.println("Total Bayar = " + k.totalBayar());

        // 5. Luas Bidang Hitam
        Persegi luar = new Persegi(10, 5);
        Persegi dalam = new Persegi(8, 4);
        int luasHitam = luar.luas() - dalam.luas();
        System.out.println("Luas Bidang Hitam = " + luasHitam);

        // 6. Rata-rata Nilai
        int[] nilai = {80, 90, 70, 100};
        HitungRataRata r = new HitungRataRata(nilai);
        System.out.println("Rata-rata Nilai = " + r.hitung());

        // 7. Deret Angka
        int[] deret = {6, 12, 24, 48, 96};
        DeretAngka d = new DeretAngka();
        System.out.print("Deret Angka: ");
        d.tampilkan(deret);
    }
}
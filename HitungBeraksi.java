public class HitungBeraksi {
    public static void main(String[] args) {
        Hitung hitung = new Hitung();

        int hasil1 = hitung.tambah(5, 10);
        double hasil2 = hitung.tambah(3.5, 4.5);
        int hasil3 = hitung.tambah(1, 2, 3);

        System.out.println("Hasil tambah (int): " + hasil1); // Output: Hasil tambah (int): 15
        System.out.println("Hasil tambah (double): " + hasil2); // Output: Hasil tambah (double): 8.0
        System.out.println("Hasil tambah (int dengan 3 parameter): " + hasil3); // Output: Hasil tambah (int dengan 3 parameter): 6
    }
}

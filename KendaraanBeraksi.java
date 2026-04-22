public class KendaraanBeraksi {
    public static void main(String[] args) {
        Kendaraan mobil = new Mobil();
        Kendaraan sepeda = new Sepeda();

        mobil.bergerak(); // Output: Mobil bergerak dengan mesin
        sepeda.bergerak(); // Output: Sepeda bergerak dengan kayuhan
    }
}

public class MahlukHidupBeraksi {
    public static void main(String[] args) {
        MahlukHidup makhluk1 = new MahlukHidup();
        Hewan hewan1 = new Hewan();
        Manusia manusia1 = new Manusia();

        makhluk1.bernafas(); // Output: Mahluk hidup sedang bernafas
        hewan1.bernafas();   // Output: Hewan bernapas sesuai jenisnya
        manusia1.bernafas(); // Output: Manusia bernapas dengan paru-paru
    }
}

public class Mobil extends Kendaraan {
    void bergerak() {
        System.out.println("Mobil sedang bergerak");
    }

    public class sepeda extends Kendaraan {
        @Override
        void bergerak() {
            System.out.println("Sepeda sedang bergerak dengan dikayuh");
    
        
    }
}

public class Bentuk {
    public void gambar() {
        System.out.println("Gambar bentuk");
    }
}


class segitiga extends Bentuk {
    @Override
    public void gambar() {
        System.out.println("Gambar segitiga");
    }
}

class persegi extends Bentuk {
    @Override
    public void gambar() {
        System.out.println("Gambar persegi");
    }
}
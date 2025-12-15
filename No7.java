package TugasPBO_10_Muhammad_Rifa;

public class No7 { // class Main
    public static void main(String[] args) { // method Main
        Kendaraan k = new Kendaraan("Model Kendaraan");
        Mobil m = new Mobil("2020", "McLaren 2121", "Mobil Sport");
        Pesawat p = new Pesawat("1970", "Sukhoi", "Pesawat Besar");
        KapalLaut kl = new KapalLaut("KapalLawt", "Jemsii", "Kapal Hidup");
        
        k.informasi();
        m.informasi();
        p.informasi();
        kl.informasi();
    }
}

class Kendaraan {
    public String model;

    public Kendaraan(String model) {
        this.model = model;
    }
    
    public void informasi(){
        System.out.println("Ini kendaraan dengan Model : " + this.model);
    }
}

class Mobil extends Kendaraan {
    public String nama;
    public String jenis;

    public Mobil(String model, String nama, String jenis) {
        super(model);
        this.nama = nama;
        this.jenis = jenis;
    }

    @Override
    public void informasi() {
        System.out.println("Mobil : " + this.nama);
        System.out.println("Jenis : " + this.jenis);
        System.out.println("Model : " + this.model);
    }
    
}

class Pesawat extends Kendaraan {
    public String nama;
    public String jenis;

    public Pesawat(String model, String nama, String jenis) {
        super(model);
        this.nama = nama;
        this.jenis = jenis;
    }

    @Override
    public void informasi() {
        System.out.println("Pesawat : " + this.nama);
        System.out.println("Jenis : " + this.jenis);
        System.out.println("Model : " + this.model);
    }
    
}

class KapalLaut extends Kendaraan {
    public String nama;
    public String jenis;

    public KapalLaut(String model, String nama, String jenis) {
        super(model);
        this.nama = nama;
        this.jenis = jenis;
    }

    @Override
    public void informasi() {
        System.out.println("Kapal Laut : " + this.nama);
        System.out.println("Jenis : " + this.jenis);
        System.out.println("Model : " + this.model);
    }
    
}
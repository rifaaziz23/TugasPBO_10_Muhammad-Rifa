package TugasPBO_10_Muhammad_Rifa;

public class No1 {
    public static void main(String[] args) {
        Bentuk pp = new PersegiPanjang(10, 5);
        Bentuk bs = new BujurSangkar(7);
        Bentuk st = new Segitiga(4, 5);
        Bentuk l = new Lingkaran(7);
        
        
        System.out.println(pp.luas());
        System.out.println(bs.luas());
        System.out.println(st.luas());
        System.out.println(l.luas());
    }
}

class Bentuk {
    double luas() {
        System.out.println("Ini merupakan method luas dari Bentuk");
        return 0;
    }
}

class PersegiPanjang extends Bentuk {
    double panjang, lebar;
    
    public PersegiPanjang(double panjang, double lebar) {
        this.panjang = panjang;
        this.lebar = lebar;
    }
    
    @Override
    double luas() {
        System.out.print("Luas Persegi Panjang : ");
        return panjang * lebar;
    }
}

class BujurSangkar extends Bentuk {
    double sisi;

    public BujurSangkar(double sisi) {
        this.sisi = sisi;
    }

    @Override
    public double luas() {
        System.out.print("Luas Bujur Sangkar:");
        return sisi * sisi;
    }
}

class Segitiga extends Bentuk {
    double alas;
    double tinggi;

    public Segitiga(double alas, double tinggi) {
        this.alas = alas;
        this.tinggi = tinggi;
    }

    @Override
    public double luas() {
        System.out.print("Luas Segitiga:");
        return 0.5 * alas * tinggi;
    }
}

class Lingkaran extends Bentuk {
    double jariJari;

    public Lingkaran(double jariJari) {
        this.jariJari = jariJari;
    }

    @Override
    public double luas() {
        System.out.print("Luas Lingkaran:");
        return Math.PI * jariJari * jariJari;
    }
}
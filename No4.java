package TugasPBO_10_Muhammad_Rifa;

public class No4 {
    public static void main(String[] args) {
        Mahasiswaa mhs = new Mahasiswaa("Siti", "Perempuan", "998877", "Sistem Informasi");
        
        System.out.println(mhs.tampilkanInfo());
    }
}
class Manusiaa {
    protected String nama;
    protected String jenisKelamin;

    public Manusiaa(String nama, String jenisKelamin) {
        this.nama = nama;
        this.jenisKelamin = jenisKelamin;
    }

    public String tampilkanInfo() {
        return "Nama: " + nama + ", Gender: " + jenisKelamin;
    }
}

class Mahasiswaa extends Manusiaa {
    String nim;
    String jurusan;

    public Mahasiswaa(String nama, String jenisKelamin, String nim, String jurusan) {
        super(nama, jenisKelamin);
        this.nim = nim;
        this.jurusan = jurusan;
    }

    @Override
    public String tampilkanInfo() {
        return "Nama: " + this.nama + 
               ", Gender: " + this.jenisKelamin + 
               ", NIM: " + nim + 
               ", Jurusan: " + jurusan;
    }
}

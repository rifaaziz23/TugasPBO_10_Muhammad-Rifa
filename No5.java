public class No5 {
    public static void main(String[] args) {
        Mahasiswa mhs = new Mahasiswa("Siti", "Perempuan", "998877", "Sistem Informasi");
        
        System.out.println(mhs.tampilkanInfo());
    }
}
class Manusia {
    protected String nama;
    protected String jenisKelamin;

    public String getNama() {
        return nama;
    }

    public void setNama(String nama) {
        this.nama = nama;
    }

    public String getJenisKelamin() {
        return jenisKelamin;
    }

    public void setJenisKelamin(String jenisKelamin) {
        this.jenisKelamin = jenisKelamin;
    }

    public Manusia(String nama, String jenisKelamin) {
        this.nama = nama;
        this.jenisKelamin = jenisKelamin;
    }

    public String tampilkanInfo() {
        return "Nama: " + nama + ", Gender: " + jenisKelamin;
    }
}

class Mahasiswa extends Manusia {
    String nim;
    String jurusan;

    public Mahasiswa(String nama, String jenisKelamin, String nim, String jurusan) {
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

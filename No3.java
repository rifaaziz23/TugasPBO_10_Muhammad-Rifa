package TugasPBO_10_Muhammad_Rifa;

public class No3 {
    public static void main(String[] args) {
        Mahasiswa mhs = new Mahasiswa("Budi", "Laki-laki", "123456", "Teknik Informatika");

        System.out.println("Data Mahasiswa:");
        System.out.println(mhs.tampilkanInfo());
    }
}
class Manusia {
    String nama;
    String jenisKelamin;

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
        return super.tampilkanInfo() + ", NIM: " + nim + ", Jurusan: " + jurusan;
    }
}

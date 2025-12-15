package TugasPBO_10_Muhammad_Rifa;

public class No2 {
    public static void main(String[] args) {
        showUniv sh = new showUniv();
        
        System.out.println("Data Univesitas Cianjur");
        sh.namaUniv();
        sh.alamatUniv();
        sh.telpUniv();
        sh.ProvUniv();
        sh.NegaraUniv();
    }
}

interface DataUniv {
    void namaUniv();
    void alamatUniv();
    void telpUniv();
    void ProvUniv();
    void NegaraUniv();
}

class showUniv implements DataUniv{

    @Override
    public void namaUniv() {
        System.out.println("Nama Universitas : Universitas Suryakancana");
    }

    @Override
    public void alamatUniv() {
        System.out.println("Alamat           : Pasir Gede");
    }

    @Override
    public void telpUniv() {
        System.out.println("Telepon          : 08123-3210-3123");
    }

    @Override
    public void ProvUniv() {
        System.out.println("Provinsi         : Jawa Barat");
    }

    @Override
    public void NegaraUniv() {
        System.out.println("Negara           : Indonesia");
    }
    
}
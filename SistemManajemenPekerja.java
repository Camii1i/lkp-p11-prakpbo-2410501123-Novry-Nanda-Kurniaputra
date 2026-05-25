// Interface Tugas
interface Tugas {
    void laksanakanTugas();
    double hitungGaji();
}

// Abstract Class Pekerja
abstract class Pekerja implements Tugas {
    protected String nama;
    protected int id;

    // Constructor
    public Pekerja(String nama, int id) {
        this.nama = nama;
        this.id = id;
    }

    // Method menampilkan info pekerja
    public void tampilkanInfo() {
        System.out.println("ID Pekerja : " + id);
        System.out.println("Nama       : " + nama);
    }

    // Method abstract
    @Override
    public abstract double hitungGaji();
}

// Class PekerjaTetap
class PekerjaTetap extends Pekerja {
    private final double gajiBulanan;

    // Constructor
    public PekerjaTetap(String nama, int id, double gajiBulanan) {
        super(nama, id);
        this.gajiBulanan = gajiBulanan;
    }

    // Implementasi method tugas
    @Override
    public void laksanakanTugas() {
        System.out.println(nama + " sedang mengerjakan tugas kantor sebagai pekerja tetap.");
    }

    // Implementasi hitung gaji
    @Override
    public double hitungGaji() {
        return gajiBulanan;
    }
}

// Class PekerjaLepas
class PekerjaLepas extends Pekerja {
    private final int jumlahJamKerja;
    private final double upahPerJam;

    // Constructor
    public PekerjaLepas(String nama, int id, int jumlahJamKerja, double upahPerJam) {
        super(nama, id);
        this.jumlahJamKerja = jumlahJamKerja;
        this.upahPerJam = upahPerJam;
    }

    // Implementasi method tugas
    @Override
    public void laksanakanTugas() {
        System.out.println(nama + " sedang mengerjakan proyek freelance.");
    }

    // Implementasi hitung gaji
    @Override
    public double hitungGaji() {
        return jumlahJamKerja * upahPerJam;
    }
}

// Class SistemManajemenPekerja
public class SistemManajemenPekerja {

    public static void main(String[] args) {

        // Membuat objek pekerja tetap
        PekerjaTetap pekerja1 = new PekerjaTetap("Andi", 101, 7000000);

        // Membuat objek pekerja lepas
        PekerjaLepas pekerja2 = new PekerjaLepas("Budi", 102, 80, 50000);

        // Menampilkan info pekerja tetap
        System.out.println("=== PEKERJA TETAP ===");
        pekerja1.tampilkanInfo();
        pekerja1.laksanakanTugas();
        System.out.println("Gaji : Rp " + pekerja1.hitungGaji());

        System.out.println();

        // Menampilkan info pekerja lepas
        System.out.println("=== PEKERJA LEPAS ===");
        pekerja2.tampilkanInfo();
        pekerja2.laksanakanTugas();
        System.out.println("Gaji : Rp " + pekerja2.hitungGaji());
    }
}
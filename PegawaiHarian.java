/**
 * PegawaiHarian mewarisi Pegawai (extends).
 * Atribut tambahan: jamKerja dan upahPerJam.
 */
public class PegawaiHarian extends Pegawai {

    private int jamKerja;
    private double upahPerJam;

    public PegawaiHarian(String nama, String idPegawai, String posisi,
                         int jamKerja, double upahPerJam) {
        super(nama, idPegawai, posisi);
        this.jamKerja = jamKerja;
        this.upahPerJam = upahPerJam;
    }

    public int getJamKerja() { return jamKerja; }
    public void setJamKerja(int jamKerja) { this.jamKerja = jamKerja; }

    public double getUpahPerJam() { return upahPerJam; }
    public void setUpahPerJam(double upahPerJam) { this.upahPerJam = upahPerJam; }

    // Implementasi abstract method: gaji harian = jam kerja x upah per jam
    @Override
    public double hitungGaji() {
        return jamKerja * upahPerJam;
    }
}

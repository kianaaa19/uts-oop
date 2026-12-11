/**
 * PegawaiTetap mewarisi Pegawai (extends).
 * Atribut tambahan: gajiBulanan.
 */
public class PegawaiTetap extends Pegawai {

    private double gajiBulanan;

    // Constructor anak: kirim data dasar ke parent lewat super(), lalu isi atribut baru
    public PegawaiTetap(String nama, String idPegawai, String posisi, double gajiBulanan) {
        super(nama, idPegawai, posisi);
        this.gajiBulanan = gajiBulanan;
    }

    public double getGajiBulanan() { return gajiBulanan; }
    public void setGajiBulanan(double gajiBulanan) { this.gajiBulanan = gajiBulanan; }

    // Implementasi abstract method: gaji tetap = gaji bulanan
    @Override
    public double hitungGaji() {
        return gajiBulanan;
    }
}

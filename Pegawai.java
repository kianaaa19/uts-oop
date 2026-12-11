/**
 * Pegawai = SUPERCLASS yang bersifat ABSTRACT.
 * Tidak bisa dibuat object langsung (new Pegawai() akan error),
 * hanya jadi cetakan dasar untuk PegawaiTetap dan PegawaiHarian.
 */
public abstract class Pegawai {

    // Atribut dasar dibuat private (enkapsulasi)
    private String nama;
    private String idPegawai;
    private String posisi;

    // Constructor superclass
    public Pegawai(String nama, String idPegawai, String posisi) {
        this.nama = nama;
        this.idPegawai = idPegawai;
        this.posisi = posisi;
    }

    // Getter dan Setter
    public String getNama() { return nama; }
    public void setNama(String nama) { this.nama = nama; }

    public String getIdPegawai() { return idPegawai; }
    public void setIdPegawai(String idPegawai) { this.idPegawai = idPegawai; }

    public String getPosisi() { return posisi; }
    public void setPosisi(String posisi) { this.posisi = posisi; }

    // ABSTRACT METHOD: tidak punya isi, wajib di-override oleh class turunan
    public abstract double hitungGaji();
}

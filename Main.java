import java.util.Locale;

/**
 * Main: demonstrasi POLYMORPHISM.
 * Array bertipe Pegawai (superclass) diisi object PegawaiTetap dan PegawaiHarian.
 * Saat hitungGaji() dipanggil, Java otomatis memilih versi sesuai object aslinya.
 */
public class Main {

    public static void main(String[] args) {

        // Referensi bertipe Pegawai, objek aslinya subclass
        Pegawai[] daftarPegawai = new Pegawai[4];
        daftarPegawai[0] = new PegawaiTetap("Budi Santoso", "PGW-001", "Manajer Toko", 7500000);
        daftarPegawai[1] = new PegawaiTetap("Siti Aminah", "PGW-002", "Kasir", 4500000);
        daftarPegawai[2] = new PegawaiHarian("Andi Pratama", "PGW-003", "Penjaga Gudang", 20, 120000);
        daftarPegawai[3] = new PegawaiHarian("Dewi Lestari", "PGW-004", "Pramuniaga", 15, 100000);

        String garis = "+---------+-----------------+------------------+------------------+";
        System.out.println("DAFTAR PEGAWAI TOKO");
        System.out.println(garis);
        System.out.printf("| %-7s | %-15s | %-16s | %-16s |%n", "ID", "Nama", "Posisi", "Total Gaji");
        System.out.println(garis);

        double totalSemua = 0;
        for (Pegawai p : daftarPegawai) {
            double gaji = p.hitungGaji();   // POLYMORPHISM
            totalSemua += gaji;
            System.out.printf("| %-7s | %-15s | %-16s | Rp %13s |%n",
                    p.getIdPegawai(), p.getNama(), p.getPosisi(),
                    String.format(Locale.forLanguageTag("id-ID"), "%,.0f", gaji));
        }
        System.out.println(garis);
        System.out.printf("Total pengeluaran gaji: Rp %s%n",
                String.format(Locale.forLanguageTag("id-ID"), "%,.0f", totalSemua));
    }
}

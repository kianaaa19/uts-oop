# Sistem Manajemen Pegawai Toko (Java OOP)

Program konsol sederhana untuk menghitung dan menampilkan gaji pegawai toko.
Menerapkan abstract class, inheritance, constructor anak class, dan polymorphism.

## Struktur File
| File | Keterangan |
|---|---|
| `Pegawai.java` | Superclass abstract (nama, idPegawai, posisi) dan method abstract `hitungGaji()` |
| `PegawaiTetap.java` | Turunan Pegawai, atribut `gajiBulanan` |
| `PegawaiHarian.java` | Turunan Pegawai, atribut `jamKerja` dan `upahPerJam` |
| `Main.java` | Program utama, menampilkan data pegawai dengan polymorphism |

## Cara Menjalankan
```
javac *.java
java Main
```

## Konsep yang Dipakai
- **Abstract class dan method**: `Pegawai` tidak bisa dibuat object langsung.
- **Inheritance**: `PegawaiTetap` dan `PegawaiHarian` memakai `extends Pegawai`.
- **Constructor anak**: memanggil `super(...)` lalu mengisi atribut baru.
- **Enkapsulasi**: atribut `private` dengan getter dan setter.
- **Polymorphism**: array `Pegawai[]` berisi object anak, lalu `hitungGaji()` dipanggil dalam loop.

## Rumus Gaji
- Pegawai Tetap: `gajiBulanan`
- Pegawai Harian: `jamKerja x upahPerJam`

## Contoh Output
```
DAFTAR PEGAWAI TOKO
+---------+-----------------+------------------+------------------+
| ID      | Nama            | Posisi           | Total Gaji       |
+---------+-----------------+------------------+------------------+
| PGW-001 | Budi Santoso    | Manajer Toko     | Rp     7.500.000 |
| PGW-002 | Siti Aminah     | Kasir            | Rp     4.500.000 |
| PGW-003 | Andi Pratama    | Penjaga Gudang   | Rp     2.400.000 |
| PGW-004 | Dewi Lestari    | Pramuniaga       | Rp     1.500.000 |
+---------+-----------------+------------------+------------------+
Total pengeluaran gaji: Rp 15.900.000
```

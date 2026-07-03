/*
Nama : Muhammad Fajar Budiman
NPM  : 2210010475
*/

package tugas;

public class MainTugas {

    public static void main(String[] args) {

        Gudang gudang = new Gudang();

        // Array kategori
        String[] kategori = {
            "Makanan",
            "Minuman",
            "Elektronik"
        };

        System.out.println("===== KATEGORI =====");

        for (String k : kategori) {
            System.out.println(k);
        }

        System.out.println();

        // Tambah minimal 5 barang
        gudang.tambahBarang(new Barang("Beras", 80000, 20));
        gudang.tambahBarang(new Barang("Gula", 18000, 30));
        gudang.tambahBarang(new Barang("Teh", 12000, 15));
        gudang.tambahBarang(new Barang("Laptop", 7500000, 3));
        gudang.tambahBarang(new Barang("Mouse", 85000, 10));

        // Tampilkan
        gudang.tampilkanSemua();

        // Total nilai
        System.out.println("Total Nilai Persediaan = Rp" + gudang.totalNilai());

        // Simpan
        gudang.simpanKeBerkas("barang.txt");

        System.out.println("\n==========================");
        System.out.println("MEMBUAT GUDANG BARU");
        System.out.println("==========================");

        Gudang gudangBaru = new Gudang();

        gudangBaru.muatDariBerkas("barang.txt");

        gudangBaru.tampilkanSemua();

        System.out.println("Total Nilai Persediaan = Rp" + gudangBaru.totalNilai());

    }

}
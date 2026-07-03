package bagian2.bacatulis;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class LatihanMandiri {

    public static void main(String[] args) {
        String namaFile = "hari.txt";

        System.out.println("=== SOAL 1: Menulis 5 Hari awal & Membacanya ===");
        soalSatu(namaFile);
        System.out.println();

        System.out.println("=== SOAL 2: Menambahkan (Append) 2 Hari & Membaca Semua ===");
        soalDua(namaFile);
        System.out.println();

        System.out.println("=== SOAL 3: Menghitung Jumlah Baris ===");
        soalTiga(namaFile);
    }

    // 1. Tulis 5 nama hari ke dalam berkas, lalu baca kembali dan tampilkan ke layar
    public static void soalSatu(String namaFile) {
        String[] limaHari = {"Senin", "Selasa", "Rabu", "Kamis", "Jumat"};

        // Menulis ke file (overwrite mode secara default)
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(namaFile))) {
            for (String hari : limaHari) {
                writer.write(hari);
                writer.newLine();
            }
            System.out.println("[Sukses] 5 hari berhasil ditulis ke " + namaFile);
        } catch (IOException e) {
            System.out.println("Terjadi kesalahan saat menulis file: " + e.getMessage());
        }

        // Membaca kembali dan menampilkan ke layar
        System.out.println("Isi file saat ini:");
        bacaDanTampilkanFile(namaFile);
    }

    // 2. Tambahkan (append) 2 nama hari lagi tanpa menghapus isi sebelumnya, lalu tampilkan
    public static void soalDua(String namaFile) {
        String[] duaHariTambahan = {"Sabtu", "Minggu"};

        // Menambahkan ke file (menggunakan parameter true pada FileWriter untuk mode append)
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(namaFile, true))) {
            for (String hari : duaHariTambahan) {
                writer.write(hari);
                writer.newLine();
            }
            System.out.println("[Sukses] 2 hari tambahan berhasil ditambahkan.");
        } catch (IOException e) {
            System.out.println("Terjadi kesalahan saat menambah file: " + e.getMessage());
        }

        // Membaca kembali seluruh isinya
        System.out.println("Isi file setelah di-append:");
        bacaDanTampilkanFile(namaFile);
    }

    // 3. Baca berkas lalu hitung dan tampilkan berapa banyak baris yang ada di dalamnya
    public static void soalTiga(String namaFile) {
        int jumlahBaris = 0;

        try (BufferedReader reader = new BufferedReader(new FileReader(namaFile))) {
            while (reader.readLine() != null) {
                jumlahBaris++;
            }
            System.out.println("Jumlah total baris di dalam berkas '" + namaFile + "' adalah: " + jumlahBaris + " baris.");
        } catch (IOException e) {
            System.out.println("Terjadi kesalahan saat membaca file: " + e.getMessage());
        }
    }

    // Helper method untuk membaca dan menampilkan isi file agar tidak duplikasi kode
    private static void bacaDanTampilkanFile(String namaFile) {
        try (BufferedReader reader = new BufferedReader(new FileReader(namaFile))) {
            String baris;
            while ((baris = reader.readLine()) != null) {
                System.out.println("- " + baris);
            }
        } catch (IOException e) {
            System.out.println("Terjadi kesalahan saat membaca file: " + e.getMessage());
        }
    }
}
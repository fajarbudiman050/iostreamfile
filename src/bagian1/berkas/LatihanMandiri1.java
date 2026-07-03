package bagian1.berkas;

import java.io.File;

public class LatihanMandiri1 {
    public static void main(String[] args) {
        // 1. Buat objek File yang menunjuk laporan.txt
        File file = new File("laporan.txt");

        System.out.println("=== Pengecekan Berkas laporan.txt ===");
        
        // Tampilkan apakah berkas tersebut ada
        if (file.exists()) {
            System.out.println("Status: Berkas ditemukan.");
            // Jika ada, tampilkan ukurannya dalam byte
            System.out.println("Ukuran berkas: " + file.length() + " byte");
        } else {
            System.out.println("Status: Berkas TIDAK ditemukan.");
            System.out.println("(Catatan: Buat file 'laporan.txt' di folder project untuk melihat ukurannya)");
        }
    }
}
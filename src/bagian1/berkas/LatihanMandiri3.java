package bagian1.berkas;

import java.io.File;
import java.io.IOException;

public class LatihanMandiri3 {
    public static void main(String[] args) {
        // 3. Buat objek File sementara.txt
        File fileSementara = new File("sementara.txt");

        System.out.println("=== Pengelolaan Berkas sementara.txt ===");

        try {
            // Buat berkasnya fisik menggunakan createNewFile()
            if (fileSementara.createNewFile()) {
                System.out.println("-> Berkas berhasil dibuat.");
            }

            // Tampilkan status keberadaan berkas SEBELUM dihapus
            System.out.println("Status sebelum dihapus (exists()): " + fileSementara.exists());

            // Hapus kembali dengan method delete()
            boolean isDeleted = fileSementara.delete();

            if (isDeleted) {
                System.out.println("-> Berkas berhasil dihapus.");
            } else {
                System.out.println("-> Berkas gagal dihapus.");
            }

            // Tampilkan status keberadaan berkas SESUDAH dihapus
            System.out.println("Status sesudah dihapus (exists()): " + fileSementara.exists());

        } catch (IOException e) {
            System.out.println("Terjadi kesalahan/error: " + e.getMessage());
        }
    }
}
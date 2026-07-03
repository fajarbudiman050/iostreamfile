package bagian1.berkas;

import java.io.File;

public class LatihanMandiri2 {
    public static void main(String[] args) {
        // 2. Buat objek File untuk folder bernama arsip
        File folder = new File("arsip");

        System.out.println("=== Pembuatan Folder arsip ===");
        
        // Membuat folder menggunakan method mkdir()
        boolean isCreated = folder.mkdir();

        // Tampilkan pesan berhasil atau gagal berdasarkan nilai return mkdir()
        if (isCreated) {
            System.out.println("Pesan: Folder 'arsip' BERHASIL dibuat.");
        } else {
            System.out.println("Pesan: Folder 'arsip' GAGAL dibuat.");
            System.out.println("(Kemungkinan penyebab: Folder sudah ada atau tidak ada izin akses)");
        }
    }
}
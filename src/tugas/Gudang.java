package tugas;

import java.util.ArrayList;
import java.io.*;

public class Gudang {

    private ArrayList<Barang> daftarBarang = new ArrayList<>();

    // Menambah barang
    public void tambahBarang(Barang barang) {
        daftarBarang.add(barang);
    }

    // Menampilkan semua barang
    public void tampilkanSemua() {
        System.out.println("===== DAFTAR BARANG =====");

        for (Barang b : daftarBarang) {
            b.info();
        }
    }

    // Menyimpan ke file
    public void simpanKeBerkas(String namaFile) {

        try {

            PrintWriter pw = new PrintWriter(new FileWriter(namaFile));

            for (Barang b : daftarBarang) {
                pw.println(b.keBaris());
            }

            pw.close();

            System.out.println("Data berhasil disimpan.");

        } catch (IOException e) {
            System.out.println("Gagal menyimpan file.");
        }

    }

    // Memuat dari file
    public void muatDariBerkas(String namaFile) {

        daftarBarang.clear();

        try {

            BufferedReader br = new BufferedReader(new FileReader(namaFile));

            String baris;

            while ((baris = br.readLine()) != null) {

                String[] data = baris.split(";");

                String nama = data[0];
                double harga = Double.parseDouble(data[1]);
                int stok = Integer.parseInt(data[2]);

                tambahBarang(new Barang(nama, harga, stok));
            }

            br.close();

            System.out.println("Data berhasil dimuat.");

        } catch (IOException e) {
            System.out.println("Gagal membaca file.");
        }

    }

    // Total nilai stok
    public double totalNilai() {

        double total = 0;

        for (Barang b : daftarBarang) {

            total += b.getHarga() * b.getStok();

        }

        return total;

    }

}
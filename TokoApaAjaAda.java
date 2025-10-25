package Pertemuan8;

import java.util.Scanner;

public class TokoApaAjaAda {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Judul program
        System.out.println("TOKO APA AJA ADA");
        System.out.println("********************");

        int jml = 0;
        boolean valid = false;

        // Validasi input jumlah barang
        while (!valid) {
            System.out.print("Masukkan Jumlah Item Barang : ");
            if (input.hasNextInt()) {
                jml = input.nextInt();
                valid = true;
            } else {
                System.out.println("Input harus berupa angka! Silakan coba lagi.");
                input.next(); // hapus input salah
            }
        }

        // Deklarasi array
        String[] kode = new String[jml];
        String[] namaBarang = new String[jml];
        int[] harga = new int[jml];
        int[] jumlahBeli = new int[jml];
        int[] jumlahBayar = new int[jml];

        // Input data barang
        for (int i = 0; i < jml; i++) {
            System.out.println("\nData ke " + (i + 1));
            System.out.print("Masukkan Kode atau Nama Barang : ");
            String inputBarang = input.next().toLowerCase(); // ubah ke huruf kecil semua

            System.out.print("Masukkan Jumlah Beli : ");
            while (!input.hasNextInt()) {
                System.out.println(" Jumlah beli harus berupa angka! Coba lagi.");
                input.next();
                System.out.print("Masukkan Jumlah Beli : ");
            }
            jumlahBeli[i] = input.nextInt();

            // Menentukan nama barang dan harga berdasarkan input (kode atau nama)
            if (inputBarang.equals("a001") || inputBarang.equals("buku")) {
                kode[i] = "a001";
                namaBarang[i] = "Buku";
                harga[i] = 3000;
            } else if (inputBarang.equals("a002") || inputBarang.equals("pensil")) {
                kode[i] = "a002";
                namaBarang[i] = "Pensil";
                harga[i] = 4000;
            } else if (inputBarang.equals("a003") || inputBarang.equals("pulpen")) {
                kode[i] = "a003";
                namaBarang[i] = "Pulpen";
                harga[i] = 5000;
            } else {
                kode[i] = "-";
                namaBarang[i] = "Barang Tidak Dikenal";
                harga[i] = 0;
            }

            jumlahBayar[i] = harga[i] * jumlahBeli[i];
        }

        // Menampilkan hasil
        System.out.println("\nTOKO APA AJA ADA");
        System.out.println("***************************");
        System.out.println("No  Kode   Nama Barang     Harga   Jumlah Beli   Jumlah Bayar");
        System.out.println("==============================================================");

        int totalBayar = 0;
        for (int i = 0; i < jml; i++) {
            System.out.printf("%-3d %-6s %-15s %-8d %-12d %-10d\n",
                    (i + 1), kode[i], namaBarang[i], harga[i], jumlahBeli[i], jumlahBayar[i]);
            totalBayar += jumlahBayar[i];
        }

        System.out.println("==============================================================");
        System.out.println("Total Bayar : " + totalBayar);
    }
}

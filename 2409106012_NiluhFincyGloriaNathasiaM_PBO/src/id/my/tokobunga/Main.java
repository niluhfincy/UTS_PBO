package id.my.tokobunga;

import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    static ArrayList<Bunga> daftarBunga = new ArrayList<>();
    static Scanner input = new Scanner(System.in);

    public static void main(String[] args) {

        int pilihan;

        do {
            System.out.println("\n===== SISTEM PENJUALAN BUNGA =====");
            System.out.println("1. Tambah Data");
            System.out.println("2. Lihat Data");
            System.out.println("3. Update Data");
            System.out.println("4. Hapus Data");
            System.out.println("5. Exit");
            System.out.print("Pilih menu: ");

            pilihan = input.nextInt();
            input.nextLine();

            switch (pilihan) {
                case 1:
                    tambahBunga();
                    break;
                case 2:
                    lihatBunga();
                    break;
                case 3:
                    updateBunga();
                    break;
                case 4:
                    hapusBunga();
                    break;
                case 5:
                    System.out.println("Program selesai.");
                    break;
                default:
                    System.out.println("Pilihan tidak tersedia.");
            }

        } while (pilihan != 5);
    }

    // CREATE
    static void tambahBunga() {

        System.out.println("Pilih Jenis:");
        System.out.println("1. Bunga Hias");
        System.out.println("2. Bunga Papan");
        System.out.print("Pilihan: ");
        int jenis = input.nextInt();
        input.nextLine();

        Bunga bunga;

        if (jenis == 1) {
            bunga = new BungaHias();

            System.out.print("Warna: ");
            ((BungaHias) bunga).setWarna(input.nextLine());

        } else {
            bunga = new BungaPapan();

            System.out.print("Ucapan: ");
            ((BungaPapan) bunga).setUcapan(input.nextLine());
        }

        System.out.print("Nama: ");
        bunga.setNama(input.nextLine());

        System.out.print("Harga: ");
        bunga.setHarga(input.nextInt());

        System.out.print("Stok: ");
        bunga.setStok(input.nextInt());
        input.nextLine();

        daftarBunga.add(bunga);

        System.out.println("Data berhasil ditambahkan.");
    }

    // READ
    static void lihatBunga() {

        if (daftarBunga.isEmpty()) {
            System.out.println("Data kosong.");
        } else {
            for (int i = 0; i < daftarBunga.size(); i++) {
                System.out.println("\nIndex: " + i);

                Bunga bunga = daftarBunga.get(i);
                bunga.tampilkan();

                if (bunga instanceof AksiBunga) {
                    AksiBunga aksi = (AksiBunga) bunga;
                    aksi.rawat();
                    aksi.kirim();
                }
            }
        }
    }

    // UPDATE
    static void updateBunga() {

        lihatBunga();

        System.out.print("Masukkan index: ");
        int index = input.nextInt();
        input.nextLine();

        if (index >= 0 && index < daftarBunga.size()) {

            Bunga bunga = daftarBunga.get(index);

            System.out.print("Nama baru: ");
            bunga.setNama(input.nextLine());

            System.out.print("Harga baru: ");
            bunga.setHarga(input.nextInt());

            System.out.print("Stok baru: ");
            bunga.setStok(input.nextInt());
            input.nextLine();

            System.out.println("Data berhasil diupdate.");
        } else {
            System.out.println("Index tidak valid.");
        }
    }

    // DELETE
    static void hapusBunga() {

        lihatBunga();

        System.out.print("Masukkan index: ");
        int index = input.nextInt();

        if (index >= 0 && index < daftarBunga.size()) {
            daftarBunga.remove(index);
            System.out.println("Data berhasil dihapus.");
        } else {
            System.out.println("Index tidak valid.");
        }
    }
}
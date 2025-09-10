package id.ac.polban.app;

import id.ac.polban.model.Dokter;
import id.ac.polban.model.Pasien;
import id.ac.polban.model.Poli;
import id.ac.polban.service.RumahSakitService;
import java.util.Scanner;

public class SistemRegistrasi {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        boolean jalan = true;

        System.out.println("================================================");
        System.out.println("     SISTEM REGISTRASI PASIEN RUMAH SAKIT");
        System.out.println("================================================");

        while (jalan) {
            System.out.println("\n=== MENU UTAMA ===");
            System.out.println("1. Daftarkan Pasien");
            System.out.println("2. Lihat Semua Pasien");
            System.out.println("3. Lihat Daftar Poli");
            System.out.println("4. Lihat Statistik Rumah Sakit");
            System.out.println("5. Cari Pasien berdasarkan No. Antrian");
            System.out.println("0. Keluar");
            System.out.print("Pilih menu: ");

            int pilih = -1;
            try {
                pilih = Integer.parseInt(sc.nextLine());
            } catch (Exception e) {
                System.out.println("❌ Input tidak valid! Masukkan angka.");
                continue;
            }

            switch (pilih) {
                case 1:
                    System.out.print("Nama Pasien: ");
                    String nama = sc.nextLine();

                    System.out.print("Umur: ");
                    int umur = Integer.parseInt(sc.nextLine());

                    System.out.print("Keluhan: ");
                    String keluhan = sc.nextLine();

                    System.out.print("Nama Poli: ");
                    String namaPoli = sc.nextLine();

                    RumahSakitService.tambahPasienKePoli(nama, umur, keluhan, namaPoli);
                    break;

                case 2:
                    Pasien.tampilkanSemuaPasien();
                    break;

                case 3:
                    RumahSakitService.tampilkanDaftarPoli();
                    break;

                case 4:
                    RumahSakitService.tampilkanStatistik();
                    break;

                case 5:
                    System.out.print("Masukkan nomor antrian pasien: ");
                    int no = Integer.parseInt(sc.nextLine());
                    Pasien.PasienData p = Pasien.getPasienByNomorAntrian(no);
                    if (p != null) {
                        p.tampilkanInfo();
                    } else {
                        System.out.println("❌ Pasien tidak ditemukan.");
                    }
                    break;

                case 0:
                    jalan = false;
                    System.out.println("👋 Terima kasih, sistem ditutup.");
                    break;

                default:
                    System.out.println("❌ Pilihan tidak tersedia.");
            }
        }
        sc.close();
    }
}

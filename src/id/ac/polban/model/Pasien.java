package id.ac.polban.model;

import java.util.ArrayList;
import java.util.List;

public class Pasien {
    private static List<PasienData> daftarPasien = new ArrayList<>();
    private static int totalPasien = 0; // Static variable untuk menghitung total pasien
    
    // Inner class untuk menyimpan data pasien
    public static class PasienData {
        private String nama;
        private int umur;
        private String keluhan;
        private int nomorAntrian;
        
        public PasienData(String nama, int umur, String keluhan, int nomorAntrian) {
            this.nama = nama;
            this.umur = umur;
            this.keluhan = keluhan;
            this.nomorAntrian = nomorAntrian;
        }
        
        // Getter untuk PasienData
        public String getNama() { return nama; }
        public int getUmur() { return umur; }
        public String getKeluhan() { return keluhan; }
        public int getNomorAntrian() { return nomorAntrian; }
        
        // Setter untuk PasienData
        public void setNama(String nama) { this.nama = nama; }
        public void setUmur(int umur) { 
            if (Pasien.isUmurValid(umur)) {
                this.umur = umur; 
            }
        }
        public void setKeluhan(String keluhan) { this.keluhan = keluhan; }
        
        // Method untuk menampilkan info pasien
        public void tampilkanInfo() {
            System.out.println("No. Antrian   : " + nomorAntrian);
            System.out.println("Nama Pasien   : " + nama);
            System.out.println("Umur          : " + umur + " tahun");
            System.out.println("Keluhan       : " + keluhan);
            System.out.println("-----------------------------");
        }
    }
    
    // Static method untuk menambah pasien baru
    public static PasienData tambahPasien(String nama, int umur, String keluhan) {
        totalPasien++;
        PasienData pasienBaru = new PasienData(nama, umur, keluhan, totalPasien);
        daftarPasien.add(pasienBaru);
        return pasienBaru;
    }
    
    // Static method untuk mendapatkan total pasien
    public static int getTotalPasien() {
        return totalPasien;
    }
    
    // Static method untuk validasi umur
    public static boolean isUmurValid(int umur) {
        return umur > 0 && umur <= 150;
    }
    
    // Static method untuk mendapatkan pasien berdasarkan nomor antrian
    public static PasienData getPasienByNomorAntrian(int nomorAntrian) {
        for (PasienData pasien : daftarPasien) {
            if (pasien.getNomorAntrian() == nomorAntrian) {
                return pasien;
            }
        }
        return null;
    }
    
    // Static method untuk mendapatkan semua pasien
    public static List<PasienData> getAllPasien() {
        return new ArrayList<>(daftarPasien);
    }
    
    // Static method untuk menampilkan semua pasien
    public static void tampilkanSemuaPasien() {
        if (daftarPasien.isEmpty()) {
            System.out.println("Belum ada pasien yang terdaftar.");
        } else {
            for (PasienData pasien : daftarPasien) {
                pasien.tampilkanInfo();
            }
        }
    }
}
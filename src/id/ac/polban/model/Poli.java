package id.ac.polban.model;

import java.util.ArrayList;
import java.util.List;

public class Poli {
    private static List<PoliData> daftarPoli = new ArrayList<>();
    private static int totalPoli = 0; // Static variable untuk menghitung total poli
    
    // Inner class untuk menyimpan data poli
    public static class PoliData {
        private String namaPoli;
        private List<Pasien.PasienData> daftarPasienPoli;
        
        public PoliData(String namaPoli) {
            this.namaPoli = namaPoli;
            this.daftarPasienPoli = new ArrayList<>();
        }
        
        // Method untuk menambah pasien ke poli
        public void tambahPasien(Pasien.PasienData pasien) {
            daftarPasienPoli.add(pasien);
            System.out.println("Pasien " + pasien.getNama() + 
                             " berhasil ditambahkan ke " + namaPoli + 
                             " dengan nomor antrian " + pasien.getNomorAntrian());
        }
        
        // Method untuk menghitung jumlah pasien
        public int getJumlahPasien() {
            return daftarPasienPoli.size();
        }
        
        // Getter untuk nama poli
        public String getNamaPoli() { return namaPoli; }
        
        // Method untuk menampilkan info poli dan daftar pasien
        public void tampilkanInfoPoli() {
            System.out.println("=== " + namaPoli + " ===");
            Dokter.tampilkanInfo(); // Menggunakan static method dari Dokter
            System.out.println("Jumlah Pasien: " + getJumlahPasien());
            System.out.println("Daftar Pasien:");
            if (daftarPasienPoli.isEmpty()) {
                System.out.println("Belum ada pasien yang terdaftar.");
            } else {
                for (Pasien.PasienData p : daftarPasienPoli) {
                    p.tampilkanInfo();
                }
            }
            System.out.println();
        }
        
        // Method untuk mendapatkan daftar pasien di poli ini
        public List<Pasien.PasienData> getDaftarPasien() {
            return new ArrayList<>(daftarPasienPoli);
        }
    }
    
    // Static method untuk membuat poli baru
    public static PoliData buatPoli(String namaPoli) {
        totalPoli++;
        PoliData poliBaru = new PoliData(namaPoli);
        daftarPoli.add(poliBaru);
        return poliBaru;
    }
    
    // Static method untuk mendapatkan total poli
    public static int getTotalPoli() {
        return totalPoli;
    }
    
    // Static method untuk mencari poli berdasarkan nama
    public static PoliData cariPoliByNama(String namaPoli) {
        for (PoliData poli : daftarPoli) {
            if (poli.getNamaPoli().equalsIgnoreCase(namaPoli)) {
                return poli;
            }
        }
        return null;
    }
    
    // Static method untuk mendapatkan semua poli
    public static List<PoliData> getAllPoli() {
        return new ArrayList<>(daftarPoli);
    }
    
    // Static method untuk menampilkan semua poli
    public static void tampilkanSemuaPoli() {
        if (daftarPoli.isEmpty()) {
            System.out.println("Belum ada poli yang dibuat.");
        } else {
            for (PoliData poli : daftarPoli) {
                poli.tampilkanInfoPoli();
            }
        }
    }
    
    // Static method untuk menampilkan statistik
    public static void tampilkanStatistik() {
        System.out.println("=== STATISTIK RUMAH SAKIT ===");
        System.out.println("Total Poli: " + getTotalPoli());
        System.out.println("Total Dokter: " + Dokter.getTotalDokter());
        System.out.println("Total Pasien: " + Pasien.getTotalPasien());
        System.out.println("==============================");
    }
}
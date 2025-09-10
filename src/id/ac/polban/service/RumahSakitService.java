package id.ac.polban.service;

import id.ac.polban.model.Dokter;
import id.ac.polban.model.Pasien;
import id.ac.polban.model.Poli;
import java.util.ArrayList;
import java.util.List;

public class RumahSakitService {
    private static List<Poli.PoliData> daftarPoli = new ArrayList<>();
    private static boolean isInitialized = false; // Flag untuk memastikan inisialisasi hanya sekali
    
    // Static block untuk inisialisasi otomatis saat class pertama kali di-load
    static {
        initializeService();
    }
    
    // Private constructor untuk mencegah instantiation
    private RumahSakitService() {
        // Prevent instantiation
    }
    
    // Static method untuk inisialisasi service
    public static void initializeService() {
        if (!isInitialized) {
            initializePoli();
            isInitialized = true;
            System.out.println("RumahSakitService berhasil diinisialisasi.");
        }
    }
    
    // Static method untuk initialize poli default
    private static void initializePoli() {
        // Set dokter-dokter default (karena Dokter sekarang static, kita hanya bisa set satu per satu)
        // Untuk demo, kita buat poli dengan dokter yang berbeda secara bergantian
        
        // Poli Umum
        Dokter.setDokter("Dr. Hakim", "Umum");
        Poli.PoliData poliUmum = Poli.buatPoli("Poli Umum");
        daftarPoli.add(poliUmum);
        
        // Untuk Poli Gigi, kita perlu ganti dokter
        Dokter.setDokter("Dr. Revan", "Gigi");
        Poli.PoliData poliGigi = Poli.buatPoli("Poli Gigi");
        daftarPoli.add(poliGigi);
        
        // Untuk Poli THT, kita perlu ganti dokter lagi
        Dokter.setDokter("Dr. Rina", "THT");
        Poli.PoliData poliTHT = Poli.buatPoli("Poli THT");
        daftarPoli.add(poliTHT);
        
        // Set kembali ke dokter umum sebagai default
        Dokter.setDokter("Dr. Hakim", "Umum");
    }
    
    // Static method untuk mendapatkan poli berdasarkan indeks
    public static Poli.PoliData getPoli(int index) {
        if (index >= 0 && index < daftarPoli.size()) {
            return daftarPoli.get(index);
        }
        return null;
    }
    
    // Static method untuk mendapatkan poli berdasarkan nama
    public static Poli.PoliData getPoliByNama(String namaPoli) {
        for (Poli.PoliData poli : daftarPoli) {
            if (poli.getNamaPoli().equalsIgnoreCase(namaPoli)) {
                return poli;
            }
        }
        return null;
    }
    
    // Static method untuk menampilkan semua poli
    public static void tampilkanSemuaPoli() {
        System.out.println("\n=== DAFTAR PASIEN PER POLI ===");
        if (daftarPoli.isEmpty()) {
            System.out.println("Belum ada poli yang tersedia.");
        } else {
            for (Poli.PoliData poli : daftarPoli) {
                poli.tampilkanInfoPoli();
            }
        }
    }
    
    // Static method untuk menampilkan daftar nama poli saja
    public static void tampilkanDaftarPoli() {
        System.out.println("\n=== DAFTAR POLI TERSEDIA ===");
        if (daftarPoli.isEmpty()) {
            System.out.println("Belum ada poli yang tersedia.");
        } else {
            for (int i = 0; i < daftarPoli.size(); i++) {
                System.out.println((i + 1) + ". " + daftarPoli.get(i).getNamaPoli());
            }
        }
        System.out.println("=============================");
    }
    
    // Static method untuk menampilkan statistik rumah sakit
    public static void tampilkanStatistik() {
        System.out.println("\n=== STATISTIK RUMAH SAKIT ===");
        System.out.println("Total Dokter  : " + Dokter.getTotalDokter());
        System.out.println("Total Pasien  : " + Pasien.getTotalPasien());
        System.out.println("Total Poli    : " + Poli.getTotalPoli());
        System.out.println("Poli Service  : " + daftarPoli.size() + " poli aktif");
        System.out.println("==============================");
    }
    
    // Static method untuk validasi input dengan dependency ke Pasien
    public static boolean validasiPasienBaru(String nama, int umur, String keluhan) {
        // Dependency: RumahSakitService menggunakan static method dari Pasien
        if (!Pasien.isUmurValid(umur)) {
            System.out.println("Umur tidak valid! Harus antara 1-150 tahun.");
            return false;
        }
        
        if (nama == null || nama.trim().isEmpty()) {
            System.out.println("Nama tidak boleh kosong!");
            return false;
        }
        
        if (keluhan == null || keluhan.trim().isEmpty()) {
            System.out.println("Keluhan tidak boleh kosong!");
            return false;
        }
        
        return true;
    }
    
    // Static method untuk menambah pasien ke poli tertentu
    public static boolean tambahPasienKePoli(String namaPasien, int umurPasien, 
                                           String keluhanPasien, String namaPoli) {
        // Validasi input
        if (!validasiPasienBaru(namaPasien, umurPasien, keluhanPasien)) {
            return false;
        }
        
        // Cari poli
        Poli.PoliData poli = getPoliByNama(namaPoli);
        if (poli == null) {
            System.out.println("Poli '" + namaPoli + "' tidak ditemukan!");
            return false;
        }
        
        // Buat pasien baru dan tambahkan ke poli
        Pasien.PasienData pasienBaru = Pasien.tambahPasien(namaPasien, umurPasien, keluhanPasien);
        poli.tambahPasien(pasienBaru);
        
        return true;
    }
    
    // Static method untuk menambah pasien ke poli berdasarkan indeks
    public static boolean tambahPasienKePoli(String namaPasien, int umurPasien, 
                                           String keluhanPasien, int indexPoli) {
        // Validasi input
        if (!validasiPasienBaru(namaPasien, umurPasien, keluhanPasien)) {
            return false;
        }
        
        // Cari poli berdasarkan index
        Poli.PoliData poli = getPoli(indexPoli);
        if (poli == null) {
            System.out.println("Index poli tidak valid!");
            return false;
        }
        
        // Buat pasien baru dan tambahkan ke poli
        Pasien.PasienData pasienBaru = Pasien.tambahPasien(namaPasien, umurPasien, keluhanPasien);
        poli.tambahPasien(pasienBaru);
        
        return true;
    }
    
    // Static method untuk reset semua data (untuk testing)
    public static void resetService() {
        daftarPoli.clear();
        isInitialized = false;
        System.out.println("RumahSakitService berhasil direset.");
    }
    
    // Static method untuk mendapatkan jumlah poli
    public static int getJumlahPoli() {
        return daftarPoli.size();
    }
    
    // Static method untuk mendapatkan semua poli
    public static List<Poli.PoliData> getAllPoli() {
        return new ArrayList<>(daftarPoli);
    }
}
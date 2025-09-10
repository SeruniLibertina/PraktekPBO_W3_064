package id.ac.polban.model;

public class Dokter {
    private static String nama;
    private static String spesialis;
    private static int totalDokter = 0; // Static variable untuk menghitung total dokter
    
    // Static method untuk membuat/set dokter
    public static void setDokter(String nama, String spesialis) {
        Dokter.nama = nama;
        Dokter.spesialis = spesialis;
        totalDokter++; // Increment setiap kali ada dokter baru
    }
    
    // Static method untuk mendapatkan total dokter
    public static int getTotalDokter() {
        return totalDokter;
    }
    
    // Static method untuk validasi spesialisasi
    public static boolean isSpesialisasiValid(String spesialisasi) {
        String[] validSpesialisasi = {"Umum", "Gigi", "THT", "Jantung", "Mata"};
        for (String s : validSpesialisasi) {
            if (s.equalsIgnoreCase(spesialisasi)) {
                return true;
            }
        }
        return false;
    }
    
    // Static Getter & Setter
    public static String getNama() { return nama; }
    public static void setNama(String nama) { Dokter.nama = nama; }
    
    public static String getSpesialis() { return spesialis; }
    public static void setSpesialis(String spesialis) { 
        if (isSpesialisasiValid(spesialis)) {
            Dokter.spesialis = spesialis; 
        }
    }
    
    // Static method untuk menampilkan info dokter
    public static void tampilkanInfo() {
        System.out.println("Nama Dokter   : " + nama);
        System.out.println("Spesialisasi  : " + spesialis);
        System.out.println("=============================");
    }
}
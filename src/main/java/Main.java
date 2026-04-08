/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author ADVAN
 */
import akademis.MataKuliah; // Mengimpor class dari package akademis

public class Main {
    public static void main(String[] args) {
        
        // 1. Memanggil dan Instansiasi Mahasiswa
        Mahasiswa mhs = new Mahasiswa("2410010049", "Muuhammad Dava Abdillah Adzikri", 3.85, 4);
        
        // 2. Memanggil dan Instansiasi Mata Kuliah
        MataKuliah mk = new MataKuliah("IF101", "Pemrograman Berorientasi Objek");

        // Menampilkan Data
        System.out.println("=== Data Mahasiswa ===");
        mhs.tampilkanBiodata();
        
        System.out.println("\n=== Data Mata Kuliah ===");
        mk.tampilkanInfoMK();
    }
}

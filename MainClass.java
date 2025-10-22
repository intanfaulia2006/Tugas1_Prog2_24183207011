/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author INTAN
 */
public class MainClass {
    public static void main(String[] args) {
        Mahasiswa mhs1 = new Mahasiswa("Intan Permata", "231001", "Informatika");
        Mahasiswa mhs2 = new Mahasiswa("Dita Lestari", "231002", "Sistem Informasi");

        System.out.println("=== DATA MAHASISWA ===");
        mhs1.tampilkanData();
        mhs2.tampilkanData();
    }
}


/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ResponsiUTS;

/**
 *
 * @author Asus
 */
public class Main {
    public static void main(String[] args) {
        Elektronik garansi = new Elektronik("Kulkas 2 Pintu", 3000000, 2);
        System.out.println("===== OUTPUT DARI KELAS ELEKTRONIK =====");
        garansi.tampilkanInfo();
        
        Makanan kadaluarsa = new Makanan("Sari Roti", 10000, "2025-10-12");
        System.out.println("\n===== OUTPUT DARI KELAS MAKANANAN =====");
        kadaluarsa.tampilkanInfo();
        
        PegawaiTetap tetap = new PegawaiTetap("Ambalan", 8000000, 4000000);
        System.out.println("\n===== OUTPUT DARI KELAS PEGAWAI TETAP =====");
        tetap.tampilkanInfo();
        
        PegawaiKontrak kontrak = new PegawaiKontrak("Alex", 5000000, 24);
        System.out.println("\n===== OUTPUT DARI KELAS PEGAWAI KONTRAK =====");
        kontrak.tampilkanInfo();
    }
}

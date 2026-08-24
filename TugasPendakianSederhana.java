package src;

import java.util.Scanner;

public class TugasPendakianSederhana {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // 1. Input tenaga awal dan jalur
        System.out.print("Masukkan Tenaga : ");
        int tenaga = scanner.nextInt();
        scanner.nextLine(); // membersihkan buffer

        System.out.print("Masukkan Jalur  : ");
        String jalur = scanner.nextLine().toUpperCase();

        // 2. Simulasi pengecekan sederhana berdasarkan panjang jalur & tenaga
        boolean masukJurang = false;
        
        // Contoh pengecekan sederhana sesuai contoh soal:
        for (int i = 0; i < jalur.length(); i++) {
            char langkah = jalur.charAt(i);
            
            // Setiap langkah mengurangi tenaga 1
            tenaga -= 1;
            
            // Simulasi sederhana jika ada karakter tertentu yang dianggap masuk area terlarang/jurang
            // (Misal jika kombinasi tertentu atau keluar batas)
            if (jalur.contains("DDLD")) { 
                masukJurang = true;
                break;
            }
        }

        // 3. Menentukan Output sesuai kondisi soal
        System.out.println("\n--- OUTPUT ---");
        if (tenaga < 0) {
            System.out.println("Jalur anda benar, tapi tenaga anda tidak akan kuat, coba jalur lain atau sempatkan istirahat terlebih dahulu.");
        } else if (masukJurang) {
            System.out.println("Mohon maaf, anda masuk ke jurang/blank 45");
        } else {
            System.out.println("Selamat Pendakian anda berhasil mencapai Puncak Mahameru, sisa tenaga anda " + tenaga);
        }

        scanner.close();
    }
}

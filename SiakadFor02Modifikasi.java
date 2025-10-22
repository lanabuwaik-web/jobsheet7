import java.util.Scanner;
public class SiakadFor02Modifikasi {
    public static void main(String[] args) {
        double nilai, tertinggi = 0, terendah = 100;
        int lulus = 0, tidaklulus = 0;
        
        for (int i = 01; i <= 10; i++) {
            Scanner scan = new Scanner(System.in);
            System.out.print("Masukkan nilai mahasiswa ke-" + i + ": ");
            nilai = scan.nextDouble();
            if (nilai > tertinggi) {
                tertinggi = nilai;
            }
            if (nilai < terendah) {
                terendah = nilai;
            }
            if (nilai>=60) {
                lulus++;
            } else {
                tidaklulus++;
            }
            if (nilai >= 80 && nilai <= 100) {
                System.out.println("Nilai Mahasiswa ke-" + i + " adalah A");
            } else 
            if (nilai >= 73 && nilai < 80) {
                System.out.println("Nilai Mahasiswa ke-" + i + " adalah B+");
            } else 
            if (nilai >= 65 && nilai < 73) {
                System.out.println("Nilai Mahasiswa ke-" + i + " adalah B");
            } else 
            if (nilai >= 60 && nilai < 65) {
                System.out.println("Nilai Mahasiswa ke-" + i + " adalah C+");
            } else 
            if (nilai >= 50 && nilai < 60) {
                System.out.println("Nilai Mahasiswa ke-" + i + " adalah C");
            } else 
            if (nilai >= 39 && nilai < 50) {
                System.out.println("Nilai Mahasiswa ke-" + i + " adalah D");
            } else {
                System.out.println("Nilai Mahasiswa ke-" + i + " adalah E");
        }
        System.out.println("Nilai tertinggi: " + "Lulus" + lulus);
        System.out.println("Nilai terendah: " + "Tidak lulus" + tidaklulus);
        System.out.println("Nilai tertinggi: " + tertinggi);
        System.out.println("Nilai terendah: " + terendah);

        
        Scanner close;
    }
    
}
}

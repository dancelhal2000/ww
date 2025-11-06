import java.util.Scanner;

public class ArrayRataNilai16 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double totalLulus = 0;
        double totalTdkLulus = 0;
        double rata2Lulus;
        double rata2TdkLulus = 0; 

        int jumlahLulus = 0;
        int jumlahTdkLulus = 0; 

        System.out.print("Masukkan jumlah mahasiswa: "); 
        int k = sc.nextInt();
        int[] nilaiMhs = new int[k];

        for (int i = 0; i < nilaiMhs.length; i++) {
            System.out.print("Masukkan nilai mahasiswa ke-" + (i + 1) + ": ");
            nilaiMhs[i] = sc.nextInt();
        }

        for (int i = 0; i < nilaiMhs.length; i++) {
            if (nilaiMhs[i] > 70) { 
                totalLulus += nilaiMhs[i];
                jumlahLulus++;
            } else { 
                totalTdkLulus += nilaiMhs[i];
                jumlahTdkLulus++;
            }
        }

        if (jumlahLulus > 0) {
            rata2Lulus = totalLulus / jumlahLulus;
            System.out.println("Rata-rata nilai mahasiswa yang lulus = " + rata2Lulus);
        } else {
            System.out.println("Tidak ada mahasiswa yang lulus.");
        }

        if (jumlahTdkLulus > 0) {
            rata2TdkLulus = totalTdkLulus / jumlahTdkLulus;
            System.out.println("Rata-rata nilai mahasiswa yang tidak lulus = " + rata2TdkLulus);
        } else {
            System.out.println("Tidak ada mahasiswa yang tidak lulus.");
        }
        System.out.println("Jumlah mahasiswa yang tidak lulus (<= 70) = " + jumlahTdkLulus);

        double totalKeseluruhan = totalLulus + totalTdkLulus;
        double rata2Keseluruhan = totalKeseluruhan / nilaiMhs.length;
        System.out.println("Rata-rata nilai keseluruhan = " + rata2Keseluruhan);
    }
}
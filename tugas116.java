import java.util.Scanner;

public class tugas116 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Masukkan jumlah mahasiswa: ");
        int n = sc.nextInt();
        int[] nilaiMahasiswa = new int[n];
        double totalNilai = 0;
        double rataRata;

        for (int i = 0; i < n; i++) {
            System.out.print("Masukkan nilai mahasiswa ke-" + (i + 1) + ": ");
            nilaiMahasiswa[i] = sc.nextInt();
            totalNilai += nilaiMahasiswa[i];
        }
        rataRata = totalNilai / n;
        System.out.println("Rata-rata nilai mahasiswa: " + rataRata);

        int max = nilaiMahasiswa[0];
        int min = nilaiMahasiswa[0];

        for (int i = 0; i < n; i++) {
            if (nilaiMahasiswa[i] > max) {
                max = nilaiMahasiswa[i];
            }
        }
        System.out.println("Nilai tertinggi: " + max);

        for (int i = 0; i < n; i++) {
            if (nilaiMahasiswa[i] < min) {
                min = nilaiMahasiswa[i];
            }
        }
        System.out.println("Nilai terendah: " + min);

        for (int i = 0; i < n; i++) {
            System.out.println("Mahasiswa ke-" + (i + 1) + " memiliki nilai: " + nilaiMahasiswa[i]);
        }
    }
}

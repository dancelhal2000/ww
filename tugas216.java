import java.util.Scanner;

public class tugas216 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Masukkan jumlah pesanan: ");
        int n = sc.nextInt();
        sc.nextLine();
        String[] namaPesan = new String[n];
        int[] hargaPesan = new int[n];
        double totalHarga = 0;
        double rataRataHarga;

        for (int i = 0; i < n; i++) {
            System.out.print("Masukkan nama pesanan ke-" + (i + 1) + ": ");
            namaPesan[i] = sc.nextLine();
        }

        for (int i = 0; i < n; i++) {
            System.out.print("Masukkan harga ke-" + (i + 1) + ": ");
            hargaPesan[i] = sc.nextInt();
            totalHarga += hargaPesan[i];
    }
        for (int i = 0; i < n; i++) {
            System.out.println("Pesanan ke-" + (i + 1) + " yaitu " + namaPesan[i] + " dengan harga: " + hargaPesan[i]);
        }
        rataRataHarga = totalHarga / n;
        System.out.println("total harga pesanan: " + totalHarga);
        System.out.println("Rata-rata harga pesanan: " + rataRataHarga);
    }
}

import java.util.Scanner;

public class SearchNilai16 {
    public static void main(String[] args) {
        int [] arrNilai = {80, 85, 78, 96, 90, 82, 86};
        Scanner sc = new Scanner(System.in);
        System.out.print("Masukkan nilai yang ingin dicari: ");
        int key = sc.nextInt();
        int hasil = -1;

        for (int i = 0; i < arrNilai.length; i++) {
            if (arrNilai[i] == key) {
                hasil = i;
            break;
        }
    }
        
        if (hasil == -1) {
            System.out.println();
            System.out.println("nilai " + key + " tidak ketemu");
            System.out.println();
        } else {
        System.out.println();
        System.out.println("nilai " + key + " ketemu, merupakan nilai ke-" + (hasil+1));
        System.out.println();
        }
        }
    }
    


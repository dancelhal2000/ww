import java.util.Scanner;

public class tugas316 {
    public static void main(String[] args) {
        String [] menu = {"nasi goreng", "mie goreng", "sate ayam", "sate kambing", "soto ayam", "bakso", "gado-gado"};
        Scanner sc = new Scanner(System.in);
        System.out.print("Masukkan makanan yang ingin dicari: ");
        String key = sc.nextLine();
        int j = -1;

        for (int i = 0; i < menu.length; i++) {
            if (menu[i].equalsIgnoreCase(key)) {
                j = 10;
            break;
        }
    }
        
        if (j == -1) {
            System.out.println();
            System.out.println("nilai " + key + " tidak ada di menu");
            System.out.println();
        } else {
        System.out.println();
        System.out.println("nilai " + key + " ada di menu");
        System.out.println();
        }
        }
    }
    


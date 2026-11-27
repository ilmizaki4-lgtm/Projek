package P13;
import java.util.Scanner;
public class BioskopWithScanner20 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int baris,kolom,menu;
        String nama;
        String[][] penonton=new String[4][2];
        while (true) { 
            System.out.println("MENU BIOSKOP");
            System.out.println("1.Input Data penonton");
            System.out.println("2.Tampilkan Daftar Penonton");
            System.out.println("3.Exit");
            System.out.println("Pilih Menu: ");

            menu=Integer.parseInt(sc.nextLine());
            switch (menu) {
                case 1:
                    System.out.print("Masukkan Nama: ");
                    nama = sc.nextLine();
                    while (true) {
                        System.out.print("Masukkan Baris (1-4): ");
                        baris = Integer.parseInt(sc.nextLine());
                        System.out.print("Masukkan Kolom (1-2): ");
                        kolom = Integer.parseInt(sc.nextLine());
                        if (baris < 1 || baris > 4 ||
                            kolom < 1 || kolom > 2) {
                            System.out.println("Nomor baris atau kolom tidak tersedia!");
                            System.out.println("Silakan masukkan kembali.");
                        } else if (penonton[baris-1][kolom-1] != null) {
                            System.out.println("Kursi sudah terisi penonton lain!");
                            System.out.println("Silakan pilih kursi lain.");
                        } else {
                            penonton[baris-1][kolom-1] = nama;
                            System.out.println("Data penonton berhasil ditambahkan!");
                            break;
                        }
                    }
                    break;
                case 2:
                    System.out.println("\n=== DAFTAR PENONTON ===");
                    for (int i = 0; i < penonton.length; i++) {
                        for (int j = 0; j < penonton[i].length; j++) {
                            System.out.print("Baris " + (i+1) +
                                ", Kolom " + (j+1) + ": ");
                            if (penonton[i][j] == null) {
                                System.out.println("***");
                            } else {
                                System.out.println(penonton[i][j]);
                            }
                        }
                    }
                    break;
                case 3:
                    System.out.println("Terima kasih!");
                    sc.close();
                    return;
                default:
                    System.out.println("Pilihan menu tidak tersedia!");
            }
        }
    }
}

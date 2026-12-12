package  P15;
import java.util.Scanner;
public class Pegawai20 {

    public static int cariJamTerbanyak(int[] jamPegawai) {
        int maks = jamPegawai[0];
        for (int i = 1; i < jamPegawai.length; i++) {
            if (jamPegawai[i] > maks) {
                maks = jamPegawai[i];
            }
        }
        return maks;
    }

    public static String tentukanStatusLembur(int totalJam) {
        if (totalJam > 40) {
            return "LEMBUR";
        } else {
            return "TIDAK LEMBUR";
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Jumlah pegawai: ");
        int jumlahPegawai = Integer.parseInt(sc.nextLine());

        String[] nama = new String[jumlahPegawai];
        int[][] jam = new int[jumlahPegawai][5];
        int[] totalHari = new int[5];

        for (int i = 0; i < jumlahPegawai; i++) {
            System.out.print("\nNama pegawai ke-" + (i + 1) + ": ");
            nama[i] = sc.nextLine();

            int totalJam = 0;
            for (int j = 0; j < 5; j++) {
                System.out.print("Jam kerja hari ke-" + (j + 1) + " (0-12): ");
                jam[i][j] = Integer.parseInt(sc.nextLine());

                while (jam[i][j] < 0 || jam[i][j] > 12) {
                    System.out.println("Jam tidak valid, ulangi!");
                    System.out.print("Jam kerja hari ke-" + (j + 1) + " (0-12): ");
                    jam[i][j] = Integer.parseInt(sc.nextLine());
                }

                totalJam += jam[i][j];
                totalHari[j] += jam[i][j];
            }

            int jamTerbanyak = cariJamTerbanyak(jam[i]);
            String statusLembur = tentukanStatusLembur(totalJam);

            System.out.println(nama[i] + " | total: " + totalJam
                    + " | terbanyak: " + jamTerbanyak
                    + " | " + statusLembur);
        }

        System.out.println("\nTotal jam kerja seluruh pegawai per hari:");
        int hariTertinggi = 0;
        for (int j = 0; j < 5; j++) {
            System.out.println("Hari ke-" + (j + 1) + ": " + totalHari[j]);
            if (totalHari[j] > totalHari[hariTertinggi]) {
                hariTertinggi = j;
            }
        }
        System.out.println("Hari tertinggi: hari ke-" + (hariTertinggi + 1));

        sc.close();
    }
}
package P13;

import java.util.Scanner;
public class Survei20 {
      public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[][] jawaban = new int[10][6];
        System.out.println("==================================");
        System.out.println("       PROGRAM SURVEI");
        System.out.println("==================================");
        for (int i = 0; i < jawaban.length; i++) {
            System.out.println("\nResponden ke-" + (i + 1));
            for (int j = 0; j < jawaban[i].length; j++) {
                System.out.print("Jawaban pertanyaan " +
                        (j + 1) + " (1-5): ");
                int input = sc.nextInt();
                while (input < 1 || input > 5) {
                    System.out.println("Jawaban harus 1 sampai 5!");
                    System.out.print("Masukkan kembali: ");
                    input = sc.nextInt();
                }
                jawaban[i][j] = input;
            }
        }
        System.out.println("\n==================================");
        System.out.println("RATA-RATA SETIAP RESPONDEN");
        System.out.println("==================================");
        double totalKeseluruhan = 0;
        for (int i = 0; i < jawaban.length; i++) {
            double totalResponden = 0;
            for (int j = 0; j < jawaban[i].length; j++) {
                totalResponden += jawaban[i][j];
            }
            double rataResponden =
                    totalResponden / jawaban[i].length;
            totalKeseluruhan += totalResponden;
           System.out.println("Responden ke-" + (i + 1) +
                    ": " + rataResponden);
        }
        System.out.println("\n==================================");
        System.out.println("RATA-RATA SETIAP PERTANYAAN");
        System.out.println("==================================");
        for (int j = 0; j < jawaban[0].length; j++) {
            double totalPertanyaan = 0;
            for (int i = 0; i < jawaban.length; i++) {
                totalPertanyaan += jawaban[i][j];
            }
            double rataPertanyaan =
                    totalPertanyaan / jawaban.length;

            System.out.println("Pertanyaan ke-" + (j + 1) +
                    ": " + rataPertanyaan);
        }
        double rataKeseluruhan =
                totalKeseluruhan /
                (jawaban.length * jawaban[0].length);
        System.out.println("\n==================================");
        System.out.println("RATA-RATA KESELURUHAN");
        System.out.println("==================================");
        System.out.println("Rata-rata seluruh jawaban: " +
                rataKeseluruhan);
        sc.close();
    }
}

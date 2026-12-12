package P15;
import java.util.Scanner;
public class NilaiMhs20 {

    public static double hitungNilaiAkhir(double kuis, double uts, double uas, double rataTugas) {
        return 0.35 * kuis + 0.15 * uts + 0.30 * uas + 0.20 * rataTugas;
    }

    public static String tentukanStatus(double na) {
        if (na > 50) {
            return "LULUS";
        } else {
            return "TIDAK LULUS";
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double[] tugas = new double[5];
        int jumlahMhs = 0, jumlahLulus = 0, jumlahTidakLulus = 0;
        char lagi;

        do {
            System.out.print("\nNama mahasiswa: ");
            String nama = sc.nextLine();

            System.out.print("Nilai Kuis (0-100): ");
            double kuis = Double.parseDouble(sc.nextLine());
            while (kuis < 0 || kuis > 100) {
                System.out.println("Nilai tidak valid, ulangi!");
                System.out.print("Nilai Kuis (0-100): ");
                kuis = Double.parseDouble(sc.nextLine());
            }

            System.out.print("Nilai UTS (0-100): ");
            double uts = Double.parseDouble(sc.nextLine());
            while (uts < 0 || uts > 100) {
                System.out.println("Nilai tidak valid, ulangi!");
                System.out.print("Nilai UTS (0-100): ");
                uts = Double.parseDouble(sc.nextLine());
            }

            System.out.print("Nilai UAS (0-100): ");
            double uas = Double.parseDouble(sc.nextLine());
            while (uas < 0 || uas > 100) {
                System.out.println("Nilai tidak valid, ulangi!");
                System.out.print("Nilai UAS (0-100): ");
                uas = Double.parseDouble(sc.nextLine());
            }

            double totalTugas = 0;
            for (int i = 0; i < 5; i++) {
                System.out.print("Nilai Tugas ke-" + (i + 1) + " (0-100): ");
                tugas[i] = Double.parseDouble(sc.nextLine());
                while (tugas[i] < 0 || tugas[i] > 100) {
                    System.out.println("Nilai tidak valid, ulangi!");
                    System.out.print("Nilai Tugas ke-" + (i + 1) + " (0-100): ");
                    tugas[i] = Double.parseDouble(sc.nextLine());
                }
                totalTugas += tugas[i];
            }
            double rataTugas = totalTugas / 5;

            double na = hitungNilaiAkhir(kuis, uts, uas, rataTugas);
            String status = tentukanStatus(na);

            System.out.println(nama + " | NA: " + na + " | " + status);

            jumlahMhs++;
            if (status.equals("LULUS")) {
                jumlahLulus++;
            } else {
                jumlahTidakLulus++;
            }

            System.out.print("Tambah mahasiswa? (y/t): ");
            lagi = sc.nextLine().charAt(0);
        } while (lagi == 'y' || lagi == 'Y');

        System.out.println("\nJumlah mahasiswa  : " + jumlahMhs);
        System.out.println("Jumlah lulus      : " + jumlahLulus);
        System.out.println("Jumlah tidak lulus: " + jumlahTidakLulus);

        sc.close();
    }
}

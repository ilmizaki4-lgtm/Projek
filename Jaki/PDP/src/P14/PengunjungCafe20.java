package P14;

public class PengunjungCafe20 {
    static void daftarPengunjung(String... namaPengunjung) {
        System.out.println("Daftar Nama Pengunjung:");
        for (int i = 0; i < namaPengunjung.length; i++) {
            System.out.println("- " + namaPengunjung[i]);
        }
    }
    static void daftarPengunjung(int nomorMeja, String... namaPengunjung) {
        System.out.println("\nNomor Meja: " + nomorMeja);
        System.out.println("Daftar Nama Pengunjung:");

        for (String nama : namaPengunjung) {
            System.out.println("- " + nama);
        }
    }
    static int hitungTotalBelanja(int... harga) {
        int total = 0;

        for (int i = 0; i < harga.length; i++) {
            total += harga[i];
        }

        return total;
    }
    public static void main(String[] args) {
        System.out.println("=== PERCOBAAN AWAL ===");
        daftarPengunjung("Ali", "Budi", "Citra");
        daftarPengunjung("Andi");
        daftarPengunjung("Doni", "Eti", "Fahmi", "Galih");
        System.out.println("\n=== PERTANYAAN 3 ===");
        daftarPengunjung(5, "Ali", "Budi", "Citra");
        System.out.println("\n=== PERTANYAAN 4 ===");
        System.out.println("Total 1 harga: Rp "
                + hitungTotalBelanja(15000));
        System.out.println("Total 3 harga: Rp "
                + hitungTotalBelanja(15000, 20000, 10000));
        System.out.println("Total 5 harga: Rp "
                + hitungTotalBelanja(15000, 20000, 10000, 12000, 18000));
    }
} 


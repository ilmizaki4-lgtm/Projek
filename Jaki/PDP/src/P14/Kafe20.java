package P14;

import java.util.Scanner;

public class Kafe20 {

    // Fungsi untuk menampilkan menu kafe
    public static void Menu(String namaPelanggan, boolean isMember) {
        System.out.println("Selamat datang, " + namaPelanggan + "!");

        if (isMember) {
            System.out.println("Anda adalah member.");
        }

        System.out.println("===== MENU RESTO KAFE =====");
        System.out.println("1. Kopi Hitam - Rp 15.000");
        System.out.println("2. Cappuccino - Rp 20.000");
        System.out.println("3. Latte - Rp 22.000");
        System.out.println("4. Teh Tarik - Rp 12.000");
        System.out.println("5. Roti Bakar - Rp 10.000");
        System.out.println("6. Mie Goreng - Rp 18.000");
    }
    public static int hitungTotalHargaNoAbsen(int pilihanMenu, int banyakItem) {
        int[] hargaItems = {
            15000, 20000, 22000, 12000, 10000, 18000
        };

        int hargaTotal = hargaItems[pilihanMenu - 1] * banyakItem;

        return hargaTotal;
    }
    public static int hitungDiskon(int total, String kodePromo, boolean isMember) {
        int diskonPromo = 0;
        int diskonMember = 0;
        if (kodePromo.equalsIgnoreCase("DISKON50")) {
            diskonPromo = total * 50 / 100;
        } else if (kodePromo.equalsIgnoreCase("DISKON30")) {
            diskonPromo = total * 30 / 100;
        } else {
            System.out.println("Kode promo invalid");
        }
        if (isMember) {
            diskonMember = total * 10 / 100;
        }
        return diskonPromo + diskonMember;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Masukkan nama pelanggan: ");
        String nama = sc.nextLine();

        System.out.print("Apakah pelanggan member? (y/n): ");
        String status = sc.nextLine();

        boolean isMember = status.equalsIgnoreCase("y");

        Menu(nama, isMember);

        System.out.print("Masukkan nomor menu: ");
        int pilihanMenu = sc.nextInt();

        System.out.print("Masukkan jumlah item: ");
        int banyakItem = sc.nextInt();
        sc.nextLine();

        System.out.print("Masukkan kode promo: ");
        String kodePromo = sc.nextLine();

        int totalHarga = hitungTotalHargaNoAbsen(pilihanMenu, banyakItem);

        int diskon = hitungDiskon(totalHarga, kodePromo, isMember);

        int totalBayar = totalHarga - diskon;

        System.out.println("\n===== RINCIAN PEMBAYARAN =====");
        System.out.println("Total harga : Rp " + totalHarga);
        System.out.println("Besar diskon: Rp " + diskon);
        System.out.println("Total bayar : Rp " + totalBayar);

        sc.close();
    }
}

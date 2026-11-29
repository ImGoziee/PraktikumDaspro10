import java.util.Scanner;

public class Kafe10 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Input nama pelanggan: ");
        String nama = sc.nextLine();

        System.out.print("Member? (y/n): ");
        String member = sc.nextLine();
        boolean isMember = member.equalsIgnoreCase("y");

        Menu(nama, isMember);

        int subTotal = 0;
        String pesanLagi;
        while (true) {
            System.out.print("\nMasukkan nomor menu yang ingin Anda pesan: ");
            int pilihanMenu = sc.nextInt();

            if (pilihanMenu < 1 || pilihanMenu > 6) {
                System.out.println("\nMenu tidak tersedia");
                continue;
            }

            System.out.print("Masukkan jumlah item yang ingin dipesan: ");
            int banyakItem = sc.nextInt();
            sc.nextLine();

            subTotal += hitungTotalHarga10(pilihanMenu, banyakItem);

            System.out.print("Pesan menu lainnya? (y/n): ");
            pesanLagi = sc.nextLine();

            if (!pesanLagi.equalsIgnoreCase("y"))
                break;
        }
        System.out.print("\nMasukkan kode promo: ");
        String kodePromo = sc.nextLine();

        int getPotongan = hitungDiskon(subTotal, kodePromo, isMember);
        int hargaBayar = subTotal - getPotongan;

        System.out.println("Total harga untuk pesanan Anda: Rp" + subTotal);
        System.out.println("Besar diskon: Rp" + getPotongan);
        System.out.println("Total yang harus dibayar: " + hargaBayar);
    }

    public static void Menu(String namaPelanggan, boolean isMember) {
        System.out.println("\nSelamat datang, " + namaPelanggan + "!");

        if (isMember) {
            System.out.println("Anda adalah member, dapatkan diskon 10% untuk setiap pembelian!");
        }

        System.out.println("===== MENU RESTO KAFE =====");
        System.out.println("1. Kopi Hitam - Rp 15,000");
        System.out.println("2. Cappuccino - Rp 20,000");
        System.out.println("3. Latte - Rp 22,000");
        System.out.println("4. Teh Tarik - Rp 12,000");
        System.out.println("5. Roti Bakar - Rp 10,000");
        System.out.println("6. Mie Goreng - Rp 18,000");
        System.out.println("=======================");
        System.out.println("Silakan pilih menu yang Anda inginkan.");
    }

    public static int hitungTotalHarga10(int pilihanMenu, int banyakItem) {
        int[] hargaItems = { 15000, 20000, 22000, 12000, 10000, 18000 };

        int hargaTotal = hargaItems[pilihanMenu - 1] * banyakItem;
        return hargaTotal;
    }

    public static int hitungDiskon(int total, String kodePromo, boolean isMember) {
        double persentaseDiskon;
        if (kodePromo.equals("DISKON50")) {
            persentaseDiskon = 0.5;
        } else if (kodePromo.equals("DISKON30")) {
            persentaseDiskon = 0.3;
        } else {
            persentaseDiskon = 0;
            System.out.println("Kode promo invalid");
        }

        int potonganHarga = (int) (total * persentaseDiskon);

        if (isMember) {
            potonganHarga += (int) ((total - potonganHarga) * 0.1);
        }

        return potonganHarga;
    }
}
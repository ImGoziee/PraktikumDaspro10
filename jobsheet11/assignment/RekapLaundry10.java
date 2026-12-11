
import java.util.Scanner;

public class RekapLaundry10 {

    static Scanner sc = new Scanner(System.in);

    static void inputData(int[][] data, String[] layanan, int[] harga) {

        for (int i = 0; i < layanan.length; i++) {
            System.out.print("Masukkan nama layanan ke-" + (i + 1) + ": ");
            layanan[i] = sc.nextLine();

            System.out.print("Masukkan harga per kg: ");
            harga[i] = sc.nextInt();
            sc.nextLine();
        }

        for (int i = 0; i < layanan.length; i++) {
            System.out.println("\nInput berat cucian " + layanan[i]);

            for (int j = 0; j < data[i].length; j++) {
                System.out.print("Hari ke-" + (j + 1) + ": ");
                data[i][j] = sc.nextInt();
            }
        }
    }

    static void tampilData(int[][] data, String[] layanan, int[] harga) {

        System.out.println("\n=== REKAP BERAT CUCIAN ===");

        System.out.printf("%-18s %-12s", "Layanan", "Harga/kg");

        for (int j = 0; j < data[0].length; j++) {
            System.out.printf("%-12s", "Hari ke-" + (j + 1));
        }

        System.out.println();

        for (int i = 0; i < layanan.length; i++) {
            System.out.printf("%-18s Rp%-10d", layanan[i], harga[i]);

            for (int j = 0; j < data[i].length; j++) {
                System.out.printf("%-12d", data[i][j]);
            }

            System.out.println();
        }
    }

    static int totalPerLayanan(int[][] data, int idxLayanan) {
        int total = 0;

        for (int j = 0; j < data[idxLayanan].length; j++) {
            total += data[idxLayanan][j];
        }

        return total;
    }

    static void layananTerbanyak(int[][] data, String[] layanan) {
        int terbesar = 0;
        int idx = 0;

        for (int i = 0; i < data.length; i++) {
            int total = totalPerLayanan(data, i);

            if (total > terbesar) {
                terbesar = total;
                idx = i;
            }
        }

        System.out.println("\nLayanan dengan total cucian tertinggi: " + layanan[idx]);
        System.out.println("Total berat cucian: " + terbesar + " kg");
    }

    static int hariTersibuk(int[][] data) {
        int terbesar = 0;
        int idx = 0;

        for (int j = 0; j < data[0].length; j++) {
            int total = 0;

            for (int i = 0; i < data.length; i++) {
                total += data[i][j];
            }

            if (total > terbesar) {
                terbesar = total;
                idx = j;
            }
        }

        return idx;
    }

    static void hitungPendapatan(int[][] data, String[] layanan, int[] harga) {
        int totalPendapatan = 0;

        System.out.println("\n=== PENDAPATAN LAUNDRY ===");

        for (int i = 0; i < layanan.length; i++) {
            int total = totalPerLayanan(data, i);
            int pendapatan = total * harga[i];

            totalPendapatan += pendapatan;

            System.out.println("Pendapatan " + layanan[i] + ": Rp" + pendapatan);
        }

        System.out.println("Total pendapatan selama " + data[0].length
                + " hari: Rp" + totalPendapatan);
    }

    public static void main(String[] args) {

        System.out.print("Masukkan jumlah layanan: ");
        int jmlLayanan = sc.nextInt();
        sc.nextLine();

        System.out.print("Masukkan jumlah hari: ");
        int jmlHari = sc.nextInt();
        sc.nextLine();

        int[][] data = new int[jmlLayanan][jmlHari];
        String[] layanan = new String[jmlLayanan];
        int[] harga = new int[jmlLayanan];

        inputData(data, layanan, harga);

        tampilData(data, layanan, harga);

        System.out.println("\n=== TOTAL BERAT PER LAYANAN ===");

        for (int i = 0; i < jmlLayanan; i++) {
            System.out.println(layanan[i] + ": "
                    + totalPerLayanan(data, i) + " kg");
        }

        layananTerbanyak(data, layanan);

        int hari = hariTersibuk(data);

        System.out.println("\nHari tersibuk: Hari ke-" + (hari + 1));

        hitungPendapatan(data, layanan, harga);

        sc.close();
    }
}

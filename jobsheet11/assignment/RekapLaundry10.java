import java.util.Scanner;

public class RekapLaundry10 {

    static Scanner sc = new Scanner(System.in);

    static int[][] inputBerat(int jmlLayanan, int jmlHari, String[] layanan) {
        int[][] data = new int[jmlLayanan][jmlHari];
        for (int i = 0; i < data.length; i++) {
            System.out.println("Input berat harian layanan " + layanan[i]);
            for (int j = 0; j < data[i].length; j++) {
                System.out.print("Berat hari ke-" + (j + 1) + ": ");
                data[i][j] = sc.nextInt();
            }
        }
        return data;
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
        for (int i = 0; i < data[idxLayanan].length; i++) {
            total += data[idxLayanan][i];
        }
        return total;
    }

    static void tampilLayananTerberat(int[][] data, String[] layanan) {
        int layananMax = 0, idxLayanan = 0;
        for (int i = 0; i < data.length; i++) {
            int temp = totalPerLayanan(data, i);
            if (temp > layananMax) {
                layananMax = temp;
                idxLayanan = i;
            }
        }
        System.out.println("Layanan paling berat: " + layanan[idxLayanan] + ", dengan berat: " + layananMax + " Kg");
    }

    static int hariTersibuk(int[][] data) {
        int max = -1, idxHari = 0;

        for (int j = 0; j < data[0].length; j++) {
            int totalHarian = 0;
            for (int i = 0; i < data.length; i++) {
                totalHarian += data[i][j];
            }
            if (totalHarian > max) {
                max = totalHarian;
                idxHari = j;
            }
        }
        return idxHari;
    }

    static void tampilRekap(int[][] data, String[] layanan, int[] harga) {
        int total = 0;
        for (int i = 0; i < data.length; i++) {
            int getHarga = totalPerLayanan(data, i) * harga[i];
            total += getHarga;
            System.out.println("Pendapatan dari layanan " + layanan[i] + ": " + getHarga);
        }
        System.out.println("Total pendapatan selama " + data[0].length + " hari: " + total);
    }

    public static void main(String[] args) {
        System.out.print("Input jumlah layanan: ");
        int jmlLayanan = sc.nextInt();
        System.out.print("Input jumlah hari: ");
        int jmlHari = sc.nextInt();
        sc.nextLine();

        String[] layanan = new String[jmlLayanan];
        int[] harga = new int[jmlLayanan];

        for (int i = 0; i < layanan.length; i++) {
            System.out.print("Input nama layanan ke-" + (i + 1) + ": ");
            layanan[i] = sc.nextLine();
            System.out.print("Input harganya: ");
            harga[i] = sc.nextInt();
            sc.nextLine();
        }

        int[][] data = inputBerat(jmlLayanan, jmlHari, layanan);

        tampilData(data, layanan, harga);

        System.out.println();
        for (int i = 0; i < layanan.length; i++) {
            System.out.println("Berat total " + layanan[i] + ": " + totalPerLayanan(data, i));
        }

        System.out.println();
        tampilLayananTerberat(data, layanan);

        int hariTersibuk = hariTersibuk(data);
        System.out.println("\nHari tersibuk adalah hari ke-" + (hariTersibuk + 1));

        System.out.println();
        tampilRekap(data, layanan, harga);
    }
}
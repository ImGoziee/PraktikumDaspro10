import java.util.Scanner;

public class Pegawai10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Input jumlah pegawai: ");
        int jmlPegawai = sc.nextInt();
        sc.nextLine();
        int[][] jamKerja = new int[jmlPegawai][5];
        String[] nama = new String[jmlPegawai];
        for (int i = 0; i < jamKerja.length; i++) {
            System.out.println("Input data pegawai ke-" + (i + 1) + ": ");
            System.out.print("Input nama pegawai: ");
            nama[i] = sc.nextLine();
            for (int j = 0; j < jamKerja[i].length; j++) {
                while (true) {
                    System.out.print("Input jam kerja hari ke-" + (j + 1) + ": ");
                    jamKerja[i][j] = sc.nextInt();
                    if (jamKerja[i][j] >= 0 && jamKerja[i][j] <= 12) {
                        break;
                    }
                    System.out.println("Jam tidak valid, ulangi!");
                }
            }
            sc.nextLine();
        }
        for (int i = 0; i < jmlPegawai; i++) {
            System.out.println(
                    "Jam kerja terbanyak pegawai " + nama[i] + ": " + cariJamTerbanyak(jamKerja, i) + ", Status: "
                            + tentukanStatusLembur(jamKerja, i));
        }
        int[] totalPerHari = new int[5];
        for (int j = 0; j < jamKerja[0].length; j++) {
            for (int i = 0; i < jamKerja.length; i++) {
                totalPerHari[j] += jamKerja[i][j];
            }
            System.out.println("Total hari ke-" + (j + 1) + ": " + totalPerHari[j]);
        }
        int hariTertinggi = -1;
        int idxHariTertinggi = 0;
        for (int i = 0; i < totalPerHari.length; i++) {
            if (totalPerHari[i] > hariTertinggi) {
                hariTertinggi = totalPerHari[i];
                idxHariTertinggi = i;
            }
        }
        System.out.println("Hari dengan total jam kerja tertinggi: " + (idxHariTertinggi + 1) + ": "
                + hariTertinggi + " jam");
    }

    static int cariJamTerbanyak(int[][] jamKerja, int idx) {
        int jamTerbanyak = -1;
        for (int i = 0; i < jamKerja[idx].length; i++) {
            if (jamKerja[idx][i] > jamTerbanyak) {
                jamTerbanyak = jamKerja[idx][i];
            }
        }
        return jamTerbanyak;
    }

    static String tentukanStatusLembur(int[][] jamKerja, int idx) {
        int total = 0;
        for (int i = 0; i < jamKerja[idx].length; i++) {
            total += jamKerja[idx][i];
        }
        if (total > 40) {
            return "LEMBUR";
        } else {
            return "TIDAK LEMBUR";
        }
    }
}
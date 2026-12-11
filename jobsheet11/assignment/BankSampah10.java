import java.util.Scanner;

public class BankSampah10 {

    static Scanner sc = new Scanner(System.in);

    static double[] inputSetoran(int n) {
        double[] dataSetoran = new double[n];
        for (int i = 0; i < n; i++) {
            System.out.print("Input berat dari nasabah ke-" + (i + 1) + ": ");
            dataSetoran[i] = sc.nextDouble();
        }
        return dataSetoran;
    }

    static void tampilSetoran(double[] setoran) {
        System.out.println();
        for (int i = 0; i < setoran.length; i++) {
            System.out.println("Berat setoran nasabah ke-" + (i + 1) + ": " + setoran[i]);
        }
        System.out.println();
    }

    static double totalSetoran(double[] setoran) {
        double total = 0;
        for (int i = 0; i < setoran.length; i++) {
            total += setoran[i];
        }
        return total;
    }

    static double hitungSaldo(double berat, double harga) {
        return berat * harga;
    }

    static int nasabahTerbanyak(double[] setoran) {
        double beratMax = -1;
        int index = 0;
        for (int i = 0; i < setoran.length; i++) {
            if (setoran[i] > beratMax) {
                beratMax = setoran[i];
                index = i;
            }
        }
        return index;
    }

    public static void main(String[] args) {

        System.out.print("Masukkan jumlah nasabah: ");
        int jmlNasabah = sc.nextInt();

        double[] setoran = inputSetoran(jmlNasabah);

        tampilSetoran(setoran);

        double totalSetoran = totalSetoran(setoran);
        int nasabahTerbanyak = nasabahTerbanyak(setoran);

        for (int i = 0; i < setoran.length; i++) {
            double saldo = hitungSaldo(setoran[i], 3000);
            System.out.println("Saldo nasabah ke-" + (i + 1) + ": " + saldo);
        }

        System.out.println("\nTotal berat seluruh nasabah: " + totalSetoran);
        System.out.println(
                "Nasabah dengan setoran terbesar adalah nasabah ke-" + (nasabahTerbanyak + 1) + ", dengan jumlah: "
                        + setoran[nasabahTerbanyak]);
    }
}
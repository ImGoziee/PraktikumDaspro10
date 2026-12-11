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
    }

    static double totalSetoran(double[] setoran) {
        double total = 0;
        for (int i = 0; i < setoran.length; i++) {
            total += setoran[i];
        }
        return total;
    }

    static double hitungSaldo(double beratSetoran, double harga) {
        return beratSetoran * harga;
    }

    static int nasabahTerbanyak(double[] setoran) {
        double nasabahTerbanyak = -1;
        int index = 0;
        for (int i = 0; i < setoran.length; i++) {
            if (setoran[i] > nasabahTerbanyak) {
                nasabahTerbanyak = setoran[i];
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
        double saldo = hitungSaldo(totalSetoran, 3000);
        int nasabahTerbanyak = nasabahTerbanyak(setoran);

        System.out.println("\nTotal berat seluruh nasabah: " + totalSetoran);
        System.out.println("Totak saldo: Rp. " + saldo);
        System.out.println(
                "Nasabah dengan setoran terbesar adalah nasabah ke-" + (nasabahTerbanyak + 1) + ", dengan jumlah: "
                        + setoran[nasabahTerbanyak]);
    }
}
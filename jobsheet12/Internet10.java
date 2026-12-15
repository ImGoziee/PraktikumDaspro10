import java.util.Scanner;

public class Internet10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] hasilUji = new int[5];
        int gagal = 0;
        double rataRata;
        for (int i = 0; i < 5; i++) {
            System.out.print("Uji ke-" + (i + 1) + " (Mbps): ");
            hasilUji[i] = sc.nextInt();
            if (hasilUji[i] == 0) {
                gagal++;
            }
        }
        rataRata = hitungRataRata(hasilUji, gagal);
        System.out.println("Rata-rata kecepatan:" + rataRata);
        System.out.println("Status: " + status(rataRata));
    }

    static double hitungRataRata(int[] hasilUji, int gagal) {
        double total = 0;
        int success = hasilUji.length - gagal;
        for (int i = 0; i < hasilUji.length; i++) {
            if(hasilUji[i] == 0){
                continue;
            }
            total += hasilUji[i];
        }
        if (success == 0) {
            return 0;
        }
        return total / success;
    }

    static String status(double rataRata) {
        if (rataRata >= 20) {
            return "LAYAK";
        } else {
            return "TIDAK LAYAK";
        }
    }
}
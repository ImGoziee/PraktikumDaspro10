public class PengunjungKafe10 {
    static void daftarPengunjung(String... namaPengunjung) {
        System.out.println("Daftar nama pengunjung:");
        for (String nama : namaPengunjung) {
            System.out.println("- " + nama);
        }
    }

    public static void main(String[] args) {
        System.out.println(hitungTotalBelanja(10000));
        System.out.println(hitungTotalBelanja(10000, 15000, 25000));
        System.out.println(hitungTotalBelanja(10000, 15000, 30000, 5000, 25000));
    }

    static int hitungTotalBelanja(int... harga) {
        int total = 0;

        for (int nilai : harga) {
            total += nilai;
        }

        return total;
    }
}

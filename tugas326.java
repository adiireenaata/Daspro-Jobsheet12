import java.util.Scanner;

public class tugas326 {

    static Scanner input = new Scanner(System.in);

    static void inputData(int[][] data, String[] layanan) {
        for (int i = 0; i < layanan.length; i++) {
            System.out.println("\nLayanan: " + layanan[i]);

            for (int j = 0; j < data[i].length; j++) {
                System.out.print("Berat cucian hari ke-"
                        + (j + 1) + " (kg): ");
                data[i][j] = input.nextInt();
            }
        }
    }

    static void tampilData(int[][] data, String[] layanan,
            int[] harga) {

        System.out.println("\n========== REKAP LAUNDRY ==========");

        System.out.printf("%-18s", "Layanan");

        for (int j = 0; j < data[0].length; j++) {
            System.out.printf("%-10s", "Hari " + (j + 1));
        }

        System.out.printf("%-12s%n", "Total");

        for (int i = 0; i < layanan.length; i++) {
            System.out.printf("%-18s", layanan[i]);

            for (int j = 0; j < data[i].length; j++) {
                System.out.printf("%-10d", data[i][j]);
            }

            System.out.printf("%-12d%n",
                    totalPerLayanan(data, i));
        }
    }

    static int totalPerLayanan(int[][] data, int idxLayanan) {
        int total = 0;

        for (int j = 0; j < data[idxLayanan].length; j++) {
            total += data[idxLayanan][j];
        }

        return total;
    }

    static void layananTerbanyak(int[][] data,
            String[] layanan) {

        int indeks = 0;

        for (int i = 1; i < layanan.length; i++) {
            if (totalPerLayanan(data, i)
                    > totalPerLayanan(data, indeks)) {
                indeks = i;
            }
        }

        System.out.println("\nLayanan dengan cucian terbanyak: "
                + layanan[indeks]);

        System.out.println("Total berat: "
                + totalPerLayanan(data, indeks) + " kg");
    }

    static int hariTersibuk(int[][] data) {
        int indeks = 0;
        int terbesar = 0;

        for (int j = 0; j < data[0].length; j++) {
            int total = 0;

            for (int i = 0; i < data.length; i++) {
                total += data[i][j];
            }

            if (total > terbesar) {
                terbesar = total;
                indeks = j;
            }
        }

        return indeks;
    }

    static void hitungPendapatan(int[][] data,
            String[] layanan, int[] harga) {

        int totalPendapatan = 0;

        System.out.println("\n====== PENDAPATAN LAUNDRY ======");

        for (int i = 0; i < layanan.length; i++) {
            int total = totalPerLayanan(data, i);
            int pendapatan = total * harga[i];

            System.out.println(layanan[i]
                    + " = Rp" + pendapatan);

            totalPendapatan += pendapatan;
        }

        System.out.println("Total pendapatan = Rp"
                + totalPendapatan);
    }

    public static void main(String[] args) {

        System.out.print("Masukkan jumlah layanan: ");
        int jumlahLayanan = input.nextInt();

        System.out.print("Masukkan jumlah hari: ");
        int jumlahHari = input.nextInt();

        if (jumlahLayanan <= 0 || jumlahHari <= 0) {
            System.out.println("Jumlah layanan dan hari harus lebih dari 0.");
            input.close();
            return;
        }

        String[] layanan = new String[jumlahLayanan];
        int[] harga = new int[jumlahLayanan];

        int[][] data = new int[jumlahLayanan][jumlahHari];

        for (int i = 0; i < jumlahLayanan; i++) {
            input.nextLine();

            System.out.print("\nMasukkan nama layanan ke-"
                    + (i + 1) + ": ");
            layanan[i] = input.nextLine();

            System.out.print("Masukkan harga per kg: ");
            harga[i] = input.nextInt();
        }

        System.out.println("\n=== INPUT BERAT CUCIAN ===");

        inputData(data, layanan);

        tampilData(data, layanan, harga);

        layananTerbanyak(data, layanan);

        int hari = hariTersibuk(data);

        System.out.println("\nHari tersibuk adalah Hari ke-"
                + (hari + 1));

        hitungPendapatan(data, layanan, harga);

        input.close();
    }
}

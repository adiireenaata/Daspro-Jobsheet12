import java.util.Scanner;

public class tugas226 {

    static Scanner input = new Scanner(System.in);

    static double[] inputSetoran(int n) {
        double[] setoran = new double[n];

        for (int i = 0; i < n; i++) {
            System.out.print("Berat setoran nasabah ke-"
                    + (i + 1) + " (kg): ");
            setoran[i] = input.nextDouble();
        }

        return setoran;
    }

    static void tampilSetoran(double[] setoran) {
        System.out.println("\n=== DATA SETORAN ===");

        for (int i = 0; i < setoran.length; i++) {
            System.out.println("Nasabah ke-" + (i + 1)
                    + " : " + setoran[i] + " kg");
        }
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
        int indeks = 0;

        for (int i = 1; i < setoran.length; i++) {
            if (setoran[i] > setoran[indeks]) {
                indeks = i;
            }
        }

        return indeks;
    }

    public static void main(String[] args) {

        System.out.print("Masukkan jumlah nasabah: ");
        int n = input.nextInt();

        if (n <= 0) {
            System.out.println("Jumlah nasabah harus lebih dari 0.");
            input.close();
            return;
        }

        double[] data = inputSetoran(n);

        tampilSetoran(data);

        System.out.println("\n=== SALDO NASABAH ===");

        for (int i = 0; i < data.length; i++) {
            double saldo = hitungSaldo(data[i], 3000);

            System.out.println("Saldo nasabah ke-" + (i + 1)
                    + " = Rp" + saldo);
        }

        System.out.println("\nTotal seluruh setoran = "
                + totalSetoran(data) + " kg");

        int terbesar = nasabahTerbanyak(data);

        System.out.println("Setoran terbanyak dimiliki nasabah ke-"
                + (terbesar + 1));

        System.out.println("Berat setoran terbesar = "
                + data[terbesar] + " kg");

        input.close();
    }
}

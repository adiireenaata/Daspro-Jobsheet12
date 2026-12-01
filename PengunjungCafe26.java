static int hitungTotalBelanja(int... harga) {
    int total = 0;
    for (int h : harga) total += h;
    return total;
}

public static void main(String[] args) {
    System.out.println(hitungTotalBelanja(15000));                          // 15000
    System.out.println(hitungTotalBelanja(15000, 20000, 22000));            // 57000
    System.out.println(hitungTotalBelanja(15000, 20000, 22000, 12000, 10000)); // 79000
}

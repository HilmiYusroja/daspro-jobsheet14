package Rekrusif;

import java.util.Scanner;
public class Tugas1_11 {
    static Scanner input = new Scanner(System.in);

    static int penjumlahan(int n) {
        if (n == 0) {
            return (0);
        } else {
            System.out.print("Masukkan angka ke-" + n + ": ");
            int m = input.nextInt();
            return (m += penjumlahan(n - 1));
        }
    }

    static int penjumlahanIteratif(int n) {
        int angka = 0;

        for (int i = n; i >= 1; i--) {
            System.out.print("Masukkan angka ke-" + i + ": ");
            int m = input.nextInt();

            angka += m;
        }

        return angka;
    }

    public static void main(String[] args) {
        int angka;

        System.out.print("Masukkan nilai yang ingin diinputkan : ");
        angka = input.nextInt();

        System.out.println(penjumlahan(angka));
        System.out.println(penjumlahanIteratif(angka));
    }
}

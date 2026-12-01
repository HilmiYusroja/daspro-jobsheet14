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

    public static void main(String[] args) {
        int angka;

        System.out.print("Masukkan nilai yang ingin diinputkan : ");
        angka = input.nextInt();

        System.out.println(penjumlahan(angka));
    }
}

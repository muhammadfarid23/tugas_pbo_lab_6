/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package soal3;

import java.util.Scanner;

public class Soal3 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        // a. Masukkan jumlah elemen
        System.out.print("Masukkan jumlah elemen: ");
        int n = in.nextInt();

        int[] arr = new int[n];

        // b. Input elemen
        for (int i = 0; i < n; i++) {
            System.out.print("Elemen ke-" + i + ": ");
            arr[i] = in.nextInt();
        }

        // c. Nilai terbesar & terkecil + indeks
        int max = arr[0], min = arr[0];
        int idxMax = 0, idxMin = 0;

        for (int i = 0; i < n; i++) {
            if (arr[i] > max) { max = arr[i]; idxMax = i; }
            if (arr[i] < min) { min = arr[i]; idxMin = i; }
        }

        System.out.println("Nilai terbesar = " + max + " (index " + idxMax + ")");
        System.out.println("Nilai terkecil = " + min + " (index " + idxMin + ")");

        // d. Jumlah + rata-rata
        int total = 0;
        for (int x : arr) total += x;
        double rata = (double) total / n;
        System.out.println("Total = " + total);
        System.out.println("Rata-rata = " + rata);

        // e. Jumlah indeks ganjil
        int sumGanjil = 0;
        for (int i = 1; i < n; i += 2) sumGanjil += arr[i];
        System.out.println("Jumlah indeks ganjil = " + sumGanjil);

        // f. Jumlah indeks genap
        int sumGenap = 0;
        for (int i = 0; i < n; i += 2) sumGenap += arr[i];
        System.out.println("Jumlah indeks genap = " + sumGenap);

        // g. Cek ganjil/genap
        if (sumGanjil % 2 == 0)
            System.out.println("Penjumlahan indeks ganjil = GENAP");
        else
            System.out.println("Penjumlahan indeks ganjil = GANJIL");

        // h. Urutkan array
        java.util.Arrays.sort(arr);
        System.out.println("Array setelah diurutkan: " + java.util.Arrays.toString(arr));
    }
}

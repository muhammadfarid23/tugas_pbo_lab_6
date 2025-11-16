/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package soal1;

public class ContohArray {
    public static void main(String[] args) {

        // 1. Deklarasi lalu inisialisasi ukuran
        int[] angka1 = new int[5]; 
        // Mengisi nilai secara manual
        angka1[0] = 5;
        angka1[1] = 10;
        angka1[2] = 15;
        angka1[3] = 20;
        angka1[4] = 25;

        // 2. Deklarasi + langsung isi nilai
        int[] angka2 = {1, 2, 3, 4, 5};

        // 3. Menggunakan keyword new dengan nilai langsung
        int[] angka3 = new int[]{10, 20, 30, 40};

        // Menampilkan semua array
        System.out.println("Isi angka1:");
        for (int i = 0; i < angka1.length; i++) {
            System.out.print(angka1[i] + " ");
        }

        System.out.println("\n\nIsi angka2:");
        for (int i = 0; i < angka2.length; i++) {
            System.out.print(angka2[i] + " ");
        }

        System.out.println("\n\nIsi angka3:");
        for (int i = 0; i < angka3.length; i++) {
            System.out.print(angka3[i] + " ");
        }
    }
}

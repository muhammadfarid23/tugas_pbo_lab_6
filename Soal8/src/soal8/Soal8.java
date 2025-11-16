/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package soal8;

import java.util.Scanner;

public class Soal8 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.print("Jumlah thread: ");
        int n = in.nextInt();

        for (int i = 1; i <= n; i++) {
            Thread t = new Thread(() -> {
                System.out.println("Thread sedang berjalan: " + Thread.currentThread().getName());
            });
            t.start();
        }
    }
}

/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package soal6;

import java.util.*;

public class Soal6 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        ArrayList<Integer> list = new ArrayList<>();

        System.out.print("Berapa banyak angka? ");
        int n = in.nextInt();

        for (int i = 0; i < n; i++) {
            try {
                System.out.print("Angka ke-" + i + ": ");
                int x = in.nextInt();
                list.add(x);
            } catch (Exception e) {
                System.out.println("Input harus bilangan!");
                return;
            }
        }

        int sum = 0;
        for (int x : list) sum += x;

        System.out.println("Rata-rata = " + (double) sum / n);
    }
}

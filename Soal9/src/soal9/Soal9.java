/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package soal9;

public class Soal9 {
    public static void main(String[] args) {
        int[] age = {12, 4, 5, 2, 6};

        // 1. For biasa
        for (int i = 0; i < age.length; i++)
            System.out.println(age[i]);

        // 2. For-each
        for (int a : age)
            System.out.println(a);
    }
}


/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package soal10;

// Soal10.java
public class Soal10 {
    public static void main(String[] args) {

        // Array dengan berbagai tipe data
        Object[] data = {19, 0.2, 'C', "Java", true};

        // Menampilkan isi array
        System.out.println("Isi array dengan berbagai tipe data:");
        for (Object item : data) {
            System.out.println(item + " (Tipe: " + item.getClass().getSimpleName() + ")");
        }
    }
}

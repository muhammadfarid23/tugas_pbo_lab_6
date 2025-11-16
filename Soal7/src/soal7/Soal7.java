/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package soal7;

// Soal7.java
class MyThread extends Thread {
    @Override
    public void run() {
        System.out.println("Thread berjalan: " + this.getName());
    }
}

public class Soal7 {
    public static void main(String[] args) {
        // Membuat dan menjalankan thread
        MyThread t1 = new MyThread();
        MyThread t2 = new MyThread();

        t1.setName("Thread-1");
        t2.setName("Thread-2");

        t1.start();
        t2.start();
    }
}

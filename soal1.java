package com.mycompany.tugas2PBO;

import java.util.Scanner;

public class soal1 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan karakter pertama: ");
        char c1 = input.next().charAt(0);

        System.out.print("Masukkan karakter kedua: ");
        char c2 = input.next().charAt(0);

        System.out.print("Masukkan karakter ketiga: ");
        char c3 = input.next().charAt(0);

        String vokal = "aiueo";

        boolean kondisi = 
            !vokal.contains(String.valueOf(c1)) &&
             vokal.contains(String.valueOf(c2)) &&
            !vokal.contains(String.valueOf(c3));

        if (kondisi) {
            System.out.println("Memiliki pola Konsonan-Vokal-Konsonan");
        } else {
            System.out.println("Tidak memiliki pola Konsonan-Vokal-Konsonan");
        }

        input.close();
    }
}
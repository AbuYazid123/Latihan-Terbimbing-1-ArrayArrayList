package bagian2.arraylist;

import java.util.ArrayList;

public class LatihanMandiriNilaiTerbesar {

    public static void main(String[] args) {

        ArrayList<Integer> angka = new ArrayList<>();

        angka.add(25);
        angka.add(10);
        angka.add(45);
        angka.add(30);
        angka.add(18);

        int terbesar = angka.get(0);

        for (int nilai : angka) {
            if (nilai > terbesar) {
                terbesar = nilai;
            }
        }

        System.out.println("Isi ArrayList:");
        System.out.println(angka);

        System.out.println("\nNilai terbesar = " + terbesar);
    }
}
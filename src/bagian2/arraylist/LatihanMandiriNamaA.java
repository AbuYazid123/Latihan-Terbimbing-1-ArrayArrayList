package bagian2.arraylist;

import java.util.ArrayList;

public class LatihanMandiriNamaA {

    public static void main(String[] args) {

        ArrayList<String> nama = new ArrayList<>();

        nama.add("Andi");
        nama.add("Budi");
        nama.add("Aisyah");
        nama.add("Doni");
        nama.add("Aulia");
        nama.add("Rina");

        System.out.println("Nama yang diawali huruf A:");

        for (String n : nama) {
            if (n.startsWith("A")) {
                System.out.println(n);
            }
        }
    }
}
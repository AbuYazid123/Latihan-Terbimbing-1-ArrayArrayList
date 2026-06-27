package bagian1.array;

public class LatihanMandiriGenap {
     public static void main(String[] args) {

        int[] angka = {4, 8, 15, 16, 23, 42};

        int jumlahGenap = 0;

        for (int i = 0; i < angka.length; i++) {
            if (angka[i] % 2 == 0) {
                jumlahGenap++;
            }
        }

        System.out.println("Data Angka:");

        for (int a : angka) {
            System.out.print(a + " ");
        }

        System.out.println("\n\nJumlah angka genap = " + jumlahGenap);
    }
}

package bagian1.array;

public class LatihanMandiriSuhu {
    public static void main(String[] args) {

        double[] suhu = {30.5, 29.8, 31.2, 28.9, 32.1, 30.0};

        double tertinggi = suhu[0];
        double terendah = suhu[0];

        for (int i = 1; i < suhu.length; i++) {
            if (suhu[i] > tertinggi) {
                tertinggi = suhu[i];
            }

            if (suhu[i] < terendah) {
                terendah = suhu[i];
            }
        }

        System.out.println("Data Suhu Harian");
        for (double s : suhu) {
            System.out.println(s + "°C");
        }

        System.out.println("\nSuhu Tertinggi : " + tertinggi + "°C");
        System.out.println("Suhu Terendah  : " + terendah + "°C");
    }
}

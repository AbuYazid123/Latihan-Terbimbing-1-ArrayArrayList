package tugas;

import java.util.ArrayList;

public class KelasKuliah {

    private ArrayList<Mahasiswa> daftarMahasiswa;

    // Constructor
    public KelasKuliah() {
        daftarMahasiswa = new ArrayList<>();
    }

    // Menambah mahasiswa
    public void tambahMahasiswa(Mahasiswa mhs) {
        daftarMahasiswa.add(mhs);
    }

    // Menghitung rata-rata nilai
    public double hitungRataRata() {

        double total = 0;

        for (Mahasiswa m : daftarMahasiswa) {
            total += m.getNilai();
        }

        return total / daftarMahasiswa.size();
    }

    // Menghitung jumlah mahasiswa lulus
    public int jumlahLulus() {

        int jumlah = 0;

        for (Mahasiswa m : daftarMahasiswa) {

            if (m.lulus()) {
                jumlah++;
            }

        }

        return jumlah;
    }

    // Menampilkan seluruh data mahasiswa
    public void tampilkanSemua() {

        System.out.println("===== DAFTAR MAHASISWA =====");

        for (Mahasiswa m : daftarMahasiswa) {

            System.out.println("-------------------------");
            System.out.println("Nama  : " + m.getNama());
            System.out.println("NPM   : " + m.getNpm());
            System.out.println("Nilai : " + m.getNilai());
            System.out.println("Status: " + (m.lulus() ? "Lulus" : "Tidak Lulus"));

        }

    }

    // Jumlah data mahasiswa
    public int jumlahMahasiswa() {
        return daftarMahasiswa.size();
    }

}
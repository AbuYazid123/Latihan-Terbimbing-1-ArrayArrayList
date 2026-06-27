package tugas;
/*
Nama  : Abu Yazid
NPM   : 2410010655
*/
public class MainTugas {

    public static void main(String[] args) {

        // Array Mata Kuliah
        String[] mataKuliah = {
            "Pemrograman Berbasis Objek",
            "Basis Data",
            "Jaringan Komputer"
        };

        System.out.println("===== DAFTAR MATA KULIAH =====");

        for (String mk : mataKuliah) {
            System.out.println("- " + mk);
        }

        System.out.println();

        // Membuat objek kelas
        KelasKuliah kelas = new KelasKuliah();

        // Menambah 5 mahasiswa
        kelas.tambahMahasiswa(new Mahasiswa("Abu", "2410010655", 92));
        kelas.tambahMahasiswa(new Mahasiswa("Budi", "2410010656", 55));
        kelas.tambahMahasiswa(new Mahasiswa("Citra", "2410010657", 78));
        kelas.tambahMahasiswa(new Mahasiswa("Dina", "2410010658", 90));
        kelas.tambahMahasiswa(new Mahasiswa("Eko", "2410010659", 45));

        // Menampilkan data mahasiswa
        kelas.tampilkanSemua();

        System.out.println();

        // Rata-rata
        System.out.println("Rata-rata Nilai : " + kelas.hitungRataRata());

        // Jumlah lulus
        System.out.println("Jumlah Lulus    : " + kelas.jumlahLulus());

        // Tambah mahasiswa baru
        kelas.tambahMahasiswa(new Mahasiswa(
                "Abu Yazid",
                "2410010555",
                95));

        System.out.println();

        System.out.println("Mahasiswa baru berhasil ditambahkan.");

        System.out.println("Jumlah mahasiswa sekarang : "
                + kelas.jumlahMahasiswa());

    }

}
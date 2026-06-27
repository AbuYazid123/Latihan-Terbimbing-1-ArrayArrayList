package bagian3.perpustakaan;
public class MainPerpustakaan {
    public static void main(String[] args) {
        Perpustakaan perpus = new Perpustakaan();
        perpus.tambahBuku(new Buku(
                "Laskar Pelangi",
                "Andrea Hirata",
                2005));

        perpus.tambahBuku(new Buku(
                "Negeri 5 Menara",
                "Ahmad Fuadi",
                2009));

        perpus.tambahBuku(new Buku(
                "Sang Pemimpi",
                "Andrea Hirata",
                2006));

        System.out.println("=== Semua Buku ===");

        perpus.tampilkanSemua();

        System.out.println();

        System.out.println("=== Meminjam Buku ===");

        perpus.pinjamBuku("Laskar Pelangi");

        perpus.tampilkanSemua();

        System.out.println();

        System.out.println("=== Mengembalikan Buku ===");

        perpus.kembalikanBuku("Laskar Pelangi");

        perpus.tampilkanSemua();

        System.out.println();

        System.out.println("=== Cari Penulis Andrea Hirata ===");

        perpus.cariPenulis("Andrea Hirata");

    }

}
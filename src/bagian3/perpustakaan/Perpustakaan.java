package bagian3.perpustakaan;
import java.util.ArrayList;

public class Perpustakaan {
    private ArrayList<Buku> daftarBuku = new ArrayList<>();

    // Menambah buku
    public void tambahBuku(Buku buku) {
        daftarBuku.add(buku);
    }

    // Meminjam buku
    public void pinjamBuku(String judul) {

        for (Buku buku : daftarBuku) {

            if (buku.getJudul().equalsIgnoreCase(judul)) {

                if (!buku.isDipinjam()) {
                    buku.setDipinjam(true);
                    System.out.println("Buku berhasil dipinjam.");
                } else {
                    System.out.println("Buku sedang dipinjam.");
                }

                return;
            }
        }

        System.out.println("Buku tidak ditemukan.");
    }

    // =============================
    // LATIHAN NOMOR 1
    // =============================

    public void kembalikanBuku(String judul) {

        for (Buku buku : daftarBuku) {

            if (buku.getJudul().equalsIgnoreCase(judul)) {

                buku.setDipinjam(false);

                System.out.println("Buku berhasil dikembalikan.");

                return;
            }
        }

        System.out.println("Buku tidak ditemukan.");
    }

    // =============================
    // LATIHAN NOMOR 3
    // =============================

    public void cariPenulis(String penulis) {

        boolean ditemukan = false;

        for (Buku buku : daftarBuku) {

            if (buku.getPenulis().equalsIgnoreCase(penulis)) {

                buku.info();

                ditemukan = true;
            }

        }

        if (!ditemukan) {
            System.out.println("Tidak ada buku dari penulis tersebut.");
        }

    }

    // Menampilkan seluruh buku
    public void tampilkanSemua() {

        for (Buku buku : daftarBuku) {

            buku.info();

        }

    }

}
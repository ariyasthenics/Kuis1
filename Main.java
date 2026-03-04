public class Main {
    public static void main(String[] args) {

        Perpustakaan perpus = new Perpustakaan();

        perpus.tambahBuku(new Buku("BK001", "Pemrograman Java", "Eka Setiawan"));
        perpus.tambahBuku(new Buku("BK002", "Struktur Data", "Bambang"));
        perpus.tambahBuku(new Buku("BK003", "Basis Data", "Andi"));
        perpus.tambahBuku(new Buku("BK004", "Algoritma", "Rina"));
        perpus.tambahBuku(new Buku("BK005", "OOP Java", "Dewi"));

        perpus.tambahMahasiswa(new Mahasiswa("220101", "Ali"));
        perpus.tambahMahasiswa(new Mahasiswa("220102", "Budi"));

        Mahasiswa m1 = perpus.cariMahasiswa("220101");
        Mahasiswa m2 = perpus.cariMahasiswa("220102");

        m1.pinjamBuku(perpus.cariBuku("BK001"));
        m1.pinjamBuku(perpus.cariBuku("BK002"));

        m2.pinjamBuku(perpus.cariBuku("BK001"));

        m1.kembalikanBuku("BK001");

        m2.pinjamBuku(perpus.cariBuku("BK001"));

        perpus.tampilkanPeminjaman();
    }
}
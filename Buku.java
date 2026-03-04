public class Buku {
    String kodeBuku;
    String judul;
    String penulis;
    boolean statusDipinjam;

    public Buku(String kodeBuku, String judul, String penulis) {
        this.kodeBuku = kodeBuku;
        this.judul = judul;
        this.penulis = penulis;
        this.statusDipinjam = false;
    }

    public void tampilkanInfo() {
        System.out.println(judul + " oleh " + penulis + 
            (statusDipinjam ? " (Sedang Dipinjam)" : " (Tersedia)"));
    }
}
public class Mahasiswa {
    String nim;
    String nama;
    Buku[] bukuDipinjam;
    int jumlahPinjam;
    public Mahasiswa(String nim, String nama) {
        this.nim = nim;
        this.nama = nama;
        this.bukuDipinjam = new Buku[2];    
        this.jumlahPinjam = 0;
    }

    public boolean pinjamBuku(Buku buku) {
        if (jumlahPinjam >= 2) {
            System.out.println("Gagal! " + nama + " sudah meminjam 2 buku.");
            return false;
        }

        if (buku.statusDipinjam) {
            System.out.println("Gagal meminjam buku: " + buku.judul + 
                " karena sudah dipinjam orang lain.");
            return false;
        }

        bukuDipinjam[jumlahPinjam] = buku;
        jumlahPinjam++;
        buku.statusDipinjam = true;
        System.out.println(nama + " berhasil meminjam " + buku.judul);
        return true;
    }

    public boolean kembalikanBuku(String kodeBuku) {
        for (int i = 0; i < jumlahPinjam; i++) {
            if (bukuDipinjam[i].kodeBuku.equals(kodeBuku)) {
                bukuDipinjam[i].statusDipinjam = false;
                System.out.println(nama + " mengembalikan " + bukuDipinjam[i].judul);

                for (int j = i; j < jumlahPinjam - 1; j++) {
                    bukuDipinjam[j] = bukuDipinjam[j + 1];
                }

                bukuDipinjam[jumlahPinjam - 1] = null;
                jumlahPinjam--;
                return true;
            }
        }
        System.out.println("Buku tidak ditemukan.");
        return false;
    }

    public void tampilkanPinjaman() {
        if (jumlahPinjam > 0) {
            System.out.print(nama + " meminjam: ");
            for (int i = 0; i < jumlahPinjam; i++) {
                System.out.print(bukuDipinjam[i].judul + " ");
            }
            System.out.println();
        }
    }
}
public class Buku {

    private String judulBuku;
    private int tahun;
    private String warnaBuku;
    private String sinopsis; //atribut sinopsis
    private Kategori kategori;
    private Penulis penulis;

    //constructor untuk semua attribute.
    public Buku(String judulBuku, int tahun, String warnaBuku, String sinopsis, Kategori kategori, Penulis penulis) {
        this.judulBuku = judulBuku;
        this.tahun = tahun;
        this.warnaBuku = warnaBuku;
        this.sinopsis = sinopsis; //mengisi nilai sinopsis saat object dibuat
        this.kategori = kategori;
        this.penulis = penulis;
    }
//method untuk menghitung jumlah kata pada atribut
    public int hitungJumlahKata() {
        return sinopsis.split(" ").length;
    }

    public int cekKesamaan(Buku b) {
        int sama = 0;
        int total = 6;

        if (this.judulBuku.equals(b.judulBuku)) sama++;
        if (this.tahun == b.tahun) sama++;
        if (this.warnaBuku.equals(b.warnaBuku)) sama++;
        if (this.sinopsis.equals(b.sinopsis)) sama++;
        if (this.kategori.getNamaKategori().equals(b.kategori.getNamaKategori())) sama++;
        if (this.penulis.getNamaPenulis().equals(b.penulis.getNamaPenulis())) sama++;

        return (sama * 100) / total;
    }
//Method copy yang mengembalikan object yang nilainya sama
    public Buku copy() {
        return new Buku(judulBuku, tahun, warnaBuku, sinopsis, kategori, penulis);
    }

    public void tampilkan() {
    System.out.println("Judul : " + judulBuku +
            ", Tahun : " + tahun +
            ", Warna : " + warnaBuku +
            ", Penulis : " + penulis.getNamaPenulis() +
            ", Sinopsis : " + sinopsis);
}
    }

public class Main {
    public static void main(String[] args) {

        Penulis dida = new Penulis("Dida");
        Penulis jannah = new Penulis("Jannah");
        Penulis kibo = new Penulis("Kibo");
        Penulis gani = new Penulis("Gani");
        Penulis bina = new Penulis("Bina");
        Penulis heta = new Penulis("Heta");

        Kategori teknologi = new Kategori("Teknologi");
        Kategori filsafat = new Kategori("Filsafat");
        Kategori sejarah = new Kategori("Sejarah");
        Kategori agama = new Kategori("Agama");
        Kategori psikologi = new Kategori("Psikologi");
        Kategori politik = new Kategori("Politik");
        Kategori fiksi = new Kategori("Fisik");

        System.out.println("KATEGORI : TEKNOLOGI");

        Buku bk1 = new Buku("Code Java",2021,"Hitam","buku ini menjelaskan dasar pemrograman java untuk pemula secara lengkap",teknologi,dida);
        Buku bk2 = new Buku("Python",2022,"Biru","buku ini membahas dasar python untuk analisis data dan machine learning",teknologi,jannah);
        Buku bk3 = new Buku("Masa Depan",2023,"Pink","buku ini menjelaskan perkembangan teknologi masa depan yang sangat canggih",teknologi,kibo);
        Buku bk4 = new Buku("Website",2024,"Hijau","buku ini menjelaskan cara membuat website modern menggunakan html css javascript",teknologi,gani);
        Buku bk5 = new Buku("Jaringan",2025,"Kuning","buku ini menjelaskan konsep jaringan komputer internet router dan keamanan",teknologi,bina);

        bk1.tampilkan();
        bk2.tampilkan();
        bk3.tampilkan();
        bk4.tampilkan();
        bk5.tampilkan();

        System.out.println("\nKATEGORI : FILSAFAT");

        Buku bu1 = new Buku("Bijak Filsafat",2019,"Ungu","buku ini membahas pemikiran filsuf dunia tentang kehidupan dan kebijaksanaan",filsafat,dida);
        Buku bu2 = new Buku("Logika Dalam Berfikir",2020,"Orange","buku ini mengajarkan cara berpikir logis kritis dan rasional",filsafat,kibo);
        Buku bu3 = new Buku("Sejarah Filsafat",2000,"Putih","buku ini menjelaskan sejarah perkembangan filsafat dari zaman kuno",filsafat,heta);
        Buku bu4 = new Buku("Moral Kehidupan",2024,"Coklat","buku ini membahas nilai moral etika dan tanggung jawab manusia",filsafat,jannah);
        Buku bu5 = new Buku("Pengantar Filsafat",2025,"Burgundy","buku ini menjadi pengantar memahami dasar filsafat secara sederhana",filsafat,gani);

        bu1.tampilkan();
        bu2.tampilkan();
        bu3.tampilkan();
        bu4.tampilkan();
        bu5.tampilkan();

        System.out.println("\nKATEGORI : SEJARAH");

        Buku ub1 = new Buku("Manusia Purba",2018,"Magenta","buku ini menjelaskan kehidupan manusia purba dan perkembangan peradaban awal",sejarah,heta);
        Buku ub2 = new Buku("Dinosaurus",2017,"Navy","buku ini membahas sejarah dinosaurus yang pernah hidup di bumi",sejarah,kibo);
        Buku ub3 = new Buku("Kera adalah Manusia",2020,"Olive","buku ini menjelaskan teori evolusi manusia dari masa ke masa",sejarah,gani);
        Buku ub4 = new Buku("Kehidupan Dunia",2023,"Peach","buku ini membahas sejarah perkembangan kehidupan manusia di dunia",sejarah,jannah);
        Buku ub5 = new Buku("Nomaden",2021,"Gold","buku ini menjelaskan kehidupan manusia yang berpindah pindah tempat",sejarah,dida);

        ub1.tampilkan();
        ub2.tampilkan();
        ub3.tampilkan();
        ub4.tampilkan();
        ub5.tampilkan();

        System.out.println("\nKATEGORI : AGAMA");

        Buku ktgr1 = new Buku("ISLAM",2020,"Sky Blue","buku ini menjelaskan ajaran islam tentang iman ibadah dan akhlak",agama,kibo);
        Buku ktgr2 = new Buku("KRISTEN",2021,"Silver","buku ini membahas ajaran kristen tentang kasih dan kehidupan",agama,jannah);
        Buku ktgr3 = new Buku("KATOLIK",2025,"Merah","buku ini menjelaskan sejarah dan ajaran gereja katolik",agama,dida);
        Buku ktgr4 = new Buku("HINDU",2005,"Cream","buku ini menjelaskan kepercayaan hindu dan kitab sucinya",agama,bina);
        Buku ktgr5 = new Buku("BUDHA",2004,"Abu-abu","buku ini menjelaskan ajaran budha tentang kehidupan dan pencerahan",agama,heta);

        ktgr1.tampilkan();
        ktgr2.tampilkan();
        ktgr3.tampilkan();
        ktgr4.tampilkan();
        ktgr5.tampilkan();

        System.out.println("\nKATEGORI : PSIKOLOGI");

        Buku psi1 = new Buku("Kepribadian",2019,"Amber","buku ini membahas tipe tipe kepribadian manusia dalam psikologi",psikologi,dida);
        Buku psi2 = new Buku("Sosial",2018,"Crimson","buku ini menjelaskan perilaku sosial manusia dalam masyarakat",psikologi,kibo);
        Buku psi3 = new Buku("Mental Health",2016,"Plum","buku ini menjelaskan pentingnya menjaga kesehatan mental manusia",psikologi,jannah);
        Buku psi4 = new Buku("Motivasi Diri",2015,"Aqua","buku ini mengajarkan cara memotivasi diri untuk mencapai tujuan hidup",psikologi,gani);
        Buku psi5 = new Buku("Psikologi Dasar",2017,"Mint","buku ini menjelaskan konsep dasar ilmu psikologi manusia",psikologi,heta);

        psi1.tampilkan();
        psi2.tampilkan();
        psi3.tampilkan();
        psi4.tampilkan();
        psi5.tampilkan();

        System.out.println("\nKATEGORI : POLITIK");

        Buku plt1 = new Buku("Politik Indonesia",2020,"Lilac","buku ini membahas sistem politik indonesia sejarah pemerintahan dan demokrasi",politik,heta);
        Buku plt2 = new Buku("Politik Global",2022,"Charcoal","buku ini menjelaskan hubungan politik antar negara dalam dunia internasional",politik,bina);
        Buku plt3 = new Buku("Pemerintahan Dunia",2023,"Beige","buku ini menjelaskan sistem pemerintahan berbagai negara di dunia",politik,gani);
        Buku plt4 = new Buku("Kebijakan Politik",2021,"Taupe","buku ini membahas kebijakan politik pemerintah dan dampaknya bagi masyarakat",politik,dida);
        Buku plt5 = new Buku("Cara Berpolitik",2019,"Coral","buku ini menjelaskan strategi berpolitik etika politik dan kepemimpinan",politik,kibo);

            plt1.tampilkan();
            plt2.tampilkan();
            plt3.tampilkan();
            plt4.tampilkan();
            plt5.tampilkan();

System.out.println("\nKATEGORI : FIKSI");

        Buku fi1 = new Buku("Malin Kundang",2019,"Cerulean","buku ini menceritakan legenda malin kundang yang durhaka kepada ibunya",fiksi,jannah);
        Buku fi2 = new Buku("Sang Pemimpi",2017,"Vermilion","buku ini menceritakan perjuangan anak muda meraih mimpi besar",fiksi,bina);
        Buku fi3 = new Buku("Peri dan Manusia",2021,"Zaffre","buku ini menceritakan kisah persahabatan antara peri dan manusia",fiksi,heta);
        Buku fi4 = new Buku("Pangeran Cilik",2016,"Ice Blue","buku ini menceritakan perjalanan seorang pangeran kecil menjelajahi dunia",fiksi,jannah);
        Buku fi5 = new Buku("Singa Berbicara",2018,"Fuchsia","buku ini menceritakan singa ajaib yang dapat berbicara dengan manusia",fiksi,dida);

            fi1.tampilkan();
            fi2.tampilkan();
            fi3.tampilkan();
            fi4.tampilkan();
            fi5.tampilkan();

//method hitung jumlah kata
        System.out.println("\nContoh tampilkan Method pada Soal:");

        System.out.println("Jumlah kata sinopsis buku pertama: " + bk1.hitungJumlahKata());
        
//Method cek tingkat kesamaan, dengan parameter object lain dan nilai kembalian 0- 100% sesuai kesamaan attribute kedua object,  
        Buku copyBuku = bk1.copy();


        System.out.println("Kesamaan buku asli dan copy: " + bk1.cekKesamaan(copyBuku) + "%");
    }
}
public class Main {
    public static void main(String[] args){
        Pegawai[] daftarPegawai = new Pegawai[3];
        daftarPegawai[0] = new PegawaiTetap("Budi Sentosa", "PG001", "Kepala Toko", 4500000);
        daftarPegawai[1] = new PegawaiTetap("Siti Maymunah", "PG002", "Kasir", 3200000);
        daftarPegawai[2] = new PegawaiHarian("Andri Gunawan", "PG003", "Pramuniaga", 120, 25000);

        System.out.println("======= DATA GAJI PEGAWAI TOKO ======\n");
        for (Pegawai p : daftarPegawai){
            p.tampilkanInfo();
            System.out.println("=========================");
        }
    }
}

public class PegawaiHarian extends Pegawai{
    private int jamKerja;
    private double upahPerJam;

    public PegawaiHarian(String nama, String idPegawai, String posisi, int jamKerja, double upahPerJam){
        super(nama, idPegawai, posisi);
        this.jamKerja = jamKerja;
        this.upahPerJam = upahPerJam;
    }

    public int getJamKerja(){
        return jamKerja;
    }
    public void setJamKerja(int jamKerja){
        this.jamKerja = jamKerja;
    }

    public double upahPerJam(){
        return upahPerJam;
    }
    public void upahPerJam(double upahPerJam){
        this.upahPerJam = upahPerJam;
    }

    @Override
    public double hitungGaji(){
        return jamKerja * upahPerJam;
    }
}

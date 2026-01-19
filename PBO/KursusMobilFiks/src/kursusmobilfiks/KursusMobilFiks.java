package kursusmobilfiks;

public class KursusMobilFiks {

    private String nama;
    private int umur;
    private int jumlahPertemuan;
    private String jenisMobil;

    private final int biayaPerPertemuan = 100000;

    // NAMA 
    public void setNama(String nama) {
        if (nama == null || nama.trim().isEmpty()) {
            throw new IllegalArgumentException("Nama tidak boleh kosong");
        }
        this.nama = nama.trim();
    }

    public String getNama() {
        return nama;
    }

    //  UMUR 
    public void setUmur(int umur) {
        if (umur <= 17) {
            throw new IllegalArgumentException("Umur harus lebih dari 17");
            
        }
        this.umur = umur;
    }

    public int getUmur() {
        return umur;
    }

    //  JENIS MOBIL 
    public void setJenisMobil(String jenisMobil) {
        if (jenisMobil == null || jenisMobil.isEmpty()) {
            throw new IllegalArgumentException("Jenis mobil harus dipilih");
        }
        this.jenisMobil = jenisMobil;
    }

    public String getJenisMobil() {
        return jenisMobil;
    }

    // JUMLAH PERTEMUAN 
    public void setJumlahPertemuan(int jumlahPertemuan) {
        if (jumlahPertemuan <= 0) {
            throw new IllegalArgumentException("Jumlah pertemuan minimal 1");
        }
        this.jumlahPertemuan = jumlahPertemuan;
    }

    public int getJumlahPertemuan() {
        return jumlahPertemuan;
    }

    //  PERHITUNGAN BIAYA 
    public int hitungBiaya() {
        int total = jumlahPertemuan * biayaPerPertemuan;

        return total;
    }

    public int hitungDiskon() {
        if (jumlahPertemuan >= 10) {
            return hitungBiaya() * 10 / 100;
        }
        return 0;
    }

    public int hitungTotalSetelahDiskon() {
        return hitungBiaya() - hitungDiskon();
    }
}

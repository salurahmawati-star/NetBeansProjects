package kursusmobilfiks;

public class DataKursusMobil extends KursusMobilFiks {

    @Override
    public int hitungBiaya() {

        int total = super.hitungBiaya();

        if ("Manual".equalsIgnoreCase(getJenisMobil())) {
            total += getJumlahPertemuan() * 50000;
        }

        return total;
    }
}

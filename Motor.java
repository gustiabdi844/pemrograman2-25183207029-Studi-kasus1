public class Motor extends Kendaraan {
    public Motor(String platNomor, String merk, double tarifPerHari) {
        super(platNomor, merk, tarifPerHari);
    }

    @Override
    public double hitungBiayaSewa(int hari) {
        double biaya = getTarifPerHari() * hari;
        if (hari >= 3) {
            biaya *= 0.9; // diskon 10%
        }
        return biaya;
    }
}

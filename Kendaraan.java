public abstract class Kendaraan {
    private String platNomor;
    private String merk;
    private double tarifPerHari;

    public Kendaraan(String platNomor, String merk, double tarifPerHari) {
        this.platNomor = platNomor;
        this.merk = merk;
        this.tarifPerHari = tarifPerHari;
    }

    public String getPlatNomor() { return platNomor; }
    public String getMerk() { return merk; }
    public double getTarifPerHari() { return tarifPerHari; }

    public void tampilkanInfo() {
        System.out.print(getClass().getSimpleName() + " " + merk + " (" + platNomor + ")");
    }

    public abstract double hitungBiayaSewa(int hari);
}

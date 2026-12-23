import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class Main {
    public static void main(String[] args) {
        List<Kendaraan> daftar = new ArrayList<>();
        daftar.add(new Mobil("N 1234 AB", "Avanza", 350000, true));
        daftar.add(new Motor("N 5678 CD", "Vario", 80000));
        int[] lamaSewa = {2, 3};

        Locale indonesia = Locale.forLanguageTag("id-ID");
        double total = 0;

        for (int i = 0; i < daftar.size(); i++) {
            Kendaraan k = daftar.get(i);
            double biaya = k.hitungBiayaSewa(lamaSewa[i]);
            k.tampilkanInfo();
            System.out.println(String.format(indonesia, " - %d hari : Rp%,.0f", lamaSewa[i], biaya));
            total += biaya;
        }

        System.out.println(String.format(indonesia, "Total biaya sewa : Rp%,.0f", total));
    }
}

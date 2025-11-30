// Diskon.java
/**
 * Diskon adalah MenuItem "virtual" yang menunjukkan ada diskon spesial.
 * Diskon memiliki diskonRate (mis. 0.10 untuk 10%) dan threshold minimal total
 * supaya diskon berlaku (minTotal).
 *
 * Diskon disimpan di daftar menu dan diaplikasikan secara otomatis ketika
 * total pemesanan memenuhi syarat.
 */
public class Diskon extends MenuItem {
    private double diskonRate; // 0.10 = 10%
    private double minTotal;   // syarat minimal total untuk dapat diskon

    public Diskon(String nama, double diskonRate, double minTotal) {
        // harga untuk Diskon tidak relevan; set 0 dan kategori "diskon"
        super(nama, 0.0, "diskon");
        this.diskonRate = diskonRate;
        this.minTotal = minTotal;
    }

    public double getDiskonRate() { return diskonRate; }
    public double getMinTotal() { return minTotal; }

    @Override
    public void tampilMenu() {
        System.out.printf("Diskon  : %s | Besaran: %.0f%% | Syarat min total: Rp%.0f%n",
                getNama(), diskonRate * 100, minTotal);
    }

    @Override
    public String toFileString() {
        // format: Diskon|nama|diskonRate|minTotal
        return String.format("Diskon|%s|%.4f|%.2f", getNama(), diskonRate, minTotal);
    }
}

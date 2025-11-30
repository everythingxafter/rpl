// Minuman.java
public class Minuman extends MenuItem {
    private String jenisMinuman;

    public Minuman(String nama, double harga, String jenisMinuman) {
        super(nama, harga, "minuman");
        this.jenisMinuman = jenisMinuman;
    }

    public String getJenisMinuman() { return jenisMinuman; }
    public void setJenisMinuman(String jenisMinuman) { this.jenisMinuman = jenisMinuman; }

    @Override
    public void tampilMenu() {
        System.out.printf("Minuman : %s | Harga: Rp%.0f | Jenis: %s%n",
                getNama(), getHarga(), jenisMinuman);
    }

    @Override
    public String toFileString() {
        // format: Minuman|nama|harga|jenisMinuman
        return String.format("Minuman|%s|%.2f|%s", getNama(), getHarga(), jenisMinuman);
    }
}

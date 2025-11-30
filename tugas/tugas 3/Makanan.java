// Makanan.java
public class Makanan extends MenuItem {
    private String jenisMakanan;

    public Makanan(String nama, double harga, String jenisMakanan) {
        super(nama, harga, "makanan");
        this.jenisMakanan = jenisMakanan;
    }

    public String getJenisMakanan() { return jenisMakanan; }
    public void setJenisMakanan(String jenisMakanan) { this.jenisMakanan = jenisMakanan; }

    @Override
    public void tampilMenu() {
        System.out.printf("Makanan: %s | Harga: Rp%.0f | Jenis: %s%n",
                getNama(), getHarga(), jenisMakanan);
    }

    @Override
    public String toFileString() {
        // format: Makanan|nama|harga|jenisMakanan
        return String.format("Makanan|%s|%.2f|%s", getNama(), getHarga(), jenisMakanan);
    }
}

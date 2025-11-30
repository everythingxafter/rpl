// Pesanan.java
import java.io.*;
import java.text.DecimalFormat;
import java.util.ArrayList;


public class Pesanan {
    // inner class untuk menyimpan line item
    public static class LineItem {
        private MenuItem item;
        private int qty;

        public LineItem(MenuItem item, int qty) {
            this.item = item;
            this.qty = qty;
        }
        public MenuItem getItem() { return item; }
        public int getQty() { return qty; }
    }

    private ArrayList<LineItem> lines = new ArrayList<>();
    private DecimalFormat df = new DecimalFormat("#,###");

    public void addItem(MenuItem item, int qty) {
        // jika item sudah ada, tambahkan qty
        for (LineItem li : lines) {
            if (li.getItem().getNama().equalsIgnoreCase(item.getNama())) {
                // replace with increased qty
                int newQty = li.getQty() + qty;
                lines.remove(li);
                lines.add(new LineItem(item, newQty));
                return;
            }
        }
        lines.add(new LineItem(item, qty));
    }

    public double hitungTotalKotor() {
        double total = 0;
        for (LineItem li : lines) total += li.getItem().getHarga() * li.getQty();
        return total;
    }

    // Terapkan diskon yang terdapat di objek Menu (semua Diskon di menu)
    // Kita ambil diskon yang memenuhi syarat dan pakai yang memberikan pengurangan terbesar
    public double hitungDiskon(Menu menuObj) {
        double total = hitungTotalKotor();
        double bestDiscount = 0;
        for (MenuItem mi : menuObj.getItems()) {
            if (mi instanceof Diskon) {
                Diskon d = (Diskon) mi;
                if (total >= d.getMinTotal()) {
                    double potong = total * d.getDiskonRate();
                    if (potong > bestDiscount) bestDiscount = potong;
                }
            }
        }
        return bestDiscount;
    }

    // Mencetak struk ke stdout dan simpan ke file (filename)
    public void simpanStrukDanCetak(String filename, Menu menuObj) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(filename))) {
            bw.write("===== STRUK PEMESANAN =====\n");
            System.out.println("===== STRUK PEMESANAN =====");
            for (LineItem li : lines) {
                String line = String.format("%s x%d @Rp%.0f = Rp%.0f",
                        li.getItem().getNama(), li.getQty(), li.getItem().getHarga(),
                        li.getItem().getHarga() * li.getQty());
                bw.write(line + "\n");
                System.out.println(line);
            }

            double totalKotor = hitungTotalKotor();
            bw.write("---------------------------------\n");
            System.out.println("---------------------------------");
            String t1 = "Total Pesanan  : Rp" + df.format((long) totalKotor);
            bw.write(t1 + "\n"); System.out.println(t1);

            double pajak = totalKotor * 0.10;
            String t2 = "Pajak 10%      : Rp" + df.format((long) pajak);
            bw.write(t2 + "\n"); System.out.println(t2);

            int pelayanan = 20000;
            String t3 = "Biaya Pelayanan: Rp" + df.format(pelayanan);
            bw.write(t3 + "\n"); System.out.println(t3);

            double diskon = hitungDiskon(menuObj);
            if (diskon > 0) {
                String t4 = "Diskon         : -Rp" + df.format((long) diskon);
                bw.write(t4 + "\n"); System.out.println(t4);
            } else {
                bw.write("Diskon         : -Rp0\n");
                System.out.println("Diskon         : -Rp0");
            }

            double totalSebelum = totalKotor + pajak + pelayanan;
            String t5 = "Total Sebelum  : Rp" + df.format((long) totalSebelum);
            bw.write(t5 + "\n"); System.out.println(t5);

            double totalAkhir = totalSebelum - diskon;
            String t6 = "Total Akhir    : Rp" + df.format((long) totalAkhir);
            bw.write(t6 + "\n"); System.out.println(t6);

            bw.write("===== TERIMA KASIH =====\n");
            System.out.println("===== TERIMA KASIH =====");
            System.out.println("Struk tersimpan: " + filename);
        } catch (IOException e) {
            System.out.println("Gagal menyimpan struk: " + e.getMessage());
        }
    }

    public boolean isEmpty() { return lines.isEmpty(); }
}

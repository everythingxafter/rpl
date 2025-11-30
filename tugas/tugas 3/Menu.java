// Menu.java
import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class Menu {
    private ArrayList<MenuItem> items = new ArrayList<>();

    public void addItem(MenuItem m) { items.add(m); }
    public void removeItem(MenuItem m) { items.remove(m); }
    public List<MenuItem> getItems() { return items; }

    // menampilkan semua menu menggunakan polymorphism (tampilMenu)
    public void tampilkanSemua() {
        System.out.println("=== DAFTAR MENU ===");
        for (MenuItem m : items) {
            m.tampilMenu();
        }
    }

    // cari berdasarkan nama (case-insensitive), throw exception jika tidak ditemukan
    public MenuItem cariByName(String nama) throws Exception {
        for (MenuItem m : items) {
            if (m.getNama().equalsIgnoreCase(nama.trim()))
                return m;
        }
        throw new Exception("Menu '" + nama + "' tidak ditemukan.");
    }

    // cari index untuk manajemen (untuk penghapusan/ubah)
    public int indexByName(String nama) {
        for (int i = 0; i < items.size(); i++) {
            if (items.get(i).getNama().equalsIgnoreCase(nama.trim())) return i;
        }
        return -1;
    }

    // Simpan daftar menu ke file teks. Format per baris: setiap subclass punya toFileString()
    public void saveToFile(String filename) throws IOException {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(filename))) {
            for (MenuItem m : items) {
                bw.write(m.toFileString());
                bw.newLine();
            }
        }
    }

    // Load daftar menu dari file, mem-parsing tipe tiap baris
    public void loadFromFile(String filename) throws IOException {
        items.clear();
        File f = new File(filename);
        if (!f.exists()) return; // jika belum ada, biarkan kosong
        try (BufferedReader br = new BufferedReader(new FileReader(f))) {
            String line;
            while ((line = br.readLine()) != null) {
                // format: Type|...
                String[] parts = line.split("\\|");
                if (parts.length == 0) continue;
                String tipe = parts[0];
                try {
                    switch (tipe) {
                        case "Makanan":
                            // Makanan|nama|harga|jenisMakanan
                            items.add(new Makanan(parts[1], Double.parseDouble(parts[2]), parts[3]));
                            break;
                        case "Minuman":
                            items.add(new Minuman(parts[1], Double.parseDouble(parts[2]), parts[3]));
                            break;
                        case "Diskon":
                            // Diskon|nama|diskonRate|minTotal
                            items.add(new Diskon(parts[1], Double.parseDouble(parts[2]), Double.parseDouble(parts[3])));
                            break;
                        default:
                            // abaikan baris tidak dikenal
                            break;
                    }
                } catch (Exception e) {
                    // jika parsing error, lanjutkan baris berikutnya
                    System.out.println("Peringatan: baris file invalid -> " + line);
                }
            }
        }
    }
}

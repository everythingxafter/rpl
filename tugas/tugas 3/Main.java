// Main.java
import java.io.IOException;
import java.util.Scanner;

public class Main {
    static Scanner sc = new Scanner(System.in);
    static Menu menuObj = new Menu();

    // helper safe read int
    static int readInt(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                String s = sc.nextLine().trim();
                return Integer.parseInt(s);
            } catch (NumberFormatException e) {
                System.out.println("Input bukan angka. Coba lagi.");
            }
        }
    }

    public static void main(String[] args) {
        // load menu dari file jika ada
        try {
            menuObj.loadFromFile("menu.txt");
            System.out.println("Menu dimuat dari menu.txt (jika ada).");
        } catch (IOException e) {
            System.out.println("Gagal load menu: " + e.getMessage());
        }

        // jika menu kosong, isi default
        if (menuObj.getItems().isEmpty()) {
            // contoh item default
            menuObj.addItem(new Makanan("Nasi Goreng", 25000, "nasi"));
            menuObj.addItem(new Makanan("Mie Ayam", 20000, "mie"));
            menuObj.addItem(new Minuman("Es Teh", 8000, "non-kopi"));
            menuObj.addItem(new Minuman("Kopi Susu", 12000, "kopi"));
            // contoh diskon: 10% jika total >= 100000
            menuObj.addItem(new Diskon("Diskon 10% untuk total >= 100k", 0.10, 100000));
        }

        while (true) {
            System.out.println("\n==== SISTEM MANAJEMEN RESTORAN ====");
            System.out.println("1. Tampilkan Menu");
            System.out.println("2. Tambah Item Menu");
            System.out.println("3. Hapus Item Menu");
            System.out.println("4. Ambil Pesanan (Customer)");
            System.out.println("5. Simpan Menu ke File");
            System.out.println("6. Load Menu dari File");
            System.out.println("7. Keluar");
            int pilih = readInt("Pilih (1-7): ");

            switch (pilih) {
                case 1:
                    menuObj.tampilkanSemua();
                    break;
                case 2:
                    tambahItemInteractive();
                    break;
                case 3:
                    hapusItemInteractive();
                    break;
                case 4:
                    handleCustomerOrder();
                    break;
                case 5:
                    try {
                        menuObj.saveToFile("menu.txt");
                        System.out.println("Menu disimpan ke menu.txt");
                    } catch (IOException e) {
                        System.out.println("Gagal menyimpan menu: " + e.getMessage());
                    }
                    break;
                case 6:
                    try {
                        menuObj.loadFromFile("menu.txt");
                        System.out.println("Menu dimuat dari menu.txt");
                    } catch (IOException e) {
                        System.out.println("Gagal load menu: " + e.getMessage());
                    }
                    break;
                case 7:
                    System.out.println("Keluar. Sampai jumpa!");
                    return;
                default:
                    System.out.println("Pilihan tidak valid.");
            }
        }
    }

    static void tambahItemInteractive() {
        System.out.print("Tipe item (1=Makanan, 2=Minuman, 3=Diskon): ");
        String tipe = sc.nextLine().trim();
        try {
            if (tipe.equals("1")) {
                System.out.print("Nama makanan: ");
                String nama = sc.nextLine();
                double harga = Double.parseDouble(sc.nextLine());
                System.out.print("Jenis makanan (mis. 'nasi', 'mie'): ");
                String jenis = sc.nextLine();
                menuObj.addItem(new Makanan(nama, harga, jenis));
                System.out.println("Makanan ditambahkan.");
            } else if (tipe.equals("2")) {
                System.out.print("Nama minuman: ");
                String nama = sc.nextLine();
                double harga = Double.parseDouble(sc.nextLine());
                System.out.print("Jenis minuman (mis. 'kopi', 'non-kopi'): ");
                String jenis = sc.nextLine();
                menuObj.addItem(new Minuman(nama, harga, jenis));
                System.out.println("Minuman ditambahkan.");
            } else if (tipe.equals("3")) {
                System.out.print("Nama diskon (keterangan): ");
                String nama = sc.nextLine();
                System.out.print("Diskon rate (mis. 0.10 = 10%): ");
                double rate = Double.parseDouble(sc.nextLine());
                System.out.print("Syarat minimal total untuk diskon (angka): ");
                double min = Double.parseDouble(sc.nextLine());
                menuObj.addItem(new Diskon(nama, rate, min));
                System.out.println("Diskon ditambahkan.");
            } else {
                System.out.println("Tipe tidak valid.");
            }
        } catch (NumberFormatException ex) {
            System.out.println("Input angka tidak valid. Pembatalan penambahan.");
        }
    }

    static void hapusItemInteractive() {
        menuObj.tampilkanSemua();
        System.out.print("Masukkan nama item yang ingin dihapus: ");
        String nama = sc.nextLine();
        int idx = menuObj.indexByName(nama);
        if (idx == -1) {
            System.out.println("Item tidak ditemukan.");
            return;
        }
        System.out.print("Konfirmasi hapus? (Ya/Tidak): ");
        String k = sc.nextLine();
        if (k.equalsIgnoreCase("Ya")) {
            menuObj.removeItem(menuObj.getItems().get(idx));
            System.out.println("Item dihapus.");
        } else {
            System.out.println("Dibatalkan.");
        }
    }

    static void handleCustomerOrder() {
        Pesanan pesanan = new Pesanan();
        System.out.println("Masukkan pesanan. Ketik 'selesai' untuk menyelesaikan.");
        while (true) {
            System.out.print("Nama menu: ");
            String nama = sc.nextLine();
            if (nama.equalsIgnoreCase("selesai")) break;
            try {
                MenuItem mi = menuObj.cariByName(nama);
                int qty = readInt("Jumlah: ");
                pesanan.addItem(mi, qty);
                System.out.println("Ditambahkan: " + mi.getNama() + " x" + qty);
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
        if (pesanan.isEmpty()) {
            System.out.println("Tidak ada pesanan.");
            return;
        }
        // simpan struk ke file dengan nama timestamp sederhana
        String filename = "struk_" + System.currentTimeMillis() + ".txt";
        pesanan.simpanStrukDanCetak(filename, menuObj);
    }
}

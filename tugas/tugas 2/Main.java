import java.text.DecimalFormat;
import java.util.Scanner;

public class Main {

    // Maks capacity untuk array menu & pesanan
    static final int MAX_MENU = 100;
    static final int MAX_PESANAN = 500;

    // Data menu (array)
    static Menu[] menuList = new Menu[MAX_MENU];
    static int menuCount = 0;

    // Pesanan sementara (array)
    static String[] orderNames = new String[MAX_PESANAN];
    static int[] orderQty = new int[MAX_PESANAN];
    static int orderCount = 0;

    static Scanner sc = new Scanner(System.in);
    static DecimalFormat df = new DecimalFormat("#,###");

    public static void main(String[] args) {
        initDefaultMenu();
        mainMenu();
    }

    // Inisialisasi minimal 4 makanan & 4 minuman
    static void initDefaultMenu() {
        addMenuToArray(new Menu("Nasi Goreng", 25000, "makanan"));
        addMenuToArray(new Menu("Ayam Bakar", 30000, "makanan"));
        addMenuToArray(new Menu("Sate Ayam", 27000, "makanan"));
        addMenuToArray(new Menu("Mie Ayam", 20000, "makanan"));

        addMenuToArray(new Menu("Es Teh", 8000, "minuman"));
        addMenuToArray(new Menu("Jus Alpukat", 15000, "minuman"));
        addMenuToArray(new Menu("Kopi Susu", 12000, "minuman"));
        addMenuToArray(new Menu("Es Jeruk", 10000, "minuman"));
    }

    static void addMenuToArray(Menu m) {
        if (menuCount < MAX_MENU) {
            menuList[menuCount++] = m;
        } else {
            System.out.println("Kapasitas menu penuh!");
        }
    }

    // Menu utama
    static void mainMenu() {
        while (true) {
            System.out.println("\n=== APLIKASI RESTORAN ===");
            System.out.println("1. Pemesanan Pelanggan");
            System.out.println("2. Manajemen Menu (Pemilik)");
            System.out.println("3. Keluar");
            System.out.print("Pilih menu: ");
            String pilih = sc.nextLine().trim();

            switch (pilih) {
                case "1":
                    customerOrderMenu();
                    break;
                case "2":
                    ownerMenu();
                    break;
                case "3":
                    System.out.println("Terima kasih. Sampai jumpa!");
                    return;
                default:
                    System.out.println("Input tidak valid. Silakan pilih 1, 2, atau 3.");
            }
        }
    }

    // ----------------------------------------
    // MENU PELANGGAN: input pesanan sampai "selesai"
    // ----------------------------------------
    static void customerOrderMenu() {
        clearOrders();
        System.out.println("\n--- MENU PELANGGAN: Pesan makanan/minuman ---");
        while (true) {
            displayMenuGrouped();
            System.out.print("\nMasukkan nama menu (atau ketik 'selesai' untuk selesai): ");
            String nama = sc.nextLine().trim();
            if (nama.equalsIgnoreCase("selesai")) break;
            int idx = findMenuIndexByName(nama);
            if (idx == -1) {
                System.out.println("Menu tidak ditemukan. Silakan coba lagi.");
                continue;
            }
            int qty = readPositiveInt("Jumlah: ");
            // simpan pesanan (gabungkan jika nama sama sebelumnya)
            addOrder(menuList[idx].nama, qty);
            System.out.println("Ditambahkan: " + menuList[idx].nama + " x" + qty);
        }

        if (orderCount == 0) {
            System.out.println("Tidak ada pesanan. Kembali ke menu utama.");
            return;
        }

        // Proses pembayaran & cetak struk
        printReceipt();
    }

    static void clearOrders() {
        orderCount = 0;
    }

    static void addOrder(String name, int qty) {
        // jika sudah pernah pesan menu yang sama, cukup tambah qty
        for (int i = 0; i < orderCount; i++) {
            if (orderNames[i].equalsIgnoreCase(name)) {
                orderQty[i] += qty;
                return;
            }
        }
        // else tambah baru
        if (orderCount < MAX_PESANAN) {
            orderNames[orderCount] = name;
            orderQty[orderCount] = qty;
            orderCount++;
        } else {
            System.out.println("Pesanan penuh, tidak bisa menambah lagi.");
        }
    }

    // ----------------------------------------
    // MANAJEMEN MENU (pemilik): tambah, ubah, hapus
    // ----------------------------------------
    static void ownerMenu() {
        while (true) {
            System.out.println("\n--- MENU PEMILIK ---");
            System.out.println("1. Tambah Menu Baru");
            System.out.println("2. Ubah Harga Menu");
            System.out.println("3. Hapus Menu");
            System.out.println("4. Tampilkan Daftar Menu");
            System.out.println("5. Kembali");
            System.out.print("Pilih: ");
            String p = sc.nextLine().trim();
            switch (p) {
                case "1":
                    ownerAddMenu();
                    break;
                case "2":
                    ownerEditPrice();
                    break;
                case "3":
                    ownerDeleteMenu();
                    break;
                case "4":
                    displayMenuGrouped();
                    break;
                case "5":
                    return;
                default:
                    System.out.println("Pilihan tidak valid.");
            }
        }
    }

    static void ownerAddMenu() {
        System.out.println("\n-- Tambah Menu Baru (ketik 'done' pada nama untuk selesai menambah) --");
        while (true) {
            System.out.print("Nama menu: ");
            String nama = sc.nextLine().trim();
            if (nama.equalsIgnoreCase("done")) break;
            int harga = readPositiveInt("Harga: ");
            String kategori;
            while (true) {
                System.out.print("Kategori (makanan/minuman): ");
                kategori = sc.nextLine().trim().toLowerCase();
                if (kategori.equals("makanan") || kategori.equals("minuman")) break;
                System.out.println("Kategori tidak valid. Masukkan 'makanan' atau 'minuman'.");
            }
            addMenuToArray(new Menu(nama, harga, kategori));
            System.out.println("Menu \"" + nama + "\" berhasil ditambahkan.");
            System.out.print("Tambah menu lain? (ya/tidak): ");
            String lagi = sc.nextLine().trim();
            if (!lagi.equalsIgnoreCase("ya")) break;
        }
    }

    static void ownerEditPrice() {
        displayMenuIndexed();
        int nomor = readPositiveInt("Masukkan nomor menu yang ingin diubah (0 untuk batal): ");
        if (nomor == 0) {
            System.out.println("Dibatalkan.");
            return;
        }
        if (nomor < 1 || nomor > menuCount) {
            System.out.println("Nomor menu tidak valid.");
            return;
        }
        Menu m = menuList[nomor - 1];
        System.out.println("Anda memilih: " + m.nama + " (Rp" + df.format(m.harga) + ")");
        System.out.print("Yakin ubah harga? (Ya/Tidak): ");
        String kon = sc.nextLine().trim();
        if (!kon.equalsIgnoreCase("Ya")) {
            System.out.println("Perubahan dibatalkan.");
            return;
        }
        int hargaBaru = readPositiveInt("Masukkan harga baru: ");
        m.harga = hargaBaru;
        System.out.println("Harga berhasil diubah.");
    }

    static void ownerDeleteMenu() {
        displayMenuIndexed();
        int nomor = readPositiveInt("Masukkan nomor menu yang ingin dihapus (0 untuk batal): ");
        if (nomor == 0) {
            System.out.println("Dibatalkan.");
            return;
        }
        if (nomor < 1 || nomor > menuCount) {
            System.out.println("Nomor menu tidak valid.");
            return;
        }
        Menu m = menuList[nomor - 1];
        System.out.println("Anda memilih: " + m.nama + " (Rp" + df.format(m.harga) + ")");
        System.out.print("Yakin hapus menu ini? (Ya/Tidak): ");
        String kon = sc.nextLine().trim();
        if (!kon.equalsIgnoreCase("Ya")) {
            System.out.println("Penghapusan dibatalkan.");
            return;
        }
        // shift array left
        for (int i = nomor - 1; i < menuCount - 1; i++) {
            menuList[i] = menuList[i + 1];
        }
        menuList[menuCount - 1] = null;
        menuCount--;
        System.out.println("Menu berhasil dihapus.");
    }

    // ----------------------------------------
    // BANTUAN: tampilkan menu
    // ----------------------------------------
    static void displayMenuGrouped() {
        System.out.println("\n--- DAFTAR MENU ---");
        System.out.println("MAKANAN:");
        for (int i = 0; i < menuCount; i++) {
            if (menuList[i].kategori.equals("makanan")) {
                System.out.println(" - " + menuList[i].nama + " @ Rp" + df.format(menuList[i].harga));
            }
        }
        System.out.println("\nMINUMAN:");
        for (int i = 0; i < menuCount; i++) {
            if (menuList[i].kategori.equals("minuman")) {
                System.out.println(" - " + menuList[i].nama + " @ Rp" + df.format(menuList[i].harga));
            }
        }
    }

    static void displayMenuIndexed() {
        System.out.println("\n--- DAFTAR MENU (nomor) ---");
        for (int i = 0; i < menuCount; i++) {
            System.out.println((i + 1) + ". " + menuList[i].nama + " (" + menuList[i].kategori + ") - Rp" + df.format(menuList[i].harga));
        }
    }

    // ----------------------------------------
    // Cari menu by name (case-insensitive)
    // ----------------------------------------
    static int findMenuIndexByName(String name) {
        for (int i = 0; i < menuCount; i++) {
            if (menuList[i].nama.equalsIgnoreCase(name.trim())) return i;
        }
        return -1;
    }

    // ----------------------------------------
    // Cetak struk & perhitungan
    // ----------------------------------------
    static void printReceipt() {
        System.out.println("\n========== STRUK PEMBAYARAN ==========");
        int totalPesanan = 0;
        boolean adaMinuman = false;
        int minumanTermurahHarga = Integer.MAX_VALUE;
        String minumanTermurahNama = "";

        // Cetak detail per item
        for (int i = 0; i < orderCount; i++) {
            String name = orderNames[i];
            int qty = orderQty[i];
            int idx = findMenuIndexByName(name);
            if (idx == -1) {
                // skip (seharusnya tidak terjadi karena validasi saat input)
                continue;
            }
            Menu m = menuList[idx];
            int sub = m.harga * qty;
            totalPesanan += sub;
            System.out.printf("%-18s x%-3d @%7s = Rp%7s%n",
                    padRight(m.nama, 18),
                    qty,
                    df.format(m.harga),
                    df.format(sub)
            );
            if (m.kategori.equals("minuman")) {
                adaMinuman = true;
                if (m.harga < minumanTermurahHarga) {
                    minumanTermurahHarga = m.harga;
                    minumanTermurahNama = m.nama;
                }
            }
        }

        System.out.println("--------------------------------------");
        System.out.println("Total Pesanan       : Rp" + df.format(totalPesanan));

        double pajak = totalPesanan * 0.10;
        System.out.println("Pajak 10%           : Rp" + df.format((long)pajak));

        int biayaPelayanan = 20000;
        System.out.println("Biaya Pelayanan     : Rp" + df.format(biayaPelayanan));

        double diskon10 = 0;
        int promoB1G1 = 0;

        // aturan diskon/promo
        if (totalPesanan > 100000) {
            diskon10 = totalPesanan * 0.10;
            System.out.println("Diskon 10%          : -Rp" + df.format((long)diskon10));
        } else if (totalPesanan > 50000 && adaMinuman) {
            // promo beli 1 gratis 1 -> potong 1 unit minuman termurah
            promoB1G1 = minumanTermurahHarga;
            System.out.println("Promo Beli1Gratis1  : -Rp" + df.format(promoB1G1) + " (" + minumanTermurahNama + ")");
        }

        double totalSebelumDiskon = totalPesanan + pajak + biayaPelayanan;
        System.out.println("--------------------------------------");
        System.out.println("Total Sebelum Diskon: Rp" + df.format((long)totalSebelumDiskon));

        double totalAkhir = totalSebelumDiskon - diskon10 - promoB1G1;
        System.out.println("--------------------------------------");
        System.out.println("Total Akhir         : Rp" + df.format((long)totalAkhir));
        System.out.println("======================================");
        System.out.println("Terima kasih, selamat menikmati!");
    }


    static int readPositiveInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = sc.nextLine().trim();
            try {
                int v = Integer.parseInt(line);
                if (v <= 0) {
                    System.out.println("Masukkan angka positif lebih dari 0.");
                    continue;
                }
                return v;
            } catch (NumberFormatException e) {
                System.out.println("Input tidak valid. Masukkan angka.");
            }
        }
    }


    static String padRight(String s, int n) {
        if (s.length() >= n) return s.substring(0, n);
        StringBuilder sb = new StringBuilder(s);
        while (sb.length() < n) sb.append(' ');
        return sb.toString();
    }
}

import java.util.Scanner;

public class Main {

    // Data Menu
    static Menu[] daftarMenu = {
        new Menu("Nasi Goreng", 25000, "makanan"),
        new Menu("Ayam Bakar", 30000, "makanan"),
        new Menu("Sate Ayam", 27000, "makanan"),
        new Menu("Mie Ayam", 20000, "makanan"),

        new Menu("Es Teh", 8000, "minuman"),
        new Menu("Jus Alpukat", 15000, "minuman"),
        new Menu("Kopi Susu", 12000, "minuman"),
        new Menu("Es Jeruk", 10000, "minuman")
    };

    static void tampilkanMenu() {
        System.out.println("=== MENU MAKANAN ===");
        System.out.println(daftarMenu[0].nama + " - Rp" + daftarMenu[0].harga);
        System.out.println(daftarMenu[1].nama + " - Rp" + daftarMenu[1].harga);
        System.out.println(daftarMenu[2].nama + " - Rp" + daftarMenu[2].harga);
        System.out.println(daftarMenu[3].nama + " - Rp" + daftarMenu[3].harga);

        System.out.println("\n=== MENU MINUMAN ===");
        System.out.println(daftarMenu[4].nama + " - Rp" + daftarMenu[4].harga);
        System.out.println(daftarMenu[5].nama + " - Rp" + daftarMenu[5].harga);
        System.out.println(daftarMenu[6].nama + " - Rp" + daftarMenu[6].harga);
        System.out.println(daftarMenu[7].nama + " - Rp" + daftarMenu[7].harga);
    }

    static Menu cariMenu(String nama) {
        for (int i = 0; i < daftarMenu.length; i++) {
            if (nama.equalsIgnoreCase(daftarMenu[i].nama))
                return daftarMenu[i];
        }
        return null;
    }

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        tampilkanMenu();

        System.out.println("\n=== PEMESANAN (maks 4 menu) ===");

        Menu[] pesanan = new Menu[4];
        int[] jumlah = new int[4];

        // Tidak memakai loop (sesuai instruksi tugas)
        System.out.print("Pesanan 1: ");
        String[] s1 = input.nextLine().split(" = ");
        pesanan[0] = cariMenu(s1[0]);
        jumlah[0] = Integer.parseInt(s1[1]);

        System.out.print("Pesanan 2: ");
        String[] s2 = input.nextLine().split(" = ");
        pesanan[1] = cariMenu(s2[0]);
        jumlah[1] = Integer.parseInt(s2[1]);

        System.out.print("Pesanan 3: ");
        String[] s3 = input.nextLine().split(" = ");
        pesanan[2] = cariMenu(s3[0]);
        jumlah[2] = Integer.parseInt(s3[1]);

        System.out.print("Pesanan 4: ");
        String[] s4 = input.nextLine().split(" = ");
        pesanan[3] = cariMenu(s4[0]);
        jumlah[3] = Integer.parseInt(s4[1]);


        // ==========================
        // HITUNG TOTAL
        // ==========================
        int total = 0;
        if (pesanan[0] != null) total += pesanan[0].harga * jumlah[0];
        if (pesanan[1] != null) total += pesanan[1].harga * jumlah[1];
        if (pesanan[2] != null) total += pesanan[2].harga * jumlah[2];
        if (pesanan[3] != null) total += pesanan[3].harga * jumlah[3];

        double pajak = total * 0.10;
        int biayaPelayanan = 20000;

        double diskon = 0;
        boolean promoMinuman = false;

        if (total > 100000) {
            diskon = total * 0.10;
        } else if (total > 50000) {
            promoMinuman = true;
        }

        double totalSebelumDiskon = total + pajak + biayaPelayanan;
        double totalAkhir = totalSebelumDiskon - diskon;


        // ==========================
        // CETAK STRUK
        // ==========================

        System.out.println("\n=========== STRUK PEMBAYARAN ===========");

        if (pesanan[0] != null)
            System.out.println(pesanan[0].nama + " x" + jumlah[0] + " = Rp" + (pesanan[0].harga * jumlah[0]));
        if (pesanan[1] != null)
            System.out.println(pesanan[1].nama + " x" + jumlah[1] + " = Rp" + (pesanan[1].harga * jumlah[1]));
        if (pesanan[2] != null)
            System.out.println(pesanan[2].nama + " x" + jumlah[2] + " = Rp" + (pesanan[2].harga * jumlah[2]));
        if (pesanan[3] != null)
            System.out.println(pesanan[3].nama + " x" + jumlah[3] + " = Rp" + (pesanan[3].harga * jumlah[3]));

        System.out.println("----------------------------------------");
        System.out.println("Total Pesanan       : Rp" + total);
        System.out.println("Pajak 10%           : Rp" + pajak);
        System.out.println("Biaya Pelayanan     : Rp" + biayaPelayanan);

        if (diskon > 0)
            System.out.println("Diskon 10%          : -Rp" + diskon);
        if (promoMinuman)
            System.out.println("Bonus Promo         : 1 Minuman Gratis");

        System.out.println("----------------------------------------");
        System.out.println("Total               : Rp" + totalSebelumDiskon);
        System.out.println("Total Akhir         : Rp" + totalAkhir);
        
        input.close();
    }
}

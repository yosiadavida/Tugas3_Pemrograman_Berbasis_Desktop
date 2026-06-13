
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Menu menuRestoran = new Menu();
        Pesanan pesananBaru = new Pesanan();
        String fileMenu = "menu.txt";
        String fileStruk = "struk.txt";

        menuRestoran.muatDariFile(fileMenu);

        try (Scanner input = new Scanner(System.in)) {
            int pilihan;
            do {
                System.out.println("\n=== MENU UTAMA MANAJEMEN RESTORAN ===");
                System.out.println("1. Tambah Item Baru ke Menu (Makanan/Minuman/Diskon)");
                System.out.println("2. Tampilkan Menu Restoran");
                System.out.println("3. Terima Pesanan dari Pelanggan dan Mencatatnya");
                System.out.println("4. Hitung Total Biaya Pesanan (Kalkulasi Sementara)");
                System.out.println("5. Menampilkan & Simpan Struk Pesanan Pelanggan");
                System.out.println("6. Keluar dari Program");
                System.out.print("Pilih opsi (1-6): ");

                pilihan = input.nextInt();
                input.nextLine();

                switch (pilihan) {
                    case 1 -> {
                        System.out.println("\n--- TAMBAH ITEM MENU BARU ---");
                        System.out.print("Pilih Kategori Item (1.Makanan / 2.Minuman / 3.Diskon): ");
                        int jenis = input.nextInt();
                        input.nextLine();
                        System.out.print("Masukkan Nama Item / Kode Promo: ");
                        String nama = input.nextLine();

                        switch (jenis) {
                            case 1 -> {
                                System.out.print("Masukkan Harga: Rp");
                                double hg = input.nextDouble();
                                input.nextLine();
                                System.out.print("Masukkan Sifat (Kuah/Kering): ");
                                String sf = input.nextLine();
                                menuRestoran.tambahItem(new Makanan(nama, hg, sf));
                                System.out.println("Makanan '" + nama + "' berhasil didaftarkan.");
                            }
                            case 2 -> {
                                System.out.print("Masukkan Harga: Rp");
                                double hg = input.nextDouble();
                                input.nextLine();
                                System.out.print("Masukkan Suhu (Panas/Dingin): ");
                                String sh = input.nextLine();
                                menuRestoran.tambahItem(new Minuman(nama, hg, sh));
                                System.out.println("Minuman '" + nama + "' berhasil didaftarkan.");
                            }
                            case 3 -> {
                                System.out.print("Masukkan Aturan Diskon Secara Manual: ");
                                String aturanManual = input.nextLine();
                                menuRestoran.tambahItem(new Diskon(nama, aturanManual));
                                System.out.println("Promo '" + nama + "' dengan aturan manual berhasil didaftarkan.");
                            }
                            default ->
                                System.out.println("Jenis tidak valid! Gagal menambahkan item.");
                        }
                    }
                    case 2 -> {
                        System.out.println("\n--- DAFTAR MENU RESTORAN ---");
                        menuRestoran.tampilkanMenu();
                    }
                    case 3 -> {
                        System.out.println("\n--- TERIMA & CATAT PESANAN ---");
                        menuRestoran.tampilkanMenu();
                        while (true) {
                            System.out.print("Ketik nama menu/voucher diskon (Ketik 'Selesai' untuk menyudahi): ");
                            String itemPesan = input.nextLine();
                            if (itemPesan.equalsIgnoreCase("Selesai")) {
                                break;
                            }

                            try {
                                MenuItem item = menuRestoran.cariItem(itemPesan);
                                pesananBaru.tambahKeKeranjang(item);
                                System.out.println("'" + item.getNama() + "' dimasukkan ke daftar pesanan.");
                            } catch (ItemNotFoundException e) {
                                System.out.println(e.getMessage());
                            }
                        }
                    }
                    case 4 -> {
                        System.out.println("\n--- HITUNG TOTAL BIAYA PESANAN ---");
                        pesananBaru.cetakStruk(fileStruk);
                    }
                    case 5 -> {
                        System.out.println("\n--- CETAK STRUK PESANAN PELANGGAN ---");
                        pesananBaru.cetakStruk(fileStruk);
                        pesananBaru.kosongkanKeranjang();
                        System.out.println("\n[Sistem] Transaksi selesai. Keranjang dikosongkan.");
                    }
                    case 6 -> {
                        menuRestoran.simpanKeFile(fileMenu);
                        System.out.println("Seluruh data menu berhasil diperbarui. Keluar dari program...");
                    }
                    default ->
                        System.out.println("Pilihan salah! Sila masukkan angka antara 1 sampai 6.");
                }
            } while (pilihan != 6);
        }
    }
}

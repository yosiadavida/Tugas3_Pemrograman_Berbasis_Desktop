
import java.io.*;
import java.util.ArrayList;

public class Pesanan {

    private ArrayList<MenuItem> keranjang = new ArrayList<>();

    public void tambahKeKeranjang(MenuItem item) {
        if (item != null) {
            keranjang.add(item);
        }
    }

    public void kosongkanKeranjang() {
        keranjang.clear();
    }

    public void cetakStruk(String namaFileStruk) {
        if (keranjang.isEmpty()) {
            System.out.println("Keranjang belanja masih kosong! Belum ada pesanan dicatat.");
            return;
        }

        int total = 0;
        int minHargaMinuman = Integer.MAX_VALUE;
        ArrayList<Diskon> voucherDiterapkan = new ArrayList<>();

        StringBuilder isiStruk = new StringBuilder();
        isiStruk.append("\n==================================\n");
        isiStruk.append("          STRUK BELANJA           \n");
        isiStruk.append("==================================\n");

        for (MenuItem item : keranjang) {
            if (item == null) {
                continue;
            }

            if (item instanceof Diskon) {
                voucherDiterapkan.add((Diskon) item);
            } else {
                total += (int) item.getHarga();
                isiStruk.append(String.format("%-20s Rp%,10d\n", item.getNama(), (int) item.getHarga()));

                if (item instanceof Minuman) {
                    if ((int) item.getHarga() < minHargaMinuman) {
                        minHargaMinuman = (int) item.getHarga();
                    }
                }
            }
        }

        int diskon = 0;
        int promoB1G1 = 0;

        for (Diskon d : voucherDiterapkan) {
            String aturanLower = d.getTeksAturan().toLowerCase();

            if (aturanLower.contains("10%") || aturanLower.contains("10 persen")) {
                if (total > 100000) {
                    diskon = (int) (total * 0.10);
                }
            }

            if (aturanLower.contains("beli satu gratis satu") || aturanLower.contains("b1g1") || aturanLower.contains("gratis")) {
                if (total > 50000 && minHargaMinuman != Integer.MAX_VALUE) {
                    promoB1G1 = minHargaMinuman;
                }
            }
        }

        int totalPotongan = diskon + promoB1G1;
        int totalBayar = total - totalPotongan;

        isiStruk.append("----------------------------------\n");
        isiStruk.append(String.format("Subtotal:            Rp%,10d\n", total));

        for (Diskon d : voucherDiterapkan) {
            String aturanLower = d.getTeksAturan().toLowerCase();
            if (aturanLower.contains("10%")) {
                if (diskon > 0) {
                    isiStruk.append(String.format("Diskon 10%% Terpenuhi: -Rp%,10d\n", diskon));
                } else {
                    isiStruk.append("Diskon 10%: Tidak memenuhi syarat (> Rp100.000)\n");
                }
            }
            if (aturanLower.contains("beli satu gratis satu") || aturanLower.contains("b1g1") || aturanLower.contains("gratis")) {
                if (promoB1G1 > 0) {
                    isiStruk.append(String.format("Promo B1G1 Terpenuhi: -Rp%,10d\n", promoB1G1));
                } else {
                    isiStruk.append("Promo B1G1: Tidak memenuhi syarat (> Rp50.000 / tanpa Minuman)\n");
                }
            }
        }

        isiStruk.append("----------------------------------\n");
        isiStruk.append(String.format("TOTAL POTONGAN:     -Rp%,10d\n", totalPotongan));
        isiStruk.append(String.format("TOTAL BAYAR:         Rp%,10d\n", totalBayar));
        isiStruk.append("==================================\n");

        System.out.print(isiStruk);

        try (PrintWriter writer = new PrintWriter(new FileWriter(namaFileStruk))) {
            writer.print(isiStruk);
        } catch (IOException e) {
            System.out.println("Gagal mengekspor file struk: " + e.getMessage());
        }
    }
}

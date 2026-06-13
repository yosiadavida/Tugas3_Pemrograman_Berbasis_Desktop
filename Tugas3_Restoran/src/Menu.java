
import java.io.*;
import java.util.ArrayList;

public class Menu {

    private ArrayList<MenuItem> daftarMenu = new ArrayList<>();

    public ArrayList<MenuItem> getDaftarMenu() {
        return daftarMenu;
    }

    public void tambahItem(MenuItem item) {
        daftarMenu.add(item);
    }

    public void tampilkanMenu() {
        if (daftarMenu.isEmpty()) {
            System.out.println("Menu belum tersedia.");
            return;
        }
        for (MenuItem item : daftarMenu) {
            item.tampilMenu();
        }
    }

    public MenuItem cariItem(String nama) throws ItemNotFoundException {
        for (MenuItem item : daftarMenu) {
            if (item.getNama().equalsIgnoreCase(nama)) {
                return item;
            }
        }
        throw new ItemNotFoundException("Peringatan: '" + nama + "' tidak terdaftar di menu!");
    }

    public void simpanKeFile(String namaFile) {
        try (PrintWriter writer = new PrintWriter(new FileWriter(namaFile))) {
            for (MenuItem item : daftarMenu) {
                if (item instanceof Makanan m) {
                    writer.println("MAKANAN;" + m.getNama() + ";" + m.getHarga() + ";" + m.getJenisMakanan());
                } else if (item instanceof Minuman m) {
                    writer.println("MINUMAN;" + m.getNama() + ";" + m.getHarga() + ";" + m.getJenisMinuman());
                } else if (item instanceof Diskon d) {
                    writer.println("DISKON;" + d.getNama() + ";" + d.getTeksAturan());
                }
            }
        } catch (IOException e) {
            System.out.println("Gagal menyimpan file menu: " + e.getMessage());
        }
    }

    public void muatDariFile(String namaFile) {
        File file = new File(namaFile);
        if (!file.exists()) {
            return;
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String baris;
            while ((baris = reader.readLine()) != null) {
                String[] data = baris.split(";");
                if (data.length < 3) {
                    continue;
                }

                String tipe = data;
                String nama = data;

                switch (tipe) {
                    case "MAKANAN" ->
                        daftarMenu.add(new Makanan(nama, Double.parseDouble(data), data));
                    case "MINUMAN" ->
                        daftarMenu.add(new Minuman(nama, Double.parseDouble(data), data));
                    case "DISKON" -> {
                        StringBuilder sb = new StringBuilder();
                        for (int i = 2; i < data.length; i++) {
                            sb.append(data[i]).append(i == data.length - 1 ? "" : ";");
                        }
                        daftarMenu.add(new Diskon(nama, sb.toString()));
                    }
                }
            }
        } catch (IOException e) {
            System.out.println("Gagal memuat file menu: " + e.getMessage());
        }
    }
}

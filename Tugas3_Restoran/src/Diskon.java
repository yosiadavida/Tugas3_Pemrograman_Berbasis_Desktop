
public class Diskon extends MenuItem {

    private String teksAturan;

    public Diskon(String nama, String teksAturan) {
        super(nama, 0, "Diskon");
        this.teksAturan = teksAturan;
    }

    public String getTeksAturan() {
        return teksAturan;
    }

    @Override
    public void tampilMenu() {
        System.out.printf("[Diskon]  %-15s - Aturan: %s\n", getNama(), teksAturan);
    }
}

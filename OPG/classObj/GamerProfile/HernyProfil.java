package GamerProfile;

public class HernyProfil {
    private String prezyvka;
    private int uroven;
    private int skore;

    public HernyProfil(String prezyvka, int uroven, int skore) {
        this.prezyvka = prezyvka;
        this.uroven = uroven;
        this.skore = skore;
    }

    public HernyProfil(HernyProfil iny) {
        this.prezyvka = iny.prezyvka;
        this.uroven = iny.uroven;
        this.skore = iny.skore;
    }

    public String getPrezyvka() {
        return this.prezyvka;
    }

    public int getUroven() {
        return this.uroven;
    }

    public int getSkore() {
        return this.skore;
    }

    public void setPrezyvka(String p) {
        this.prezyvka = p;
    }

    public void setUroven(int u) {
        if (u >= 1) {
            this.uroven = u;
        }
    }

    public void setSkore(int s) {
        if (s >= this.skore) {
            this.skore = s;
        }
    }

    public void zobrazProfil() {
        System.out.println("Prezyvka: " + this.prezyvka);
        System.out.println("Uroven: " + this.uroven);
        System.out.println("Skore: " + this.skore);
    }
}

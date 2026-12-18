package ChemicalPlant;

public class PriemyselnySenzor {
    private int idSenzora;
    private float nameranyTlak;
    private float Teplota;

    public PriemyselnySenzor() {
        idSenzora = 1;
        nameranyTlak = 58;
        Teplota = 50;
    }

    public void setNameranyTlak(float tlak) {
        if (!(tlak >= 0 && tlak <= 100)) {
            System.out.println("Upozornenie! tlak musi byt v rozsahu 0 az 100.");
            return;
        }
        nameranyTlak = tlak;
    }

    public void setNameranaTeplota(float teplota) {
        if (!(teplota >= -40 && teplota <= 150)) {
            System.out.println("Upozornenie! teplota musi byt v rozsahu -40 az 150.");
            return;
        }
        Teplota = teplota;
    }

    public void spracujMeranie() {
        System.out.println("Senzor: " + idSenzora);
        System.out.println("Namerany tlak: " + nameranyTlak);
        System.out.println("Namerana teplota: " + Teplota);
    }
}

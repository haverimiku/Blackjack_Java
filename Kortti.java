public class Kortti {
    private String maa;
    private int arvo;

    public Kortti (String maa, int arvo) {
        this.maa = maa;
        this.arvo = arvo;
    }

    public String getMaa() {
        return maa;
    }

    public int getArvo() {
        return arvo;
    }

    public int getKortinArvo() {
        if (arvo >= 2 && arvo <= 10) {
            return arvo;
        } else if (arvo >= 11 && arvo <= 13) {
            return 10; // Kuvakortit (J, Q, K) ovat arvoltaan 10
        } else if (arvo == 1) {
            return 11; // Ässä on aluksi arvoltaan 11
        } else {
            throw new IllegalArgumentException("Virheellinen kortin arvo: " + arvo);
        }
    }

    @Override 
    public String toString() {
        // käsittele kuvakortit
        return maa + " " + arvo;
    }
}

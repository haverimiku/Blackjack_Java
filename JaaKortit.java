import java.util.ArrayList;

public class JaaKortit {
    public static ArrayList<Kortti> jaakortit(KorttiPakka pakka, ArrayList<Kortti> kasi) {
        kasi = pakka.jaa(2);
        return kasi;
        }

    public static ArrayList<Kortti> jaakortti(KorttiPakka pakka, ArrayList<Kortti> kasi) {
        kasi = pakka.jaa(1);
        return kasi;
        }
    }

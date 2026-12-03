import java.util.ArrayList;
import java.util.Collections;

public class KorttiPakka {
    
    private ArrayList<Kortti> pakka = new ArrayList<Kortti>();

    public KorttiPakka() {

    }

    public void teePakka() {

        String[] maat = {"Hertta", "Ruutu", "Risti", "Pata"};

        for (int i = 0; i < maat.length; i++) {
            for (int j = 1; j <= 13; j++) {
                Kortti k = new Kortti(maat[i], j);
                this.pakka.add(k);
            }
        }
    }

    public void sekoita() {
        Collections.shuffle(this.pakka);
    }

    public ArrayList<Kortti> jaa(int n) {
        ArrayList<Kortti> kasi = new ArrayList<>(this.pakka.subList(0, n));

        this.pakka.removeAll(kasi);

        return kasi;
    }

    @Override 
    public String toString() {
        StringBuilder sb = new StringBuilder();

        for (Kortti k : this.pakka) {
            sb.append(k.toString() + "\n");
        }

        return sb.toString();
    }
}

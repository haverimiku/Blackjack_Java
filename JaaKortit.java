import java.util.ArrayList;

public class JaaKortit {
    public static void main(String[] args) {
        KorttiPakka pakka = new KorttiPakka();
        pakka.teePakka();
        pakka.sekoita();

        ArrayList<Kortti> DealerKasi = pakka.jaa(2);
        ArrayList<Kortti> PlayerKasi = pakka.jaa(2);

        System.out.println("Jakajan käsi 1:");
        for (Kortti k : DealerKasi) {
            System.out.println(k.toString());
        }
        
        System.out.println("Pelaajan käsi 2:");
        for (Kortti k : PlayerKasi) {
            System.out.println(k.toString());
        }
    }
}

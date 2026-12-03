import java.util.*;

public class Blackjack {
    public static void main(String[] args) {
        KorttiPakka pakka = new KorttiPakka();
        pakka.sekoita();

        ArrayList<Kortti> DealerKasi = JaaKortit.jaakortit(pakka, new ArrayList<Kortti>());
        ArrayList<Kortti> PlayerKasi = JaaKortit.jaakortit(pakka, new ArrayList<Kortti>());
        System.out.println("Jakajan käsi:");
        for (Kortti k : DealerKasi) {
            System.out.println(k.toString());
        }
        System.out.println("Pelaajan käsi:");
        for (Kortti k : PlayerKasi) {
            System.out.println(k.toString());
        }
    }
}

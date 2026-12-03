import java.util.ArrayList;

public class Compare {
    public static int laskeSumma(ArrayList<Kortti> kasi) {
        int summa = 0;
        int assat = 0;

        for (Kortti k : kasi) {
            summa += k.getKortinArvo();
            if (k.getArvo() == 1) {
                assat++;
            }
        }

        // Ässä lasketaan 1:ksi 11:n sijaan, jos summa menisi yli 21
        while (summa > 21 && assat > 0) {
            summa -= 10;
            assat--;
        }

        return summa;
    }

    public static String vertaaKasi(ArrayList<Kortti> DealerKasi, ArrayList<Kortti> PlayerKasi) {
        int dealerSumma = laskeSumma(DealerKasi);
        int playerSumma = laskeSumma(PlayerKasi);

        if (playerSumma > 21) {
            return "Pelaaja hävisi! Yhteisarvo ylitti 21.";
        } else if (dealerSumma > 21) {
            return "Jakaja hävisi! Yhteisarvo ylitti 21.";
        } else if (playerSumma > dealerSumma) {
            return "Pelaaja voitti! Pelaajan yhteisarvo on suurempi.";
        } else if (dealerSumma > playerSumma) {
            return "Jakaja voitti! Jakajan yhteisarvo on suurempi.";
        } else {
            return "Tasapeli!";
        }
    }
}
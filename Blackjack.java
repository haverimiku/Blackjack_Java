import java.util.*;

public class Blackjack {
    public static void main(String[] args) {
        KorttiPakka pakka = new KorttiPakka();
        pakka.sekoita();

        System.out.println("Jakaja jää 17 tai korkeampi");

        ArrayList<Kortti> DealerKasi = JaaKortit.jaakortti(pakka, new ArrayList<Kortti>());
        ArrayList<Kortti> PlayerKasi = JaaKortit.jaakortit(pakka, new ArrayList<Kortti>());
        System.out.println("Jakajan käsi:");
        System.out.print(DealerKasi.get(0).toString());
        System.out.println("  ???");
        System.out.println("Yhteisarvo: " + Compare.laskeSumma(DealerKasi));

        System.out.println("Pelaajan käsi:  ");
        for (Kortti k : PlayerKasi) {
            System.out.print(k.toString() + "  ");
        }
        System.out.println();
        System.out.println("Yhteisarvo: " + Compare.laskeSumma(PlayerKasi));

        while (true) {
            Scanner scanner = new Scanner(System.in);
            System.out.print("Haluatko nostaa kortin? (k/e): ");
            String vastaus = scanner.nextLine();

            if (vastaus.equalsIgnoreCase("k")) {
                PlayerKasi.addAll(JaaKortit.jaakortti(pakka, PlayerKasi));
                System.out.println("Pelaajan käsi:");
                for (Kortti k : PlayerKasi) {
                    System.out.println(k.toString());
                }
                System.out.println("Yhteisarvo: " + Compare.laskeSumma(PlayerKasi));
                if (Compare.laskeSumma(PlayerKasi) > 21) {
                    System.out.println("Yhteisarvo: " + Compare.laskeSumma(PlayerKasi));
                    scanner.close();
                    break;
                }
                else if (Compare.laskeSumma(PlayerKasi) == 21) {
                    System.out.println("Yhteisarvo: " + Compare.laskeSumma(PlayerKasi));
                    scanner.close();
                    break;
                }
            } else if (vastaus.equalsIgnoreCase("e")) {
                scanner.close();
                break;
            } else {
                System.out.println("Virheellinen syöte. Yritä uudelleen.");
            }
        }
        System.out.println("Jakajan käsi:");
        DealerKasi.addAll(JaaKortit.jaakortti(pakka, DealerKasi));
        for (Kortti k : DealerKasi) {
            System.out.println(k.toString());
        }
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        while (Compare.laskeSumma(DealerKasi) < 17) {
            DealerKasi.addAll(JaaKortit.jaakortti(pakka, DealerKasi));
            System.out.println("Jakajan käsi:");
            for (Kortti k : DealerKasi) {
                System.out.println(k.toString());
            }
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }

        System.out.println("Yhteisarvo: " + Compare.laskeSumma(DealerKasi));
        System.out.println(Compare.vertaaKasi(DealerKasi, PlayerKasi));
    }
}

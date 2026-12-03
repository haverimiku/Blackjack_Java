import java.awt.*;
import java.awt.geom.RoundRectangle2D;
import java.util.ArrayList;
import javax.swing.*;

/**
 * Graafinen käyttöliittymä Blackjack-peliin.
 * Käyttää olemassa olevia luokkia: KorttiPakka, JaaKortit, Compare ja Kortti.
 */
public class BlackjackGUI extends JFrame {

    private static final Color POYTA = new Color(22, 100, 52);
    private static final Color POYTA_TUMMA = new Color(12, 70, 35);
    private static final int KORTTI_L = 90;
    private static final int KORTTI_K = 130;

    private KorttiPakka pakka;
    private ArrayList<Kortti> jakajanKasi;
    private ArrayList<Kortti> pelaajanKasi;
    private boolean jakajaPiilossa;
    private boolean peliKaynnissa;

    private int voitot = 0;
    private int haviot = 0;
    private int tasapelit = 0;

    private final KasiPaneeli jakajaPaneeli = new KasiPaneeli();
    private final KasiPaneeli pelaajaPaneeli = new KasiPaneeli();
    private final JLabel jakajaSumma = luoOtsikko("");
    private final JLabel pelaajaSumma = luoOtsikko("");
    private final JLabel viesti = new JLabel(" ", SwingConstants.CENTER);
    private final JLabel tilasto = new JLabel(" ", SwingConstants.CENTER);
    private final JButton nostaNappi = new JButton("Nosta kortti");
    private final JButton jaaNappi = new JButton("Jää");
    private final JButton uusiNappi = new JButton("Uusi peli");

    public BlackjackGUI() {
        super("Blackjack");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JPanel sisalto = new JPanel(new BorderLayout(0, 10));
        sisalto.setBackground(POYTA);
        sisalto.setBorder(BorderFactory.createEmptyBorder(15, 20, 15, 20));

        JLabel ohje = luoOtsikko("Jakaja jää 17 tai korkeampi");
        ohje.setFont(ohje.getFont().deriveFont(Font.ITALIC, 14f));
        ohje.setHorizontalAlignment(SwingConstants.CENTER);

        JPanel keski = new JPanel(new GridLayout(2, 1, 0, 15));
        keski.setOpaque(false);
        keski.add(luoKasiAlue("Jakajan käsi", jakajaSumma, jakajaPaneeli));
        keski.add(luoKasiAlue("Pelaajan käsi", pelaajaSumma, pelaajaPaneeli));

        viesti.setForeground(Color.WHITE);
        viesti.setFont(new Font("SansSerif", Font.BOLD, 20));
        tilasto.setForeground(new Color(220, 220, 220));
        tilasto.setFont(new Font("SansSerif", Font.PLAIN, 13));

        JPanel napit = new JPanel(new FlowLayout(FlowLayout.CENTER, 12, 0));
        napit.setOpaque(false);
        for (JButton b : new JButton[] { nostaNappi, jaaNappi, uusiNappi }) {
            b.setFont(new Font("SansSerif", Font.BOLD, 15));
            b.setFocusPainted(false);
            b.setPreferredSize(new Dimension(150, 40));
            napit.add(b);
        }

        JPanel ala = new JPanel(new GridLayout(3, 1, 0, 6));
        ala.setOpaque(false);
        ala.add(viesti);
        ala.add(napit);
        ala.add(tilasto);

        sisalto.add(ohje, BorderLayout.NORTH);
        sisalto.add(keski, BorderLayout.CENTER);
        sisalto.add(ala, BorderLayout.SOUTH);
        setContentPane(sisalto);

        nostaNappi.addActionListener(e -> nosta());
        jaaNappi.addActionListener(e -> jaa());
        uusiNappi.addActionListener(e -> uusiPeli());

        setSize(760, 620);
        setMinimumSize(new Dimension(560, 520));
        setLocationRelativeTo(null);
        uusiPeli();
    }

    private static JLabel luoOtsikko(String teksti) {
        JLabel l = new JLabel(teksti);
        l.setForeground(Color.WHITE);
        l.setFont(new Font("SansSerif", Font.BOLD, 16));
        return l;
    }

    private JPanel luoKasiAlue(String nimi, JLabel summa, KasiPaneeli kasi) {
        JPanel alue = new JPanel(new BorderLayout(0, 6));
        alue.setOpaque(false);
        JPanel otsikko = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        otsikko.setOpaque(false);
        otsikko.add(luoOtsikko(nimi + "   "));
        otsikko.add(summa);
        alue.add(otsikko, BorderLayout.NORTH);
        alue.add(kasi, BorderLayout.CENTER);
        return alue;
    }

    // ---------------- Pelilogiikka (käyttää olemassa olevia luokkia) ----------------

    private void uusiPeli() {
        pakka = new KorttiPakka();
        pakka.sekoita();
        jakajanKasi = JaaKortit.jaakortti(pakka, new ArrayList<Kortti>());
        pelaajanKasi = JaaKortit.jaakortit(pakka, new ArrayList<Kortti>());
        jakajaPiilossa = true;
        peliKaynnissa = true;
        viesti.setText("Haluatko nostaa kortin?");
        asetaNapit(true);
        paivita();

        if (Compare.laskeSumma(pelaajanKasi) == 21) {
            viesti.setText("Blackjack! Jakajan vuoro...");
            jaa();
        }
    }

    private void nosta() {
        if (!peliKaynnissa) return;
        pelaajanKasi.addAll(JaaKortit.jaakortti(pakka, pelaajanKasi));
        paivita();

        int summa = Compare.laskeSumma(pelaajanKasi);
        if (summa > 21) {
            jakajaPiilossa = false;
            lopeta();
        } else if (summa == 21) {
            jaa();
        }
    }

    private void jaa() {
        if (!peliKaynnissa) return;
        asetaNapit(false);
        viesti.setText("Jakajan vuoro...");

        // Jakaja kääntää piilokortin (nostaa toisen korttinsa) ja nostaa kunnes summa >= 17
        Timer ajastin = new Timer(800, null);
        ajastin.addActionListener(e -> {
            if (jakajaPiilossa) {
                jakajaPiilossa = false;
                jakajanKasi.addAll(JaaKortit.jaakortti(pakka, jakajanKasi));
            } else if (Compare.laskeSumma(jakajanKasi) < 17) {
                jakajanKasi.addAll(JaaKortit.jaakortti(pakka, jakajanKasi));
            }
            paivita();
            if (!jakajaPiilossa && Compare.laskeSumma(jakajanKasi) >= 17) {
                ajastin.stop();
                lopeta();
            }
        });
        ajastin.setInitialDelay(500);
        ajastin.start();
    }

    private void lopeta() {
        peliKaynnissa = false;
        String tulos = Compare.vertaaKasi(jakajanKasi, pelaajanKasi);
        viesti.setText(tulos);

        if (tulos.startsWith("Pelaaja voitti") || tulos.startsWith("Jakaja hävisi")) {
            voitot++;
            viesti.setForeground(new Color(255, 230, 90));
        } else if (tulos.startsWith("Tasapeli")) {
            tasapelit++;
            viesti.setForeground(Color.WHITE);
        } else {
            haviot++;
            viesti.setForeground(new Color(255, 140, 140));
        }
        asetaNapit(false);
        paivita();
    }

    private void asetaNapit(boolean pelaajanVuoro) {
        nostaNappi.setEnabled(pelaajanVuoro);
        jaaNappi.setEnabled(pelaajanVuoro);
        uusiNappi.setEnabled(!pelaajanVuoro && !peliKaynnissa);
        if (pelaajanVuoro) viesti.setForeground(Color.WHITE);
    }

    private void paivita() {
        jakajaPaneeli.asetaKortit(jakajanKasi, jakajaPiilossa);
        pelaajaPaneeli.asetaKortit(pelaajanKasi, false);
        jakajaSumma.setText("Yhteisarvo: " + Compare.laskeSumma(jakajanKasi));
        pelaajaSumma.setText("Yhteisarvo: " + Compare.laskeSumma(pelaajanKasi));
        tilasto.setText("Voitot: " + voitot + "    Häviöt: " + haviot + "    Tasapelit: " + tasapelit);
    }

    // ---------------- Korttien piirtäminen ----------------

    private static class KasiPaneeli extends JPanel {
        private ArrayList<Kortti> kortit = new ArrayList<>();
        private boolean piilokortti;

        KasiPaneeli() {
            setBackground(POYTA_TUMMA);
            setPreferredSize(new Dimension(600, KORTTI_K + 30));
        }

        void asetaKortit(ArrayList<Kortti> kortit, boolean piilokortti) {
            this.kortit = new ArrayList<>(kortit);
            this.piilokortti = piilokortti;
            repaint();
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);

            int maara = kortit.size() + (piilokortti ? 1 : 0);
            int vali = 15;
            int askel = KORTTI_L + vali;
            int leveys = getWidth() - 30;
            if (maara > 1 && maara * askel - vali > leveys) {
                askel = Math.max(25, (leveys - KORTTI_L) / (maara - 1));
            }
            int x = 15;
            int y = (getHeight() - KORTTI_K) / 2;

            for (Kortti k : kortit) {
                piirraKortti(g2, k, x, y);
                x += askel;
            }
            if (piilokortti) {
                piirraTakapuoli(g2, x, y);
            }
            g2.dispose();
        }

        private void piirraKortti(Graphics2D g2, Kortti k, int x, int y) {
            RoundRectangle2D muoto = new RoundRectangle2D.Float(x, y, KORTTI_L, KORTTI_K, 12, 12);
            g2.setColor(new Color(0, 0, 0, 60));
            g2.fill(new RoundRectangle2D.Float(x + 3, y + 3, KORTTI_L, KORTTI_K, 12, 12));
            g2.setColor(Color.WHITE);
            g2.fill(muoto);
            g2.setColor(Color.GRAY);
            g2.draw(muoto);

            String maa = maaSymboli(k.getMaa());
            String arvo = arvoTeksti(k.getArvo());
            boolean punainen = k.getMaa().equals("Hertta") || k.getMaa().equals("Ruutu");
            g2.setColor(punainen ? new Color(200, 20, 30) : Color.BLACK);

            // Kulmamerkinnät
            g2.setFont(new Font("SansSerif", Font.BOLD, 16));
            g2.drawString(arvo, x + 7, y + 20);
            g2.setFont(new Font("SansSerif", Font.PLAIN, 15));
            g2.drawString(maa, x + 7, y + 37);

            Graphics2D kaannetty = (Graphics2D) g2.create();
            kaannetty.rotate(Math.PI, x + KORTTI_L / 2.0, y + KORTTI_K / 2.0);
            kaannetty.setFont(new Font("SansSerif", Font.BOLD, 16));
            kaannetty.drawString(arvo, x + 7, y + 20);
            kaannetty.setFont(new Font("SansSerif", Font.PLAIN, 15));
            kaannetty.drawString(maa, x + 7, y + 37);
            kaannetty.dispose();

            // Iso maasymboli keskelle
            g2.setFont(new Font("SansSerif", Font.PLAIN, 44));
            FontMetrics fm = g2.getFontMetrics();
            int sx = x + (KORTTI_L - fm.stringWidth(maa)) / 2;
            int sy = y + (KORTTI_K + fm.getAscent()) / 2 - 6;
            g2.drawString(maa, sx, sy);
        }

        private void piirraTakapuoli(Graphics2D g2, int x, int y) {
            RoundRectangle2D muoto = new RoundRectangle2D.Float(x, y, KORTTI_L, KORTTI_K, 12, 12);
            g2.setColor(new Color(0, 0, 0, 60));
            g2.fill(new RoundRectangle2D.Float(x + 3, y + 3, KORTTI_L, KORTTI_K, 12, 12));
            g2.setColor(new Color(30, 60, 150));
            g2.fill(muoto);
            g2.setColor(Color.WHITE);
            g2.setStroke(new BasicStroke(3));
            g2.draw(new RoundRectangle2D.Float(x + 6, y + 6, KORTTI_L - 12, KORTTI_K - 12, 8, 8));
            g2.setStroke(new BasicStroke(1));
            Graphics2D kuvio = (Graphics2D) g2.create();
            kuvio.clipRect(x + 8, y + 8, KORTTI_L - 16, KORTTI_K - 16);
            kuvio.setColor(new Color(255, 255, 255, 70));
            for (int i = -KORTTI_K; i < KORTTI_L; i += 10) {
                kuvio.drawLine(x + i, y, x + i + KORTTI_K, y + KORTTI_K);
                kuvio.drawLine(x + i, y + KORTTI_K, x + i + KORTTI_K, y);
            }
            kuvio.dispose();
            g2.setColor(Color.WHITE);
            g2.setFont(new Font("SansSerif", Font.BOLD, 28));
            FontMetrics fm = g2.getFontMetrics();
            g2.drawString("?", x + (KORTTI_L - fm.stringWidth("?")) / 2, y + (KORTTI_K + fm.getAscent()) / 2 - 4);
        }

        private static String maaSymboli(String maa) {
            switch (maa) {
                case "Hertta": return "♥";
                case "Ruutu":  return "♦";
                case "Risti":  return "♣";
                case "Pata":   return "♠";
                default:       return "?";
            }
        }

        private static String arvoTeksti(int arvo) {
            switch (arvo) {
                case 1:  return "A";
                case 11: return "J";
                case 12: return "Q";
                case 13: return "K";
                default: return String.valueOf(arvo);
            }
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new BlackjackGUI().setVisible(true));
    }
}

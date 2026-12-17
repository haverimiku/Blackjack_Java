# Blackjack Java

Yksinkertainen tekstipohjainen Blackjack-korttipeli, joka on tehty Javalla.

## Ohjelman toiminta

Peli käynnistetään `Blackjack.java`-tiedoston `main`-metodista, ja sitä pelataan komentorivillä.

1. Luodaan 52 kortin pakka (`KorttiPakka`) ja sekoitetaan se.
2. Jakaja saa yhden kortin ja pelaaja kaksi korttia. Pelaaja näkee molempien kädet ja niiden yhteisarvon.
3. Pelaaja päättää, nostaako hän lisää kortteja (`k`) vai jääkö (`e`). Jos käden arvo menee yli 21 tai on tasan 21, vuoro loppuu automaattisesti.
4. Sen jälkeen jakaja nostaa kortteja niin kauan, kunnes sen käden arvo on vähintään 17. Korttien välissä on pieni tauko, jotta peliä on helpompi seurata.
5. Lopuksi kädet verrataan ja ohjelma kertoo, voittiko pelaaja, jakaja vai tuliko tasapeli.

### Luokat

- **Kortti** – Yksi kortti, jolla on maa ja arvo (1–13). Metodi `getKortinArvo()` palauttaa kortin Blackjack-arvon: kuvakortit ovat 10 ja ässä on aluksi 11. `toString()` tulostaa kortin nimen suomeksi, esim. "Hertta Kuningas".
- **KorttiPakka** – Luo koko pakan, osaa sekoittaa sen ja jakaa siitä halutun määrän kortteja.
- **JaaKortit** – Apumetodit yhden tai kahden kortin jakamiseen.
- **Compare** – Laskee käden yhteisarvon ja vertaa pelaajan ja jakajan käsiä.
- **Blackjack** – Pääohjelma, jossa itse pelin kulku on.

## Mitä opin

- `ArrayList`-listojen käyttöä sekä `Collections.shuffle()`-metodia pakan sekoittamiseen.
- Käyttäjän syötteen lukemista `Scanner`-luokalla ja virheellisen syötteen käsittelyä.
- Gitin ja GitHubin käyttöä projektin versionhallintaan.

## Mikä ohjelmassa on hienoa

- Ässän arvo lasketaan oikein: ässä on 11, mutta jos käsi menisi yli 21, se lasketaan 1:ksi. Tämä toimii myös, jos kädessä on useampi ässä.
- Jakajalla on tauko korttien välissä, mikä tekee pelistä vähän jännittävämmän.

## Mistä otin mallia

Mallia on otettu tunnilla tehdyistä harjoituksista, esimerkiksi kortti- ja korttipakkaluokista. Loput, kuten pelin säännöt, käsien vertailu ja ässän arvon laskeminen, olen päätellyt itse.

---

*Huom: `BlackjackGUI.java` on tekoälyn tekemä graafinen versio pelistä.*

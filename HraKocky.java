// spolupraca spolu s AI
import java.util.Random;

/**
 * Trieda reprezentuje logiku hádzania dvoch kociek a hľadania zhody
 * so zvolenými cieľovými hodnotami.
 * 
 * @author Juraj Javor (základná logika)
 * @author Adam Michalička (ladenie, zapúzdrenie a gettery)
 */
public class HraKocky {
    // Zmena atribútov na private kvôli zapúzdreniu 
    private int cielovaKocka1 = 1;
    private int cielovaKocka2 = 1;
    private int hodenaKocka1 = 1;
    private int hodenaKocka2 = 1;

    private int pocetHodov = 0;
    private Random nahoda = new Random();

    // Nastavenie a overenie cieľových hodnôt kociek (1 až 6)
    public boolean nastavHodnoty(int cislo1, int cislo2) {
        if (cislo1 >= 1 && cislo1 <= 6 && cislo2 >= 1 && cislo2 <= 6) {
            cielovaKocka1 = cislo1;
            cielovaKocka2 = cislo2;
            return true;
        }
        return false;
    }

    // Jeden hod oboma kockami
    public void hodKockami() {
        hodenaKocka1 = nahoda.nextInt(6) + 1;
        hodenaKocka2 = nahoda.nextInt(6) + 1;
        pocetHodov = pocetHodov + 1;
    }

    // Kontrola, či padla zhoda s vybranými kockami
    public boolean jeZhoda() {
        return hodenaKocka1 == cielovaKocka1 && hodenaKocka2 == cielovaKocka2;
    }

    // Celý algoritmus hľadania zhody
    public int spustiHru() {
        pocetHodov = 0;

        do {
            hodKockami();
        } while (!jeZhoda());

        return pocetHodov;
    }

    // --- Doplnené gettery pre grafické rozhranie a testovanie 

    // Vráti cieľovú hodnotu prvej kocky
    public int getCielovaKocka1() {
        return cielovaKocka1;
    }

    // Vráti cieľovú hodnotu druhej kocky
    public int getCielovaKocka2() {
        return cielovaKocka2;
    }

    // Vráti hodenú hodnotu prvej kocky
    public int getHodenaKocka1() {
        return hodenaKocka1;
    }

    // Vráti hodenú hodnotu druhej kocky
    public int getHodenaKocka2() {
        return hodenaKocka2;
    }

    // Vráti celkový počet hodov
    public int getPocetHodov() {
        return pocetHodov;
    }
}

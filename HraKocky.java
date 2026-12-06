//spolupraca spolu s AI
import java.util.Random;

public class HraKocky {

    int cielovaKocka1 = 1;
    int cielovaKocka2 = 1;
    int hodenaKocka1 = 1;
    int hodenaKocka2 = 1;

    int pocetHodov = 0;
    Random nahoda = new Random();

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
}

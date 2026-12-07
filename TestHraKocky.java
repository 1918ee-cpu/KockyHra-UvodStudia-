/**
 * Testovacia trieda pre overenie správnosti výpočtovej logiky
 * a hraničných prípadov v triede HraKocky.
 * 
 * @author Adam Michalička
 */
public class TestHraKocky {

    // Spustí všetky testy a vypíše výsledky do konzoly
    public static void main(String[] args) {
        System.out.println("=== SPUSTENIE TESTOV TRIEDY HraKocky ===\n");

        testNastavenieSpravnychHodnot();
        testNastavenieNespravnychHodnot();
        testJedenHodKockami();
        testSimulaciaCelejHry();

        System.out.println("\n=== VŠETKY TESTY DOKONČENÉ ===");
    }

    // Overí nastavenie platných hodnôt (1 až 6)
    private static void testNastavenieSpravnychHodnot() {
        HraKocky hra = new HraKocky();
        boolean vysledok = hra.nastavHodnoty(3, 6);

        if (vysledok && hra.getCielovaKocka1() == 3 && hra.getCielovaKocka2() == 6) {
            System.out.println("[OK] Test 1: Nastavenie platných hodnôt (3, 6) prebehlo úspešne.");
        } else {
            System.out.println("[CHYBA] Test 1: Nepodarilo sa správne nastaviť platné hodnoty.");
        }
    }

    // Overí zamietnutie neplatných hodnôt (mimo intervalu 1-6)
    private static void testNastavenieNespravnychHodnot() {
        HraKocky hra = new HraKocky();
        hra.nastavHodnoty(2, 4);

        boolean testNula = hra.nastavHodnoty(0, 5);
        boolean testSedem = hra.nastavHodnoty(2, 7);
        boolean testZaporne = hra.nastavHodnoty(-1, -4);

        if (!testNula && !testSedem && !testZaporne 
                && hra.getCielovaKocka1() == 2 && hra.getCielovaKocka2() == 4) {
            System.out.println("[OK] Test 2: Neplatné vstupy (0, 7, -1) boli správne zamietnuté.");
        } else {
            System.out.println("[CHYBA] Test 2: Program prijal neplatné hodnoty kociek.");
        }
    }

    // Overí vykonanie jedného hodu a zvýšenie počtu hodov o 1
    private static void testJedenHodKockami() {
        HraKocky hra = new HraKocky();
        hra.hodKockami();

        int k1 = hra.getHodenaKocka1();
        int k2 = hra.getHodenaKocka2();
        int hody = hra.getPocetHodov();

        if (k1 >= 1 && k1 <= 6 && k2 >= 1 && k2 <= 6 && hody == 1) {
            System.out.println("[OK] Test 3: Hod kockami vygeneroval platné čísla (" + k1 + ", " + k2 + ") a zvýšil počet hodov na 1.");
        } else {
            System.out.println("[CHYBA] Test 3: Nesprávny výsledok jedného hodu.");
        }
    }

    // Overí kompletný cyklus hľadania zhody v metóde spustiHru()
    private static void testSimulaciaCelejHry() {
        HraKocky hra = new HraKocky();
        hra.nastavHodnoty(5, 5);
        int pocetHodov = hra.spustiHru();

        if (pocetHodov > 0 && hra.jeZhoda() && hra.getHodenaKocka1() == 5 && hra.getHodenaKocka2() == 5) {
            System.out.println("[OK] Test 4: Simulácia úspešne našla kombináciu (5, 5) po " + pocetHodov + " hodoch.");
        } else {
            System.out.println("[CHYBA] Test 4: Simulácia neskončila so správnou zhodou.");
        }
    }
}
// spolupraca spolu s AI
import java.awt.*;

/**
 * Trieda zodpovedná za grafické vykreslenie hracej kocky a jej bodiek (1 až 6).
 *
 * @author Adam Michalička (vykreslenie kocky)
 */
public class KockaPanel {

    // Vykreslí hraciu kocku s danou hodnotou (1 až 6) na zadané súradnice
    public static void nakresliKocku(Graphics g, int x, int y, int cislo) {
        g.setColor(Color.WHITE);
        g.fillRect(x, y, 80, 80);

        g.setColor(Color.BLACK);
        g.drawRect(x, y, 80, 80);

        if (cislo == 1) {
            g.fillOval(x + 33, y + 33, 14, 14);
        }
        if (cislo == 2) {
            g.fillOval(x + 15, y + 15, 14, 14);
            g.fillOval(x + 51, y + 51, 14, 14);
        }
        if (cislo == 3) {
            g.fillOval(x + 15, y + 15, 14, 14);
            g.fillOval(x + 33, y + 33, 14, 14);
            g.fillOval(x + 51, y + 51, 14, 14);
        }
        if (cislo == 4) {
            g.fillOval(x + 15, y + 15, 14, 14);
            g.fillOval(x + 51, y + 15, 14, 14);
            g.fillOval(x + 15, y + 51, 14, 14);
            g.fillOval(x + 51, y + 51, 14, 14);
        }
        if (cislo == 5) {
            g.fillOval(x + 15, y + 15, 14, 14);
            g.fillOval(x + 51, y + 15, 14, 14);
            g.fillOval(x + 33, y + 33, 14, 14);
            g.fillOval(x + 15, y + 51, 14, 14);
            g.fillOval(x + 51, y + 51, 14, 14);
        }
        if (cislo == 6) {
            g.fillOval(x + 15, y + 15, 14, 14);
            g.fillOval(x + 51, y + 15, 14, 14);
            g.fillOval(x + 15, y + 33, 14, 14);
            g.fillOval(x + 51, y + 33, 14, 14);
            g.fillOval(x + 15, y + 51, 14, 14);
            g.fillOval(x + 51, y + 51, 14, 14);
        }
    }
}
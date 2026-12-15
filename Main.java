/** Zabezpečuje spustenie grafického rozhrania
 * a začatie celej aplikácie.
 *
 * @author Adam Riško (hlavná trieda a spustenie aplikácie)
 */
public class Main {

    public static void main(String[] args) {

        javax.swing.SwingUtilities.invokeLater(new Runnable() {

            @Override
            public void run() {
                OknoHry okno = new OknoHry();
                okno.setVisible(true);
            }

        });

    }
}

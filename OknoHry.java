// spolupraca spolu s AI
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

/**
 * Hlavné grafické okno aplikácie pre hru s kockami.
 *
 * @author Róbert Bodnár (hlavné grafické okno a ovládanie)
 */
public class OknoHry extends JFrame implements ActionListener {
    private HraKocky hra;

    private boolean ukazPrveKocky = false;
    private boolean ukazDruheKocky = false;

    private Timer casovac;

    private ZelenaPlocha plocha;
    private JButton tlacidloZobraz;
    private JButton tlacidloNastav;
    private JButton tlacidloHadz;
    private JLabel napisPocetHodov;

    public OknoHry() {
        hra = new HraKocky();

        setTitle("Hra Kocky");
        setSize(600, 450);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());
        setLocationRelativeTo(null);

        tlacidloZobraz = new JButton("1. Zobraziť kocky");
        tlacidloNastav = new JButton("2. Nastaviť hodnoty");
        tlacidloHadz = new JButton("3. Hádzať kocky");

        tlacidloZobraz.addActionListener(this);
        tlacidloNastav.addActionListener(this);
        tlacidloHadz.addActionListener(this);

        JPanel panelTlacidla = new JPanel();
        panelTlacidla.add(tlacidloZobraz);
        panelTlacidla.add(tlacidloNastav);
        panelTlacidla.add(tlacidloHadz);

        JPanel panelVysledok = new JPanel();
        napisPocetHodov = new JLabel("Počet hodov: 0");
        panelVysledok.add(napisPocetHodov);

        JPanel hornyPanel = new JPanel(new GridLayout(2, 1));
        hornyPanel.add(panelTlacidla);
        hornyPanel.add(panelVysledok);
        add(hornyPanel, BorderLayout.NORTH);

        plocha = new ZelenaPlocha();
        add(plocha, BorderLayout.CENTER);

        casovac = new Timer(100, this);
    }

    @Override
    public void actionPerformed(ActionEvent udalost) {
        if (udalost.getSource() == tlacidloZobraz) {
            ukazPrveKocky = true;
            plocha.repaint();
        }

        if (udalost.getSource() == tlacidloNastav) {
            casovac.stop();

            String vstup1 = JOptionPane.showInputDialog(this, "Zadaj hodnotu 1. kocky (1 až 6):");
            String vstup2 = JOptionPane.showInputDialog(this, "Zadaj hodnotu 2. kocky (1 až 6):");

            if (vstup1 != null && vstup2 != null) {
                try {
                    int cislo1 = Integer.parseInt(vstup1.trim());
                    int cislo2 = Integer.parseInt(vstup2.trim());

                    if (hra.nastavHodnoty(cislo1, cislo2)) {
                        ukazPrveKocky = true;
                        ukazDruheKocky = false;
                        napisPocetHodov.setText("Nastavené hodnoty: " + hra.getCielovaKocka1() + " a " + hra.getCielovaKocka2());
                        plocha.repaint();
                    } else {
                        JOptionPane.showMessageDialog(this, "Musíš zadať čísla od 1 do 6!");
                    }
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(this, "Zadaj platné celé číslo od 1 do 6!");
                }
            }
        }

        if (udalost.getSource() == tlacidloHadz) {
            ukazPrveKocky = true;
            ukazDruheKocky = true;
            napisPocetHodov.setText("Hádžem kocky...");
            casovac.start();
        }

        if (udalost.getSource() == casovac) {
            hra.hodKockami();
            plocha.repaint();

            if (hra.jeZhoda()) {
                casovac.stop();
                napisPocetHodov.setText("Našli sme zhodu! Celkový počet hodov: " + hra.getPocetHodov());
            } else {
                napisPocetHodov.setText("Počet hodov: " + hra.getPocetHodov());
            }
        }
    }

    private class ZelenaPlocha extends JPanel {
        public ZelenaPlocha() {
            setBackground(new Color(0, 140, 0));
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);

            if (ukazPrveKocky) {
                g.setColor(Color.WHITE);
                g.drawString("Vybrané kocky:", 180, 35);
                KockaPanel.nakresliKocku(g, 180, 50, hra.getCielovaKocka1());
                KockaPanel.nakresliKocku(g, 300, 50, hra.getCielovaKocka2());
            }

            if (ukazDruheKocky) {
                g.setColor(Color.WHITE);
                g.drawString("Náhodne hádzané kocky:", 180, 175);
                KockaPanel.nakresliKocku(g, 180, 190, hra.getHodenaKocka1());
                KockaPanel.nakresliKocku(g, 300, 190, hra.getHodenaKocka2());
            }
        }
    }

    public static void main(String[] args) {
        OknoHry okno = new OknoHry();
        okno.setVisible(true);
    }
}
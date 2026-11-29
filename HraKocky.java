//spolupraca spolu s AI
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.Random;

public class HraKocky extends JFrame implements ActionListener {

    int cielovaKocka1 = 1;
    int cielovaKocka2 = 1;
    int hodenaKocka1 = 1;
    int hodenaKocka2 = 1;

    boolean ukazPrveKocky = false;
    boolean ukazDruheKocky = false;

    int pocetHodov = 0;
    Random nahoda = new Random();

    Timer casovac;

    ZelenaPlocha plocha;
    JButton tlacidloZobraz;
    JButton tlacidloNastav;
    JButton tlacidloHadz;
    JLabel napisPocetHodov;

    public HraKocky() {
        setTitle("Hra Kocky");
        setSize(600, 450);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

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

        setVisible(true);
    }

    public void actionPerformed(ActionEvent udalost) {

        if (udalost.getSource() == tlacidloZobraz) {
            ukazPrveKocky = true;
            plocha.repaint();
        }

        if (udalost.getSource() == tlacidloNastav) {
            casovac.stop();

            String vstup1 = JOptionPane.showInputDialog("Zadaj hodnotu 1. kocky (1 až 6):");
            String vstup2 = JOptionPane.showInputDialog("Zadaj hodnotu 2. kocky (1 až 6):");

            if (vstup1 != null && vstup2 != null) {
                int cislo1 = Integer.parseInt(vstup1);
                int cislo2 = Integer.parseInt(vstup2);

                if (cislo1 >= 1 && cislo1 <= 6 && cislo2 >= 1 && cislo2 <= 6) {
                    cielovaKocka1 = cislo1;
                    cielovaKocka2 = cislo2;
                    ukazPrveKocky = true;
                    ukazDruheKocky = false;
                    napisPocetHodov.setText("Nastavené hodnoty: " + cielovaKocka1 + " a " + cielovaKocka2);
                    plocha.repaint();
                } else {
                    JOptionPane.showMessageDialog(this, "Musíš zadať čísla od 1 do 6!");
                }
            }
        }

        if (udalost.getSource() == tlacidloHadz) {
            ukazPrveKocky = true;
            ukazDruheKocky = true;
            pocetHodov = 0;
            napisPocetHodov.setText("Hádžem kocky...");
            casovac.start();
        }

        if (udalost.getSource() == casovac) {
            hodenaKocka1 = nahoda.nextInt(6) + 1;
            hodenaKocka2 = nahoda.nextInt(6) + 1;
            pocetHodov = pocetHodov + 1;

            plocha.repaint();

            if (hodenaKocka1 == cielovaKocka1 && hodenaKocka2 == cielovaKocka2) {
                casovac.stop();
                napisPocetHodov.setText("Našli sme zhodu! Celkový počet hodov: " + pocetHodov);
            } else {
                napisPocetHodov.setText("Počet hodov: " + pocetHodov);
            }
        }
    }

    class ZelenaPlocha extends JPanel {

        public ZelenaPlocha() {
            setBackground(new Color(0, 140, 0));
        }

        public void paintComponent(Graphics g) {
            super.paintComponent(g);

            if (ukazPrveKocky == true) {
                g.setColor(Color.WHITE);
                g.drawString("Vybrané kocky:", 180, 35);
                nakresliKocku(g, 180, 50, cielovaKocka1);
                nakresliKocku(g, 300, 50, cielovaKocka2);
            }

            if (ukazDruheKocky == true) {
                g.setColor(Color.WHITE);
                g.drawString("Náhodne hádzané kocky:", 180, 175);
                nakresliKocku(g, 180, 190, hodenaKocka1);
                nakresliKocku(g, 300, 190, hodenaKocka2);
            }
        }

        public void nakresliKocku(Graphics g, int x, int y, int cislo) {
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

    public static void main(String[] args) {
        new HraKocky();
    }
}
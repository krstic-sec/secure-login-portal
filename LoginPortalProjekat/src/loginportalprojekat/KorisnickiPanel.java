package loginportalprojekat;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class KorisnickiPanel extends JFrame implements ActionListener {

    private JButton btnOdjava;

    public KorisnickiPanel(Korisnik korisnik) {
        setTitle("Korisnički panel");
        setSize(620, 360);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel glavniPanel = new JPanel(new BorderLayout(10, 10));
        glavniPanel.setBorder(BorderFactory.createEmptyBorder(20, 25, 20, 25));
        glavniPanel.setBackground(new Color(54, 189, 120));

        JPanel kartica = new JPanel(new GridLayout(5, 1, 5, 10));
        kartica.setBorder(BorderFactory.createEmptyBorder(15, 20, 15, 20));
        kartica.setBackground(Color.WHITE);

        JLabel lblDobrodosli = new JLabel("Dobrodošli, " + korisnik.getKorisnickoIme() + "!");
        lblDobrodosli.setFont(new Font("Segoe UI", Font.BOLD, 18));

        JLabel lblUloga = new JLabel("Uloga: " + korisnik.getUloga());
        lblUloga.setFont(new Font("Segoe UI", Font.PLAIN, 14));

        JLabel lblStatus = new JLabel("Status sesije: AKTIVNA");
        lblStatus.setForeground(new Color(0, 140, 60));
        lblStatus.setFont(new Font("Segoe UI", Font.BOLD, 14));

        int ocjena = korisnik.oceniJacinuLozinke();
        JLabel lblNapomena = new JLabel("NAPOMENA: Vaša lozinka je ocijenjena sa " + ocjena + "/5 - " + korisnik.getOpisOcjene());
        lblNapomena.setFont(new Font("Segoe UI", Font.BOLD, 12));

        if (ocjena <= 2) {
            lblNapomena.setForeground(new Color(217, 48, 37)); 
        } else if (ocjena <= 4) {
            lblNapomena.setForeground(new Color(210, 120, 0)); 
        } else {
            lblNapomena.setForeground(new Color(0, 140, 60));  
        }

        btnOdjava = new JButton("Odjavi se");
        btnOdjava.setBackground(new Color(244, 43, 35));
        btnOdjava.setForeground(Color.WHITE);
        btnOdjava.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btnOdjava.addActionListener(this);

        kartica.add(lblDobrodosli);
        kartica.add(lblUloga);
        kartica.add(lblStatus);
        kartica.add(lblNapomena);
        kartica.add(btnOdjava);

        glavniPanel.add(kartica, BorderLayout.CENTER);
        add(glavniPanel);
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == btnOdjava) {
            new Prijava();
            this.dispose();
        }
    }
}
package loginportalprojekat;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class Prijava extends JFrame implements ActionListener {

    private Korisnik[] baza = {
        new Korisnik("admin", "admin", "Administrator"),
        new Korisnik("luka", "2026", "Student"),
        new Korisnik("krstic","Cyber2026", "Security"  ),
        new Korisnik("gost", "abc", "Gost"),
        new Korisnik("biljana", "Univerzitet", "Student"),
        new Korisnik("moderator", "sinergija1", "Moderator")
            
    };
    private int neuspeliPokusaji = 0;

    private JTextField txtKorisnickoIme;
    private JPasswordField txtLozinka;
    private JCheckBox chkPrikaziLozinku;
    private JButton btnPrijaviSe;
    private JLabel lblPoruka;

    public Prijava() {
        setTitle("Prijava na sistem");
        setSize(620, 360);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel glavniPanel = new JPanel(new BorderLayout(10, 10));
        glavniPanel.setBorder(BorderFactory.createEmptyBorder(20, 30, 20, 30));
        glavniPanel.setBackground(new Color(180, 30, 30));
        JLabel lblNaslov = new JLabel("PRIJAVA", SwingConstants.CENTER);
        lblNaslov.setFont(new Font("Segoe UI", Font.BOLD, 24));
        lblNaslov.setForeground(Color.WHITE);
        glavniPanel.add(lblNaslov, BorderLayout.NORTH);

        JPanel kartica = new JPanel(new GridLayout(6, 1, 5, 8));
        kartica.setBorder(BorderFactory.createEmptyBorder(15, 20, 15, 20));
        kartica.setBackground(Color.WHITE);

        txtKorisnickoIme = new JTextField();
        txtLozinka = new JPasswordField();

        chkPrikaziLozinku = new JCheckBox("Prikaži lozinku");
        chkPrikaziLozinku.setBackground(Color.WHITE);
        chkPrikaziLozinku.addActionListener(this);

        btnPrijaviSe = new JButton("Prijavi se");
        btnPrijaviSe.setBackground(new Color(0, 26, 255));
        btnPrijaviSe.setForeground(Color.WHITE);
        btnPrijaviSe.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btnPrijaviSe.addActionListener(this);

        kartica.add(new JLabel("Korisničko ime:"));
        kartica.add(txtKorisnickoIme);
        kartica.add(new JLabel("Lozinka:"));
        kartica.add(txtLozinka);
        kartica.add(chkPrikaziLozinku);
        kartica.add(btnPrijaviSe);

        glavniPanel.add(kartica, BorderLayout.CENTER);

        lblPoruka = new JLabel(" ", SwingConstants.CENTER);
        lblPoruka.setFont(new Font("Segoe UI", Font.BOLD, 13));
        lblPoruka.setForeground(Color.WHITE);
        glavniPanel.add(lblPoruka, BorderLayout.SOUTH);

        add(glavniPanel);
        setVisible(true);
    }


    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == chkPrikaziLozinku) {
            if (chkPrikaziLozinku.isSelected()) {
                txtLozinka.setEchoChar((char) 0);
            } else {
                txtLozinka.setEchoChar('•');
            }
        }

        if (e.getSource() == btnPrijaviSe) {
            String ime = txtKorisnickoIme.getText();
            String sifra = new String(txtLozinka.getPassword());

            if (ime.isEmpty() || sifra.isEmpty()) {
                lblPoruka.setText("Unesite korisničko ime i lozinku!");
                return;
            }

            Korisnik ulogovani = null;
            for (int i = 0; i < baza.length; i++) {
                if (baza[i].proveriPodatke(ime, sifra)) {
                    ulogovani = baza[i];
                    break;
                }
            }

            if (ulogovani != null) {
                new KorisnickiPanel(ulogovani); 
                this.dispose();                 
            } else {
                neuspeliPokusaji++;
                if (neuspeliPokusaji >= 3) {
                    lblPoruka.setText("Nalog je zaključan nakon 3 promašaja!");
                    btnPrijaviSe.setEnabled(false);
                } else {
                    lblPoruka.setText("Pogrešni podaci! Pokušaj: " + neuspeliPokusaji + "/3");
                }
            }
        }
    }
}
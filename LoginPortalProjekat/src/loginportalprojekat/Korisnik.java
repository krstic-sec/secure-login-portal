package loginportalprojekat;

public class Korisnik {

    private String korisnickoIme;
    private String lozinka;
    private String uloga;

    public Korisnik(String korisnickoIme, String lozinka, String uloga) {
        this.korisnickoIme = korisnickoIme;
        this.lozinka = lozinka;
        this.uloga = uloga;
    }

    public String getKorisnickoIme() {
        return this.korisnickoIme;
    }

    public String getUloga() {
        return this.uloga;
    }

    public boolean proveriPodatke(String unetoIme, String unetaLozinka) {
        return this.korisnickoIme.equals(unetoIme) && this.lozinka.equals(unetaLozinka);
    }

    public int oceniJacinuLozinke() {
        String[] cesteSlabe = {"1234", "123456", "12345678", "admin", "password", "qwerty", "2026"};
        for (int i = 0; i < cesteSlabe.length; i++) {
            if (this.lozinka.equalsIgnoreCase(cesteSlabe[i])) {
                return 1; 
            }
        }

        int ocjena = 1;
        boolean imaVeliko = false;
        boolean imaMalo = false;
        boolean imaCifru = false;

        if (this.lozinka.length() >= 8) {
            ocjena++;
        }

        for (int i = 0; i < this.lozinka.length(); i++) {
            char znak = this.lozinka.charAt(i);
            if (Character.isUpperCase(znak)) {
                imaVeliko = true;
            } else if (Character.isLowerCase(znak)) {
                imaMalo = true;
            } else if (Character.isDigit(znak)) {
                imaCifru = true;
            }
        }

        if (imaVeliko) ocjena++;
        if (imaMalo) ocjena++;
        if (imaCifru) ocjena++;

        return ocjena;
    }

    public String getOpisOcjene() {
        int ocjena = oceniJacinuLozinke();
        if (ocjena <= 2) {
            return "SLABA (Preporučuje se hitna promjena!)";
        } else if (ocjena <= 4) {
            return "SREDNJA (Solidna, ali može jača)";
        } else {
            return "JAKA (Odličan nivo zaštite)";
        }
    }
}
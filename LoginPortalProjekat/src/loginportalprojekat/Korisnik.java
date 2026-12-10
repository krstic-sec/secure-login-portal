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
        if (this.korisnickoIme.equals(unetoIme) && this.lozinka.equals(unetaLozinka)) {
            return true;
        } else {
            return false;
        }
    }
}

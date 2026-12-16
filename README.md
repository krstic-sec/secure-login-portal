# 🔐 Secure Login Portal (Java Swing)

Desktop aplikacija za autentifikaciju korisnika i procjenu bezbjednosti lozinki razvijena u programskom jeziku **Java** korištenjem **Swing GUI** biblioteke. Projekat je realizovan u okviru predmeta *Programiranje (Java)* na Fakultetu za računarstvo i informatiku (Univerzitet Singidunum).

---

## 📌 Ključne funkcionalnosti

* **Grafički korisnički interfejs (Java Swing):** Dva povezana prozora (`Prijava` i `KorisnickiPanel`) organizovana pomoću `BorderLayout` i `GridLayout` menadžera rasporeda.
* **Enkapsulacija i zaštita podataka:** Lozinke se u modelu čuvaju kao `private` atributi bez javnog getera, dok se provjera vrši unutar klase pomoću metode `proveriPodatke()` i poređenja `.equals()`.
* **Brute-Force zaštita:** Automatsko brojanje neuspješnih pokušaja prijave (`neuspeliPokusaji`) i zaključavanje forme nakon **3 uzastopna pogrešna unosa**.
* **Password Strength Checker (1–5):** Automatsko ocjenjivanje jačine lozinke na skali od `1/5` do `5/5` na osnovu dužine, prisustva velikih/malih slova, cifara i provjere liste najčešće kompromitovanih lozinki, uz dinamički prikaz upozorenja u boji na korisničkom panelu.
* **Prikaz/sakrivanje lozinke:** Interaktivni `JCheckBox` prekidač koji mijenja `echoChar` karakter na `JPasswordField` polju.

---

## 🏗️ Arhitektura projekta (4 klase)

```text
secure-login-portal/
├── README.md
├── .gitignore
└── LoginPortalProjekat/
    └── src/
        └── loginportalprojekat/
            ├── LoginPortalProjekat.java   # Ulazna tačka aplikacije (main metoda)
            ├── Korisnik.java              # Model korisnika, provjera podataka i ocjena jačine lozinke
            ├── Prijava.java               # Glavni Swing prozor za prijavu i Brute-Force zaštita
            └── KorisnickiPanel.java       # Korisnički panel nakon prijave sa prikazom statusa lozinke
```

1. **`LoginPortalProjekat.java`** — Pokreće aplikaciju instanciranjem početnog prozora za prijavu (`new Prijava()`).
2. **`Korisnik.java`** — Predstavlja model korisničkog naloga (`korisnickoIme`, `lozinka`, `uloga`), implementira sigurnu provjeru kredencijala i algoritam `oceniJacinuLozinke()`.
3. **`Prijava.java`** — Nasljeđuje `JFrame` i implementira `ActionListener`; sadrži niz testnih objekata `Korisnik[] baza`, validaciju praznih polja i mehanizam zaključavanja nakon 3 neuspjela pokušaja.
4. **`KorisnickiPanel.java`** — Prikazuje podatke prijavljenog korisnika, njegovu ulogu, ocjenu bezbjednosti lozinke (crvena, narandžasta ili zelena oznaka) i omogućava sigurnu odjavu.

---

## 🧪 Testni nalozi (demonstracija svih nivoa jačine lozinke)

| Korisničko ime | Lozinka | Uloga | Ocjena jačine | Status bezbjednosti |
| :--- | :--- | :--- | :---: | :--- |
| `admin` | `admin` | Administrator | `1/5` | Slaba (nalazi se na listi čestih lozinki) |
| `gost` | `1234` | Gost | `2/5` | Slaba (kratka, samo cifre) |
| `luka` | `Student26` | Student | `4/5` | Srednja (veliko, malo slovo i cifra) |
| `biljana` | `Univerzitet` | Profesor | `4/5` | Srednja (duga, velika i mala slova) |
| `moderator` | `sinergija1` | Moderator | `4/5` | Srednja (duga, mala slova i cifra) |
| `krstic` | `Cyber2026` | Security Admin | `5/5` | Jaka (svi kriterijumi ispunjeni) |

---

## ✅ Status razvoja

* [x] Inicijalizacija projekta i podešavanje `.gitignore` konfiguracije
* [x] Implementacija modela `Korisnik` sa enkapsulacijom i provjerom podataka
* [x] Izrada grafičkog prozora za prijavu (`Prijava`) sa Brute-Force zaštitom
* [x] Implementacija korisničkog panela (`KorisnickiPanel`) i ocjene jačine lozinke (`1–5`)
* [x] Finalno komentarisanje koda i testiranje svih korisničkih scenarija

---

## 👤 Autor

* **Luka Krstić** — Fakultet za računarstvo i informatiku, Univerzitet Sinergija

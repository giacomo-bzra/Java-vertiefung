package bwz.imst2024glaubs;

public class Kunde {
    private String name;
    private String nachname;
    private String adresse;
    private String PLZ;
    private String email;
    private String Telephon;
    private int geburtsdatum;
    private int strassennummer;

    public Kunde(String name, String nachname, String adresse, String PLZ, String email, String Telephon, int geburtsdatum, int strassennummer){
        this.name = name;
        this.nachname = nachname;
        this.adresse = adresse;
        this.PLZ = PLZ;
        this.email = email;
        this.Telephon = Telephon;
    }

    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }

    public String getNachname() {
        return nachname;
    }
    public void setNachname(String nachname) {
        this.nachname = nachname;
    }

    public String getAdresse() {
        return adresse;
    }
    public void setAdresse(String adresse) {
        this.adresse = adresse;
    }

    public String getPLZ() {
        return PLZ;
    }
    public void setPLZ(String PLZ) {
        this.PLZ = PLZ;
    }

    public String getEmail() {
        return email;
    }
    public void setEmail(String email) {
        this.email = email;
    }

    public String getTelephon() {
        return Telephon;
    }
    public void setTelephon(String telephon) {
        Telephon = telephon;
    }

    public int getGeburtsdatum() {
        return geburtsdatum;
    }
    public void setGeburtsdatum(int geburtsdatum) {
        this.geburtsdatum = geburtsdatum;
    }

    public int getStrassennummer() {
        return strassennummer;
    }
    public void setStrassennummer(int strassennummer) {
        this.strassennummer = strassennummer;
    }
}

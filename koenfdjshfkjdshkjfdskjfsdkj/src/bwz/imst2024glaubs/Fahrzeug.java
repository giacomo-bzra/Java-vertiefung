package bwz.imst2024glaubs;

public abstract class Fahrzeug {
    private String modell;
    private String marke;
    private String artBenzin;
    private String Herstellungsjahr;
    private int gewicht;
    private int kmdistanz;

    public Fahrzeug(String modell, String marke, String artBenzin, String Herstellung, int gewicht, int kmdistanz){
        this.modell = modell;
        this.marke = marke;
        this.artBenzin = artBenzin;
        this.Herstellungsjahr = Herstellungsjahr;
        this.gewicht = gewicht;
        this.kmdistanz = kmdistanz;
    }

    public String getModell() {
        return modell;
    }
    public void setModell(String modell) {
        this.modell = modell;
    }

    public String getMarke() {
        return marke;
    }
    public void setMarke(String marke) {
        this.marke = marke;
    }

    public String getArtBenzin() {
        return artBenzin;
    }
    public void setArtBenzin(String artBenzin) {
        this.artBenzin = artBenzin;
    }

    public String getHerstellungsjahr() {
        return Herstellungsjahr;
    }
    public void setHerstellungsjahr(String herstellungsjahr) {
        Herstellungsjahr = herstellungsjahr;
    }

    public int getGewicht() {
        return gewicht;
    }
    public void setGewicht(int gewicht) {
        this.gewicht = gewicht;
    }

    public int getKmdistanz() {
        return kmdistanz;
    }
    public void setKmdistanz(int kmdistanz) {
        this.kmdistanz = kmdistanz;
    }
}

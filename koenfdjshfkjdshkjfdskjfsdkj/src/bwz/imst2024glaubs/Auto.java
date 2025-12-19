package bwz.imst2024glaubs;

public class Auto {
    private String aufbau;
    private String navigationsSystem;

    public Auto(String aufbau, String navigationsSystem){
        this.aufbau = aufbau;
        this.navigationsSystem = navigationsSystem;
    }

    public String getAufbau() {
        return aufbau;
    }
    public void setAufbau(String aufbau) {
        this.aufbau = aufbau;
    }

    public String getNavigationsSystem() {
        return navigationsSystem;
    }
    public void setNavigationsSystem(String navigationsSystem) {
        this.navigationsSystem = navigationsSystem;
    }
}

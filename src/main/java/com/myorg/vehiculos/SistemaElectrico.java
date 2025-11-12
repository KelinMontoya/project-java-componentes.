package com.myorg.vehiculos;

public class SistemaElectrico {
    private String bateria;
    private boolean lucesFuncionan;
    private boolean sensoresFuncionan;

    public SistemaElectrico(String bateria, boolean lucesFuncionan, boolean sensoresFuncionan) {
        this.bateria = bateria;
        this.lucesFuncionan = lucesFuncionan;
        this.sensoresFuncionan = sensoresFuncionan;
    }

    public String getBateria() { return bateria; }
    public void setBateria(String bateria) { this.bateria = bateria; }
    public boolean isLucesFuncionan() { return lucesFuncionan; }
    public void setLucesFuncionan(boolean lucesFuncionan) { this.lucesFuncionan = lucesFuncionan; }
    public boolean isSensoresFuncionan() { return sensoresFuncionan; }
    public void setSensoresFuncionan(boolean sensoresFuncionan) { this.sensoresFuncionan = sensoresFuncionan; }

    @Override
    public String toString() {
        return "SistemaElectrico{" + "bateria='" + bateria + '\'' + ", lucesFuncionan=" + lucesFuncionan + ", sensoresFuncionan=" + sensoresFuncionan + '}';
    }
}


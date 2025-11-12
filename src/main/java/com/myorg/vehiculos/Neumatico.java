package com.myorg.vehiculos;

public class Neumatico {
    private String marca;
    private String tamano; // "205/55 R16"
    private double presion; // PSI
    private boolean enBuenEstado;

    public Neumatico(String marca, String tamano, double presion, boolean enBuenEstado) {
        this.marca = marca;
        this.tamano = tamano;
        this.presion = presion;
        this.enBuenEstado = enBuenEstado;
    }

    public String getMarca() { return marca; }
    public void setMarca(String marca) { this.marca = marca; }
    public String getTamano() { return tamano; }
    public void setTamano(String tamano) { this.tamano = tamano; }
    public double getPresion() { return presion; }
    public void setPresion(double presion) {
        if (presion >= 0) this.presion = presion;
    }
    public boolean isEnBuenEstado() { return enBuenEstado; }
    public void setEnBuenEstado(boolean enBuenEstado) { this.enBuenEstado = enBuenEstado; }

    @Override
    public String toString() {
        return "Neumatico{" + "marca='" + marca + '\'' + ", tamano='" + tamano + '\'' + ", presion=" + presion + ", enBuenEstado=" + enBuenEstado + '}';
    }
}


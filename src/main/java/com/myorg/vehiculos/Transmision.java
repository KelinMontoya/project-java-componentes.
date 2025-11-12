package com.myorg.vehiculos;

public class Transmision {
    private String tipo; // "Manual", "Automática", "CVT"
    private int marchas;
    private String traccion; // "FWD","RWD","AWD"

    public Transmision(String tipo, int marchas, String traccion) {
        this.tipo = tipo;
        this.marchas = marchas;
        this.traccion = traccion;
    }

    public String getTipo() { return tipo; }
    public void setTipo(String tipo) { this.tipo = tipo; }
    public int getMarchas() { return marchas; }
    public void setMarchas(int marchas) { this.marchas = marchas; }
    public String getTraccion() { return traccion; }
    public void setTraccion(String traccion) { this.traccion = traccion; }

    @Override
    public String toString() {
        return "Transmision{" + "tipo='" + tipo + '\'' + ", marchas=" + marchas + ", traccion='" + traccion + '\'' + '}';
    }
}


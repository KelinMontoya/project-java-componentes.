package com.myorg.vehiculos;

public class Sensor {
    private String tipo; // "Velocidad","Temperatura","Presion"
    private double valor;

    public Sensor(String tipo, double valor) {
        this.tipo = tipo;
        this.valor = valor;
    }

    public String getTipo() { return tipo; }
    public void setTipo(String tipo) { this.tipo = tipo; }
    public double getValor() { return valor; }
    public void setValor(double valor) { this.valor = valor; }

    @Override
    public String toString() {
        return "Sensor{" + "tipo='" + tipo + '\'' + ", valor=" + valor + '}';
    }
}


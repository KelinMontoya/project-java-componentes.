package com.myorg.vehiculos;

public class Motor {
    private String tipo;        // "Gasolina", "Diésel", "Eléctrico", "Híbrido"
    private double cilindrada;  // litros
    private int potencia;       // HP

    public Motor(String tipo, double cilindrada, int potencia) {
        this.tipo = tipo;
        this.cilindrada = cilindrada;
        this.potencia = potencia;
    }

    public String getTipo() { return tipo; }
    public void setTipo(String tipo) { this.tipo = tipo; }
    public double getCilindrada() { return cilindrada; }
    public void setCilindrada(double cilindrada) { this.cilindrada = cilindrada; }
    public int getPotencia() { return potencia; }
    public void setPotencia(int potencia) { this.potencia = potencia; }

    @Override
    public String toString() {
        return "Motor{" + "tipo='" + tipo + '\'' + ", cilindrada=" + cilindrada + "L, potencia=" + potencia + "HP}";
    }
}

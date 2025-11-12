package com.myorg.vehiculos;

public class SistemaFrenos {
    private String tipo; // "Disco","Tambor"
    private boolean abs;
    private String estado;

    public SistemaFrenos(String tipo, boolean abs, String estado) {
        this.tipo = tipo;
        this.abs = abs;
        this.estado = estado;
    }

    public String getTipo() { return tipo; }
    public void setTipo(String tipo) { this.tipo = tipo; }
    public boolean isAbs() { return abs; }
    public void setAbs(boolean abs) { this.abs = abs; }
    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }

    @Override
    public String toString() {
        return "SistemaFrenos{" + "tipo='" + tipo + '\'' + ", abs=" + abs + ", estado='" + estado + '\'' + '}';
    }
}


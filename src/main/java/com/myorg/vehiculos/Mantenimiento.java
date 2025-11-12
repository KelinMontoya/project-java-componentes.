package com.myorg.vehiculos;

import java.time.LocalDate;

public class Mantenimiento {
    private LocalDate fecha;
    private String descripcion;
    private int kilometraje;

    public Mantenimiento(LocalDate fecha, String descripcion, int kilometraje) {
        this.fecha = fecha;
        this.descripcion = descripcion;
        this.kilometraje = kilometraje;
    }

    public LocalDate getFecha() { return fecha; }
    public void setFecha(LocalDate fecha) { this.fecha = fecha; }
    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }
    public int getKilometraje() { return kilometraje; }
    public void setKilometraje(int kilometraje) { this.kilometraje = kilometraje; }

    @Override
    public String toString() {
        return "Mantenimiento{" + "fecha=" + fecha + ", descripcion='" + descripcion + '\'' + ", kilometraje=" + kilometraje + '}';
    }
}

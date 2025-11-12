package com.myorg.vehiculos;

import java.util.ArrayList;
import java.util.List;

public class Vehiculo {
    private String id;
    private String marca;
    private String modelo;
    private int anio;

    private Motor motor;
    private Transmision transmision;
    private Chasis chasis;
    private SistemaElectrico sistemaElectrico;
    private SistemaFrenos sistemaFrenos;
    private RegistroVehicular registro;

    private List<Neumatico> neumaticos = new ArrayList<>();
    private List<Sensor> sensores = new ArrayList<>();
    private List<Mantenimiento> mantenimientos = new ArrayList<>();

    public Vehiculo(String id, String marca, String modelo, int anio) {
        this.id = id;
        this.marca = marca;
        this.modelo = modelo;
        this.anio = anio;
    }

    // getters y setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getMarca() { return marca; }
    public void setMarca(String marca) { this.marca = marca; }
    public String getModelo() { return modelo; }
    public void setModelo(String modelo) { this.modelo = modelo; }
    public int getAnio() { return anio; }
    public void setAnio(int anio) { this.anio = anio; }

    public Motor getMotor() { return motor; }
    public void setMotor(Motor motor) { this.motor = motor; }
    public Transmision getTransmision() { return transmision; }
    public void setTransmision(Transmision transmision) { this.transmision = transmision; }
    public Chasis getChasis() { return chasis; }
    public void setChasis(Chasis chasis) { this.chasis = chasis; }
    public SistemaElectrico getSistemaElectrico() { return sistemaElectrico; }
    public void setSistemaElectrico(SistemaElectrico sistemaElectrico) { this.sistemaElectrico = sistemaElectrico; }
    public SistemaFrenos getSistemaFrenos() { return sistemaFrenos; }
    public void setSistemaFrenos(SistemaFrenos sistemaFrenos) { this.sistemaFrenos = sistemaFrenos; }
    public RegistroVehicular getRegistro() { return registro; }
    public void setRegistro(RegistroVehicular registro) { this.registro = registro; }

    // colecciones
    public void agregarNeumatico(Neumatico n) { neumaticos.add(n); }
    public void removerNeumatico(Neumatico n) { neumaticos.remove(n); }
    public List<Neumatico> getNeumaticos() { return neumaticos; }

    public void agregarSensor(Sensor s) { sensores.add(s); }
    public List<Sensor> getSensores() { return sensores; }

    public void programarMantenimiento(Mantenimiento m) { mantenimientos.add(m); }
    public List<Mantenimiento> getMantenimientos() { return mantenimientos; }

    public void imprimirFicha() {
        System.out.println("=== Ficha Vehículo ===");
        System.out.println("ID: " + id + " | " + marca + " " + modelo + " - " + anio);
        System.out.println(motor != null ? motor : "Motor: no asignado");
        System.out.println(transmision != null ? transmision : "Transmision: no asignada");
        System.out.println(chasis != null ? chasis : "Chasis: no asignado");
        System.out.println(sistemaElectrico != null ? sistemaElectrico : "Sistema electrico: no asignado");
        System.out.println(sistemaFrenos != null ? sistemaFrenos : "Sistema frenos: no asignado");
        System.out.println(registro != null ? registro : "Registro: no asignado");
        System.out.println("Neumáticos: " + neumaticos);
        System.out.println("Sensores: " + sensores);
        System.out.println("Mantenimientos: " + mantenimientos);
    }

    @Override
    public String toString() {
        return "Vehiculo{" + "id='" + id + '\'' + ", marca='" + marca + '\'' + ", modelo='" + modelo + '\'' + ", anio=" + anio + '}';
    }
}


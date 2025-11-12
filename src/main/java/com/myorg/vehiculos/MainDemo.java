package com.myorg.vehiculos;

import java.time.LocalDate;

public class MainDemo {
    public static void main(String[] args) {
        Motor motor = new Motor("Gasolina", 2.0, 150);
        Transmision transmision = new Transmision("Automática", 6, "FWD");
        Chasis chasis = new Chasis("Monocasco", 4.5, 1.8, 1400);
        SistemaElectrico electrico = new SistemaElectrico("12V - 60Ah", true, true);
        SistemaFrenos frenos = new SistemaFrenos("Disco", true, "Bueno");
        RegistroVehicular registro = new RegistroVehicular("ABC-123", "Juan Pérez", LocalDate.of(2023, 6, 1));

        Vehiculo v = new Vehiculo("V-0001", "Toyota", "Corolla", 2021);
        v.setMotor(motor);
        v.setTransmision(transmision);
        v.setChasis(chasis);
        v.setSistemaElectrico(electrico);
        v.setSistemaFrenos(frenos);
        v.setRegistro(registro);

        v.agregarNeumatico(new Neumatico("Michelin", "205/55 R16", 32.0, true));
        v.agregarNeumatico(new Neumatico("Michelin", "205/55 R16", 32.0, true));
        v.agregarNeumatico(new Neumatico("Michelin", "205/55 R16", 31.5, true));
        v.agregarNeumatico(new Neumatico("Michelin", "205/55 R16", 31.0, true));

        v.agregarSensor(new Sensor("Velocidad", 0.0));
        v.agregarSensor(new Sensor("Temperatura Motor", 26.3));
        v.agregarSensor(new Sensor("Presion Aceite", 3.2));

        v.programarMantenimiento(new Mantenimiento(LocalDate.of(2024, 1, 10), "Cambio de aceite y filtro", 15000));
        v.programarMantenimiento(new Mantenimiento(LocalDate.of(2024, 7, 5), "Revisión frenos", 30000));

        v.imprimirFicha();

        Neumatico primer = v.getNeumaticos().get(0);
        System.out.println("Presión anterior primer neumático: " + primer.getPresion());
        primer.setPresion(33.0);
        System.out.println("Presión actualizada primer neumático: " + primer.getPresion());
    }
}


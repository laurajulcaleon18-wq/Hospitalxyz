package com.mycompany.hospitalxyz;

import java.util.Arrays;

public class Hospitalxyz {
    public static void main(String[] args) {
        Paciente paciente1 = new Paciente(
            "Juan Pérez López",
            "DNI",
            "12345678",
            "1985-06-15",
            "O+",
            Arrays.asList("Penicilina", "Frutos secos"),
            "juan.perez@email.com",
            "987654321"
        );
        System.out.println("=== Paciente 1 ===");
        System.out.println("Resultado validarIdentidad(): " + paciente1.validarIdentidad());
        paciente1.actualizarContacto("nuevo.correo@email.com", "912345678");
        System.out.println("Resultado actualizarContacto(): Correo = " + paciente1.getCorreo() +
                           ", Teléfono = " + paciente1.getTelefono());
        System.out.println("Resultado emitirAlertaMedica():");
        paciente1.emitirAlertaMedica();

        Paciente paciente2 = new Paciente(
            "María López",
            "DNI",
            "87654321",
            "1990-01-01",
            "A+",
            Arrays.asList("Polen"),
            "correo_invalido",
            "12345"
        );
        System.out.println("\n=== Paciente 2 ===");
        System.out.println("Resultado validarIdentidad(): " + paciente2.validarIdentidad());
        paciente2.actualizarContacto("correo_invalido", "12345");
        System.out.println("Resultado actualizarContacto(): Correo = " + paciente2.getCorreo() +
                           ", Teléfono = " + paciente2.getTelefono());
        System.out.println("Resultado emitirAlertaMedica():");
        paciente2.emitirAlertaMedica();

        Paciente paciente3 = new Paciente(
            "Carlos Gómez",
            "DNI",
            "11223344",
            "2000-12-12",
            "",
            Arrays.asList(),
            "carlos.gomez@email.com",
            "987654321"
        );
        System.out.println("\n=== Paciente 3 ===");
        System.out.println("Resultado validarIdentidad(): " + paciente3.validarIdentidad());
        paciente3.actualizarContacto("carlos.gomez@email.com", "987654321");
        System.out.println("Resultado actualizarContacto(): Correo = " + paciente3.getCorreo() +
                           ", Teléfono = " + paciente3.getTelefono());
        System.out.println("Resultado emitirAlertaMedica():");
        paciente3.emitirAlertaMedica();
    }
}

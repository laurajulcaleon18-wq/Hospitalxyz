package com.mycompany.hospitalxyz;

import java.util.List;
import java.util.ArrayList;

public class Paciente {
    private String nombreCompleto;
    private String tipoDocumento;
    private String numeroIdentificacion;
    private String fechaNacimiento;
    private String tipoSangre;
    private List<String> alergias;
    private String correo;
    private String telefono;

    public Paciente(String nombreCompleto, String tipoDocumento, String numeroIdentificacion,
                    String fechaNacimiento, String tipoSangre, List<String> alergias,
                    String correo, String telefono) {
        this.nombreCompleto = nombreCompleto;
        this.tipoDocumento = tipoDocumento;
        this.numeroIdentificacion = numeroIdentificacion;
        this.fechaNacimiento = fechaNacimiento;
        this.tipoSangre = tipoSangre;
        this.alergias = (alergias != null) ? alergias : new ArrayList<>();
        this.correo = correo;
        this.telefono = telefono;
    }

    public boolean validarIdentidad() {
        return numeroIdentificacion != null && numeroIdentificacion.length() >= 8;
    }

    public void actualizarContacto(String correo, String telefono) {
        if (correo != null && correo.contains("@")) {
            this.correo = correo;
        } else {
            System.out.println("Correo inválido");
        }
        if (telefono != null && telefono.length() == 9) {
            this.telefono = telefono;
        } else {
            System.out.println("Teléfono inválido");
        }
    }

    public void emitirAlertaMedica() {
        if (tipoSangre == null || tipoSangre.isEmpty()) {
            System.out.println("ALERTA: Tipo de sangre no registrado");
        }
        if (alergias == null || alergias.isEmpty()) {
            System.out.println("ALERTA: No se han registrado alergias");
        }
    }

    public String getCorreo() { return correo; }
    public String getTelefono() { return telefono; }
}

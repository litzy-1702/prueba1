package com.prueba.paciente.Model;

import java.time.LocalDate;

import jakarta.validation.constraints.NotBlank;

import lombok.Data;


@Data


public class Paciente {

    @NotBlank(message = "El nombre es obligatorio")
    private String nombre;

    @NotBlank(message = "El rut es obligatorio")
    private String rut;
    private int edad;
    private String tipoAtencion;
    private String estadoSolicitud;
    private LocalDate fechaIngreso;
    private int nivelPrioridad;

}

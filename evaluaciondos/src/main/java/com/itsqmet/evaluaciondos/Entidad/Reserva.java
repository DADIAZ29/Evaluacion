package com.itsqmet.evaluaciondos.Entidad;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDate;

@Data
@Entity
public class Reserva {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String descripcion;
    private LocalDate fecha;
    private Double precio;

    @ManyToOne
    @JoinColumn (name = "idInstalacion")
    private Instalacion instalacion;

    @ManyToOne
    @JoinColumn (name = "idUsuario")
    private Usuario usuario;

}

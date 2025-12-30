package com.itsqmet.evaluaciondos.Entidad;

import jakarta.persistence.*;
import lombok.Data;

import java.util.List;

@Data
@Entity
public class Instalacion {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nombre;
    private int capacidad;
    private String descripción;

    @OneToMany(mappedBy = "instalacion",cascade = CascadeType.ALL)
    private List<Reserva> reservas;

}

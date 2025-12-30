package com.itsqmet.evaluaciondos.Servicio;

import com.itsqmet.evaluaciondos.Entidad.Reserva;
import com.itsqmet.evaluaciondos.Repositorio.ReservaRepositorio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
@Service
public class ReservaServicio {
    @Autowired
    private ReservaRepositorio reservaRepositorio;

    public List<Reserva> mostrarReservas(){

        return reservaRepositorio.findAll();
    }

    public List<Reserva> buscarReservaFecha(LocalDate buscarFecha){
        if(buscarFecha==null){
            return reservaRepositorio.findAll();
        }else{
            return reservaRepositorio.findByFecha(buscarFecha);
        }
    }

    public Optional<Reserva> buscarReservaId(Long id){

        return reservaRepositorio.findById(id);
    }

    public void guardarReserva(Reserva reserva) {
        reservaRepositorio.save(reserva);
    }

    public void eliminarReserva(Long id){

        reservaRepositorio.deleteById(id);
    }
}

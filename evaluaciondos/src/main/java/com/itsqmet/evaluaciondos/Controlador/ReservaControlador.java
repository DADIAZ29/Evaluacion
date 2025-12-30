package com.itsqmet.evaluaciondos.Controlador;

import com.itsqmet.evaluaciondos.Entidad.Reserva;
import com.itsqmet.evaluaciondos.Servicio.InstalacionServicio;
import com.itsqmet.evaluaciondos.Servicio.ReservaServicio;
import com.itsqmet.evaluaciondos.Servicio.UsuarioServicio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/reservas")
public class ReservaControlador {

    @Autowired
    private ReservaServicio reservaServicio;
    @Autowired
    private UsuarioServicio usuarioServicio;
    @Autowired
    private InstalacionServicio instalacionServicio;

    @GetMapping
    public String listar(Model model) {
        model.addAttribute("reservas", reservaServicio.mostrarReservas());
        return "reserva/listaReservas";
    }

    @GetMapping("/form")
    public String formulario(Model model) {
        model.addAttribute("reserva", new Reserva());
        model.addAttribute("usuarios", usuarioServicio.listarUsuarios());
        model.addAttribute("instalaciones", instalacionServicio.mostrarInstalaciones());
        return "reserva/formReserva";
    }

    @PostMapping("/guardar")
    public String guardar(@ModelAttribute Reserva reserva) {
        reservaServicio.guardarReserva(reserva);
        return "redirect:/reservas";
    }

    @GetMapping("/editar/{id}")
    public String editar(@PathVariable Long id, Model model) {
        model.addAttribute("reserva", reservaServicio.buscarReservaId(id).orElse(null));
        model.addAttribute("usuarios", usuarioServicio.listarUsuarios());
        model.addAttribute("instalaciones", instalacionServicio.mostrarInstalaciones());
        return "reserva/formReserva";
    }

    @GetMapping("/eliminar/{id}")
    public String eliminar(@PathVariable Long id) {
        reservaServicio.eliminarReserva(id);
        return "redirect:/reservas";
    }

}

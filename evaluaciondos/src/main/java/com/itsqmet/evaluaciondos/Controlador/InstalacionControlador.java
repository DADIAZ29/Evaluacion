package com.itsqmet.evaluaciondos.Controlador;

import com.itsqmet.evaluaciondos.Entidad.Instalacion;
import com.itsqmet.evaluaciondos.Servicio.InstalacionServicio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/instalaciones")
public class InstalacionControlador {
    @Autowired
    private InstalacionServicio instalacionServicio;

    @GetMapping
    public String listar(Model model) {
        model.addAttribute("instalaciones", instalacionServicio.mostrarInstalaciones());
        return "instalacion/listaInstalaciones";
    }

    @GetMapping("/form")
    public String formulario(Model model) {
        model.addAttribute("instalacion", new Instalacion());
        return "instalacion/formInstalacion";
    }

    @PostMapping("/guardar")
    public String guardar(@ModelAttribute Instalacion instalacion) {
        instalacionServicio.guardarInstalacion(instalacion);
        return "/instalaciones";
    }

    @GetMapping("/editar/{id}")
    public String editar(@PathVariable Long id, Model model) {
        model.addAttribute("instalacion", instalacionServicio.buscarInstalacionId(id).orElse(null));
        return "instalacion/formInstalacion";
    }

    @GetMapping("/eliminar/{id}")
    public String eliminar(@PathVariable Long id) {
        instalacionServicio.eliminarInstalacion(id);
        return "/instalaciones";
    }

}

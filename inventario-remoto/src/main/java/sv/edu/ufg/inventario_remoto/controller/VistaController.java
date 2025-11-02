package sv.edu.ufg.inventario_remoto.controller;

import ch.qos.logback.core.model.Model;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class VistaController {

    // Redirige la raíz al listado de productos
    @GetMapping("/")
    public String redirigirAlInicio() {
        return "redirect:/productos";
    }

}

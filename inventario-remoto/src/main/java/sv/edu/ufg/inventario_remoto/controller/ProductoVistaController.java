package sv.edu.ufg.inventario_remoto.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import sv.edu.ufg.inventario_remoto.model.Producto;
import sv.edu.ufg.inventario_remoto.service.ProductoService;

import java.util.List;

@Controller
@RequestMapping("/productos")
public class ProductoVistaController {

    @Autowired
    private ProductoService productoService;

    @GetMapping
    public String listarProductos(Model model) {
        List<Producto> productos = productoService.obtenerTodos();
        model.addAttribute("productos", productos);
        model.addAttribute("titulo", "Listado de Productos");
        return "index"; // ✅ Muestra la plantilla index.html directamente
    }

    @GetMapping("/nuevo")
    public String nuevoProducto(Model model) {
        model.addAttribute("producto", new Producto());
        model.addAttribute("titulo", "Nuevo Producto");
        return "form"; // ✅ Muestra el formulario
    }

    @PostMapping("/guardar")
    public String guardarProducto(@ModelAttribute Producto producto) {
        productoService.guardar(producto);
        return "redirect:/productos"; // ✅ Redirige al listado
    }

    @GetMapping("/editar/{id}")
    public String editarProducto(@PathVariable Long id, Model model) {
        Producto producto = productoService.obtenerPorId(id).orElse(new Producto());
        model.addAttribute("producto", producto);
        model.addAttribute("titulo", "Editar Producto");
        return "form";
    }

    @GetMapping("/eliminar/{id}")
    public String eliminarProducto(@PathVariable Long id) {
        productoService.eliminar(id);
        return "redirect:/productos";
    }

    @GetMapping("/buscar")
    public String buscar(@RequestParam("keyword") String keyword, Model model) {
        List<Producto> productos = productoService.buscarGeneral(keyword);
        model.addAttribute("productos", productos);
        model.addAttribute("titulo", "Resultados de búsqueda");
        return "index";
    }
}

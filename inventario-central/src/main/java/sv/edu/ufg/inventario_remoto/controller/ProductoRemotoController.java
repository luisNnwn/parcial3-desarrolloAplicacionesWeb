package sv.edu.ufg.inventario_remoto.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import sv.edu.ufg.inventario_remoto.model.Producto;
import sv.edu.ufg.inventario_remoto.service.ProductoService;

import java.util.List;

@RestController
@RequestMapping("/api/remoto/productos")
@CrossOrigin(origins = "*")
public class ProductoRemotoController {

    private final ProductoService productoService;

    public ProductoRemotoController(ProductoService productoService) {
        this.productoService = productoService;
    }

    @PostMapping
    public ResponseEntity<Producto> recibirProducto(@RequestBody Producto producto) {
        // ⚙️ Ignoramos el ID recibido para evitar conflictos de actualización
        // (así siempre se crea un nuevo registro en el servidor central)
        producto.setId(null);

        Producto guardado = productoService.guardar(producto);
        System.out.println("✅ Producto sincronizado en el servidor central: " + guardado.getNombre());

        return ResponseEntity.ok(guardado);
    }

    @GetMapping
    public List<Producto> listar() {
        return productoService.obtenerTodos();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Producto> obtener(@PathVariable Long id) {
        return productoService.obtenerPorId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
}

package sv.edu.ufg.inventario_remoto.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import sv.edu.ufg.inventario_remoto.model.Producto;
import sv.edu.ufg.inventario_remoto.repository.ProductoRepository;
import sv.edu.ufg.inventario_remoto.remote.SincronizacionRemotaService;

import java.util.List;
import java.util.Optional;

@Service
public class ProductoService {

    @Autowired
    private ProductoRepository productoRepository;

    @Autowired
    private SincronizacionRemotaService sincronizaciónRemotaService;

    //metodo para mostrar todos los productos
    public List<Producto> obtenerTodos() {
        return productoRepository.findAll();
    }

    //para enconetrar por el ID
    public Optional<Producto> obtenerPorId(Long id) {
        return productoRepository.findById(id);
    }

    //pa guardar o actualizar los productos
    public Producto guardar(Producto producto) {
        Producto guardado = productoRepository.save(producto);
        try {
            sincronizaciónRemotaService.enviarProducto(guardado);
        } catch (Exception e) {
            System.err.println("Error en sincronización: " + e.getMessage());
        }
        return guardado;
    }

    //para eliminar los productos
    public void eliminar(Long id) {
        productoRepository.deleteById(id);
    }

    //para buscar por el nombre
    public List<Producto> buscarPorNombre(String nombre) {
        return productoRepository.findByNombreContainingIgnoreCase(nombre);
    }

    //para buscar por la categoria
    public List<Producto> buscarPorCategoria(String categoria) {
        return productoRepository.findByCategoriaContainingIgnoreCase(categoria);
    }

    //para buscar en un rango de precios
    public List<Producto> buscarPorRangoPrecio(Double min, Double max) {
        return productoRepository.findByPrecioBetween(min, max);
    }

    //para buscar ya sea el nombre o la categoria
    //busqueda mixta
    public List<Producto> buscarGeneral(String keyword) {
        return productoRepository.buscarPorNombreOCategoria(keyword);
    }
}


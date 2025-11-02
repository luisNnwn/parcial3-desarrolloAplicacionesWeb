package sv.edu.ufg.inventario_remoto.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import sv.edu.ufg.inventario_remoto.model.Producto;
import java.util.List;

public interface ProductoRepository extends JpaRepository<Producto, Long> {

    //esto es para la búsqueda por nombre
    List<Producto> findByNombreContainingIgnoreCase(String nombre);

    //esto para buscar por categoria
    List<Producto> findByCategoriaContainingIgnoreCase(String categoria);

    //buscar por rango de precios
    List<Producto> findByPrecioBetween(Double min, Double max);

    //busaqueda avanzada sea para nombre o categoria
    @Query("SELECT p FROM Producto p WHERE LOWER(p.nombre) LIKE LOWER(CONCAT('%', :keyword, '%')) " +
            "OR LOWER(p.categoria) LIKE LOWER(CONCAT('%', :keyword, '%'))")
    List<Producto> buscarPorNombreOCategoria(String keyword);



}

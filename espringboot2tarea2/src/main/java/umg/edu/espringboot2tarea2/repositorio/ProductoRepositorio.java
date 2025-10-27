package umg.edu.espringboot2tarea2.repositorio;

import umg.edu.espringboot2tarea2.entidad.Producto;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductoRepositorio extends JpaRepository<Producto, Long> {
}
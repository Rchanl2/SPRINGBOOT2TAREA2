package umg.edu.espringboot2tarea2.servicio;

import umg.edu.espringboot2tarea2.entidad.Producto;
import umg.edu.espringboot2tarea2.repositorio.ProductoRepositorio;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProductoServicio {

    private final ProductoRepositorio repositorio;

    public ProductoServicio(ProductoRepositorio repositorio) {
        this.repositorio = repositorio;
    }

    public List<Producto> listar() {
        return repositorio.findAll();
    }

    public Optional<Producto> obtenerPorId(Long id) {
        return repositorio.findById(id);
    }

    public Producto guardar(Producto producto) {
        return repositorio.save(producto);
    }

    public Producto actualizar(Long id, Producto datos) {
        return repositorio.findById(id).map(p -> {
            p.setNombre(datos.getNombre());
            p.setPrecio(datos.getPrecio());
            p.setCarne(datos.isCarne());
            p.setTipoCarne(datos.getTipoCarne());
            return repositorio.save(p);
        }).orElseThrow();
    }

    public void eliminar(Long id) {
        repositorio.deleteById(id);
    }
}
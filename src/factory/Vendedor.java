package factory;

import domain.Producto;
import java.util.ArrayList;
import java.util.List;

public class Vendedor extends Usuario {
    private String nombreTienda;
    private List<Producto> productos = new ArrayList<>();

    @Override
    public List<String> obtenerPermisos() {
        return List.of("GESTIONAR_PRODUCTOS", "VER_VENTAS", "GESTIONAR_INVENTARIO");
    }

    @Override
    public String obtenerTablero() {
        return "/dashboard/vendedor";
    }
    
    @Override
    public String obtenerRol() {
        return "Vendedor";
    }
    
    public void agregarProducto(Producto producto) {
        this.productos.add(producto);
    }
    
    public void actualizarProducto(Producto producto) {
        System.out.println("Producto " + producto.obtenerId() + " actualizado.");
    }
}
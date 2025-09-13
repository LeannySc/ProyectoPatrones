package factory;

import domain.Pedido;
import domain.Producto;
import java.util.List;
import java.util.ArrayList;

public class Comprador extends Usuario {
    private String direccionEnvio;
    private List<Pedido> historialPedidos = new ArrayList<>();
    
    @Override
    public List<String> obtenerPermisos() {
        return List.of("VER_PRODUCTOS", "COMPRAR", "VER_HISTORIAL");
    }

    @Override
    public String obtenerTablero() {
        return "/dashboard/comprador";
    }
    
    @Override
    public String obtenerRol() {
        return "Comprador";
    }
    
    public void agregarAlCarrito(Producto producto) {
        System.out.println("Producto " + producto.obtenerNombre() + " agregado al carrito.");
    }

    public Pedido finalizarCompra() {
        System.out.println("Compra finalizada.");
        return new Pedido(100.0f); // Monto de ejemplo
    }

    public List<Pedido> verHistorialPedidos() {
        return historialPedidos;
    }
}
package domain;

import java.util.ArrayList;
import java.util.List;

public class Pedido {
    private int idPedido;
    private float montoTotal;
    private String estado;
    private List<String> elementos = new ArrayList<>(); // Simplificado a una lista de nombres

    public Pedido(float montoTotal) {
        this.montoTotal = montoTotal;
        this.estado = "PENDIENTE";
    }

    public float getMontoTotal() {
        return montoTotal;
    }
    
    public float obtenerMontoTotal() {
        return montoTotal;
    }

    public void actualizarEstado(String estado) {
        this.estado = estado;
        System.out.println("Estado del pedido " + idPedido + " actualizado a: " + estado);
    }
    
    public List<String> obtenerElementos() {
        return elementos;
    }
}
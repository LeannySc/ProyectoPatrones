package domain;

public class Producto {
    private int id;
    private String nombre;
    private float precio;
    private String categoria;

    public Producto(int id, String nombre, float precio, String categoria) {
        this.id = id;
        this.nombre = nombre;
        this.precio = precio;
        this.categoria = categoria;
    }

    public int obtenerId() { return id; }
    public String obtenerNombre() { return nombre; }
    public float obtenerPrecio() { return precio; }
    public String obtenerCategoria() { return categoria; }
}
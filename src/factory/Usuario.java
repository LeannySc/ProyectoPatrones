package factory;

import java.util.Date;
import java.util.List;

public abstract class Usuario {
    protected int id;
    protected String correo;
    protected String contrasena;
    protected String nombre;
    protected Date fechaCreacion;

    public abstract List<String> obtenerPermisos();
    public abstract String obtenerTablero();
    public abstract String obtenerRol();

    // Métodos comunes
    public boolean iniciarSesion(String contrasena) {
        return this.contrasena.equals(contrasena);
    }

    public void cerrarSesion() {
        System.out.println(nombre + " ha cerrado sesión.");
    }
    
    public void actualizarPerfil() {
        System.out.println("Perfil de " + nombre + " actualizado.");
    }

    public int obtenerId() { return id; }
    public String obtenerCorreo() { return correo; }
    public String getNombre() { return nombre; }
}
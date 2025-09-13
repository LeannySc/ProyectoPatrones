package factory;

import java.util.Date;
import java.util.Map;

public class FabricaUsuarioConcreta extends FabricaUsuario {
    /**
     * La fábrica decide qué tipo de usuario crear basándose en el parámetro 'tipo'
     */
    @Override
    public Usuario crearUsuario(String tipo, Map<String, Object> datos) {
        Usuario usuario = switch (tipo.toLowerCase()) {
            case "comprador" -> new Comprador();
            case "vendedor" -> new Vendedor();
            case "administrador" -> new Administrador();
            default -> throw new IllegalArgumentException("Tipo de usuario desconocido: " + tipo);
        };

        // Asignar datos comunes
        usuario.id = (int) datos.get("id");
        usuario.nombre = (String) datos.get("nombre");
        usuario.correo = (String) datos.get("correo");
        usuario.contrasena = "defaultPassword"; // Simulación
        usuario.fechaCreacion = new Date();
        return usuario;
    }
}
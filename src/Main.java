import domain.Pedido;
// import domain.ResultadoPago; // <- LÍNEA ANTIGUA
import strategy.ResultadoPago;   // <- LÍNEA NUEVA Y CORRECTA
import factory.*;
import singleton.*;
import strategy.*;
import java.util.List;
import java.util.Map;

public class Main {
    public static void main(String[] args) {
        System.out.println("--- DEMOSTRACIÓN PATRONES DE DISEÑO ---");

        // === 1. Singleton: Conexión y Sesión ===
        System.out.println("\n--- Singleton ---");
        ConexionBaseDatos dbConexion = ConexionBaseDatos.obtenerInstancia();
        dbConexion.conectar();
        System.out.println(dbConexion.ejecutarConsulta("SELECT * FROM usuarios"));

        GestorSesion gestorSesion = GestorSesion.obtenerInstancia();

        // === 2. Factory Method: Creación de Usuarios ===
        System.out.println("\n--- Factory Method ---");
        FabricaUsuario fabrica = new FabricaUsuarioConcreta();
        Usuario comprador = fabrica.crearUsuario("comprador", Map.of(
            "id", 1, "nombre", "Ana López", "correo", "ana@example.com"
        ));

        System.out.println("Usuario creado: " + comprador.getNombre() + " | Rol: " + comprador.obtenerRol());
        System.out.println("Permisos: " + comprador.obtenerPermisos());

        // Usar el Singleton GestorSesion
        gestorSesion.crearSesion(comprador);
        System.out.println("¿La sesión está activa? " + gestorSesion.estaSesionActiva());

        // === 3. Strategy: Procesamiento de Pagos ===
        System.out.println("\n--- Strategy ---");

        // 1. Se crea un pedido
        Pedido miPedido = new Pedido(250000.0f);
        ContextoPago contextoPago = new ContextoPago(miPedido);

        // 2. Se consultan los métodos de pago disponibles
        List<String> metodos = contextoPago.obtenerMetodosPagoDisponibles();
        System.out.println("Métodos de pago disponibles: " + metodos);

        // 3. El usuario elige un método de pago (por ejemplo, "PSE")
        String eleccionUsuario = "PSE";
        System.out.println("\nEl usuario ha seleccionado: " + eleccionUsuario);
        contextoPago.seleccionarMetodoPago(eleccionUsuario);

        // 4. Se ejecuta el pago
        ResultadoPago resultadoPSE = contextoPago.ejecutarPago();
        System.out.println("Resultado del pago: " + resultadoPSE);

        // ----- CAMBIO DE ESTRATEGIA -----

        // 5. El usuario decide cambiar el método de pago a "Nequi"
        eleccionUsuario = "Nequi";
        System.out.println("\nEl usuario cambia el método a: " + eleccionUsuario);
        contextoPago.seleccionarMetodoPago(eleccionUsuario);

        // 6. Se ejecuta el pago con la nueva estrategia
        ResultadoPago resultadoNequi = contextoPago.ejecutarPago();
        System.out.println("Resultado del pago: " + resultadoNequi);

        // === Finalizando ===
        System.out.println("\n--- Finalizando ---");
        gestorSesion.destruirSesion();
        dbConexion.desconectar();
    }
}
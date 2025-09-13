package strategy;

import java.util.Date;

public class ResultadoPago {
    private boolean exitoso;
    private String idTransaccion;
    private String mensaje;
    private Date marcaTiempo;

    public ResultadoPago(boolean exitoso, String idTransaccion, String mensaje) {
        this.exitoso = exitoso;
        this.idTransaccion = idTransaccion;
        this.mensaje = mensaje;
        this.marcaTiempo = new Date();
    }

    public boolean esExitoso() {
        return exitoso;
    }
    
    public String obtenerIdTransaccion() {
        return idTransaccion;
    }

    public String obtenerMensaje() {
        return mensaje;
    }

    @Override
    public String toString() {
        return "ResultadoPago{" +
               "exitoso=" + exitoso +
               ", idTransaccion='" + idTransaccion + '\'' +
               ", mensaje='" + mensaje + '\'' +
               ", marcaTiempo=" + marcaTiempo +
               '}';
    }
}
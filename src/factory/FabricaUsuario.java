package factory;

import java.util.Map;

public abstract class FabricaUsuario {
    public abstract Usuario crearUsuario(String tipo, Map<String, Object> datos);
}
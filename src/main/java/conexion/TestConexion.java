package conexion;

import conexion.ConexionBD;
import java.sql.Connection;

public class TestConexion {
    public static void main(String[] args) {
        try {
            Connection con = ConexionBD.getConexion();
            System.out.println("✅ Conexión exitosa");
        } catch (Exception e) {
            System.out.println("❌ Error: " + e.getMessage());
        }
    }
}
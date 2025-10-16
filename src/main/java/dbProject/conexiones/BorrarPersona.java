package dbProject.conexiones;

import dbProject.conexiones.Conexion;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class BorrarPersona {

    public static void BorrarPersona(int idperso) { // 1 usage

        Connection conectar = null;
        PreparedStatement declaracion = null;

        try {
            conectar = Conexion.getConnection();

            // Borrado de archivos en MySQL
            String sql = "delete from persona where idpersona = ?";

            declaracion = conectar.prepareStatement(sql);
            declaracion.setInt(1, idperso);

            int eliminadas = declaracion.executeUpdate();

            if (eliminadas > 0) {
                System.out.println("Persona de id: " + idperso + " Eliminada");
            } else {
                System.out.println("No se encontró ese id de persona");
            }

        } catch (SQLException e) {
            System.out.println("Error eliminando persona: " + e);

        } finally {
            try {
                if (declaracion != null) declaracion.close();
                if (conectar != null) conectar.close();
            } catch (SQLException e) {
                System.out.println(e);
            }
        }
    }

    public static void main(String[] args) {
        BorrarPersona(4);
    }
}
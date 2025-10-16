package dbProject.conexiones;

import dbProject.conexiones.Conexion;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class ActualizarPersona {

    public static void Actualizar(int idpersona,
                                  String nuevoNombre,
                                  String nuevoApellido,
                                  int nuevoCelular) {

        Connection conectar = null;
        PreparedStatement declaracion = null;

        try {
            conectar = Conexion.getConnection();

            // ACTUALIZACION DE DATOS
            String sql = "update persona set nombre=?, apellido=?, celular=? where idPersona=?";

            declaracion = conectar.prepareStatement(sql);
            declaracion.setString(1, nuevoNombre);
            declaracion.setString(2, nuevoApellido);
            declaracion.setInt(3, nuevoCelular);
            declaracion.setInt(4, idpersona);

            // ejecutar la actualizacion
            int actualiza = declaracion.executeUpdate();
            if (actualiza > 0) {
                System.out.println("Actualizacion exitosa! " + actualiza + " fila(s)");
            } else {
                System.out.println("No existe ID de ese cliente");
            }

        } catch (SQLException e) {
            System.out.println("Error de actualizacion: " + e);
        } finally {
            try {
                if (declaracion != null) declaracion.close();
                if (conectar != null) conectar.close();
            } catch (SQLException e) {
                System.out.println("Error cerrando conexión: " + e);
            }
        }
    }

    public static void main(String[] args) {
        Actualizar(4, "Ana", "Martinez", 5658888);
    }
}
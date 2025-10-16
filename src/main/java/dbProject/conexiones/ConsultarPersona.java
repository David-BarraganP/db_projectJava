package dbProject.conexiones;

import dbProject.conexiones.Conexion;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;
import java.sql.SQLException; // Agregado para completar los imports, aunque no se ve en la imagen

public class ConsultarPersona {

    public static void main(String[] args) {

        Connection conectar = null;
        Statement declaracion = null;
        ResultSet resultado = null;

        try {
            // LLAMAR LA CLASE CONEXION PARA CONECTARSE
            conectar = Conexion.getConnection();

            // CREAR LA DECLARACION
            declaracion = conectar.createStatement();

            // CREAR LA CONSULTA
            String sql = "select idpersona, nombre, apellido, celular from persona";

            // EJECUTAR LA CONSULTA
            resultado = declaracion.executeQuery(sql);

            // MOSTRAR LOS DATOS DE LA CONSULTA
            while (resultado.next()) {
                int idPersonaResultado = resultado.getInt("idpersona");
                String nombreResultado = resultado.getString("nombre");
                String apellidosResultado = resultado.getString("apellido");
                int celularResultado = resultado.getInt("celular");

                System.out.println("ID_PERSONA: " + idPersonaResultado);
                System.out.println("NOMBRES: " + nombreResultado);
                System.out.println("APELLIDOS: " + apellidosResultado);
                System.out.println("CELULAR: " + celularResultado);
                System.out.println(" "); // Espacio en blanco para separar registros
            }

        } catch (Exception e) {
            System.out.println("Error: " + e);

        } finally {
            try {
                if (resultado != null) resultado.close();
                if (declaracion != null) declaracion.close();
                if (conectar != null) conectar.close();
            } catch (SQLException e) {
                System.out.println(e);
            }
        }
    }
}

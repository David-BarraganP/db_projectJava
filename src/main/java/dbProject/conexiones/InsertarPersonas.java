package dbProject.conexiones;

import dbProject.conexiones.Conexion;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class InsertarPersonas {

    public static void InsertarPersonas(int idPersona, // 1 usage
                                        String nombre,
                                        String apellido,
                                        int celular) {

        Connection conectar = null;
        PreparedStatement declaracion = null;

        try {
            conectar = Conexion.getConnection();
            String sql = "insert into persona(idpersona, nombre, apellido, celular) values(?,?,?,?)";

            // preparar declaracion
            declaracion = conectar.prepareStatement(sql);
            declaracion.setInt(1, idPersona);
            declaracion.setString(2, nombre);
            declaracion.setString(3, apellido);
            declaracion.setInt(4, celular);

            // ejecutar la insert
            int filasInsertadas = declaracion.executeUpdate();

            if (filasInsertadas > 0) {
                System.out.println(filasInsertadas + " filas insertadas");
            }

        } catch (SQLException e) {
            System.out.println("Error insertando datos" + e);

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
        InsertarPersonas(4, "Maria", "Perez", 649873);
    }
}
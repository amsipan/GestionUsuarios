package conexion;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Conexion {
	
	private static final String URL = "jdbc:mysql://localhost:3306/sistema_personas";
	
	private static final String USER = "root";
	private static final String PASS = "221003";
	
	public static Connection conectar() throws SQLException {

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            return DriverManager.getConnection(
                URL, USER, PASS
            );

        } catch (ClassNotFoundException e) {
            throw new SQLException(
                "No se encontró el driver MySQL", e
            );
        }
    }

}

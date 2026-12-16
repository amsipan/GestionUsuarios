package clases;

import java.io.Serializable;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import conexion.Conexion;

public class Persona implements Serializable{

	private static final long serialVersionUID = 1L;
	private Integer id;
	private String cedula;
	private String apellido;
	private String nombre;
	
//	private static List<Persona> personas = null;
	
	public Persona () {}

	
	public Persona(Integer id, String cedula, String apellido, String nombre) {
		super();
		this.id = id;
		this.cedula = cedula;
		this.apellido = apellido;
		this.nombre = nombre;
	}


	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public String getCedula() {
		return cedula;
	}

	public void setCedula(String cedula) {
		this.cedula = cedula;
	}

	public String getApellido() {
		return apellido;
	}

	public void setApellido(String apellido) {
		this.apellido = apellido;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	@Override
	public String toString() {
		return "Persona [id=" + id + ", cedula=" + cedula + ", apellido=" + apellido + ", nombre=" + nombre + "]";
	}
	
	
	// Operaciones CRUD sobre Persona
	
	public static List<Persona> listar() throws SQLException {

		List<Persona> personas = new ArrayList<>();

		String query = "SELECT * FROM Persona";

		try (Connection con = Conexion.conectar();
				PreparedStatement ps = con.prepareStatement(query);
				ResultSet rs = ps.executeQuery()) {

			while (rs.next()) {

				Persona persona = new Persona();

				persona.setId(rs.getInt("id"));
				persona.setCedula(rs.getString("cedula"));
				persona.setApellido(rs.getString("apellido"));
				persona.setNombre(rs.getString("nombre"));

				personas.add(persona);
			}
		}

		return personas;
	}
	
	public static Persona getById(Integer id) throws SQLException {

		String query = "SELECT * FROM Persona WHERE id = ?";

		try (Connection con = Conexion.conectar();
				PreparedStatement ps = con.prepareStatement(query)) {

			ps.setInt(1, id);

			try (ResultSet rs = ps.executeQuery()) {

				if (rs.next()) {

					Persona persona = new Persona();

					persona.setId(rs.getInt("id"));
					persona.setCedula(rs.getString("cedula"));
					persona.setApellido(rs.getString("apellido"));
					persona.setNombre(rs.getString("nombre"));

					return persona;
				}
			}
		}

		return null;
	}
	
	public static void update(Persona p) throws SQLException {
				
		String query = "UPDATE Persona set cedula = ?, nombre = ?, apellido = ? WHERE id = ?";
		
		try (Connection con = Conexion.conectar();
				PreparedStatement ps = con.prepareStatement(query)) {

			ps.setString(1, p.getCedula());
			ps.setString(2, p.getNombre());
			ps.setString(3, p.getApellido());
			ps.setInt(4, p.getId());

			ps.executeUpdate();
		}
	}

	public static void crear(Persona p) throws SQLException {

		String query = "INSERT INTO Persona (cedula, nombre, apellido) VALUES (?, ?, ?)";

		try (Connection con = Conexion.conectar();
			PreparedStatement ps = con.prepareStatement(query)) {

			ps.setString(1, p.getCedula());
			ps.setString(2, p.getNombre());
			ps.setString(3, p.getApellido());

			ps.executeUpdate();
		}
	}
	
	public static void eliminar(Integer id) throws SQLException {

		String query = "DELETE FROM Persona WHERE id = ?";

		try (Connection con = Conexion.conectar();
				PreparedStatement ps = con.prepareStatement(query)) {

			ps.setInt(1, id);
			ps.executeUpdate();
		}
	}
}

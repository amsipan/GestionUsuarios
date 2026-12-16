package clases;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

@WebServlet("/ActualizarPersona")
public class ActualizarPersona extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    public ActualizarPersona() {
        super();
    }

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// 1.- Obtener los parámetros (si me los envían)
		
		Integer id = Integer.parseInt(request.getParameter("id"));
		
		
		// 2.- Hablo con el modelo para obtener los datos (si los necesito)
			
		Persona enviada = null;
		try {
			enviada = Persona.getById(id);
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
			
		// 3.- Envío los datos a la vista
		
		if (enviada != null) {
			request.setAttribute("persona", enviada);
			request.getRequestDispatcher("actualizar.jsp").forward(request, response);
		}
		
			
			
		
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		// 1.- Obtener los parámetros (si me los envían)
		
		String id = request.getParameter("id");
		String cedula = request.getParameter("cedula");
		String nombre = request.getParameter("nombre");
		String apellido = request.getParameter("apellido");
		
		Persona personaPorActualizar = new Persona (Integer.parseInt(id), cedula, apellido, nombre);
		
		// 2.- Hablo con el modelo para obtener los datos (si los necesito)
		
		try {
			Persona.update(personaPorActualizar);
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		// 3.- Envío los datos a la vista
		
		response.sendRedirect("listar"); // Este listar corresponde el servlet GestionUsuarios que tiene /listar no al jsp
		
	}

}

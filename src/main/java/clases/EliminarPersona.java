package clases;

import java.io.IOException;
import java.sql.SQLException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/EliminarPersona")
public class EliminarPersona extends HttpServlet {

	private static final long serialVersionUID = 1L;

	// GET: muestra la persona y pide confirmación
	@Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

		// 1.- Obtener los parámetros (si me los envían)

		Integer id = leerId(request);

		if (id == null) {
			response.sendRedirect(request.getContextPath() + "/listar");
			return;
		}

		// 2.- Hablo con el modelo para obtener los datos (si los necesito)

		Persona enviada;

		try {
			enviada = Persona.getById(id);
		} catch (SQLException e) {
			throw new ServletException("Error al consultar la persona", e);
		}

		if (enviada == null) {
			response.sendError(HttpServletResponse.SC_NOT_FOUND);
			return;
		}

		// 3.- Envío los datos a la vista

		request.setAttribute("persona", enviada);
		request.getRequestDispatcher("/eliminar.jsp").forward(request, response);
	}

	// POST: elimina a la persona
	@Override
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

		// 1.- Obtener los parámetros (si me los envían)

		Integer id = leerId(request);

		// 2.- Hablo con el modelo para eliminar a la persona

		if (id != null) {
			try {
				Persona.eliminar(id);
			} catch (SQLException e) {
				throw new ServletException("Error al eliminar la persona", e);
			}
		}

		// 3.- Regreso al listado (servlet GestionUsuarios, no el jsp)

		response.sendRedirect(request.getContextPath() + "/listar");
	}

	// Devuelve el id enviado, o null si falta o no es un número
	private static Integer leerId(HttpServletRequest request) {
		try {
			return Integer.valueOf(request.getParameter("id"));
		} catch (NumberFormatException e) {
			return null;
		}
	}
}

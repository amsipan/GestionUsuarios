//package clases;
//
//import jakarta.servlet.ServletException;
//import jakarta.servlet.annotation.WebServlet;
//import jakarta.servlet.http.HttpServlet;
//import jakarta.servlet.http.HttpServletRequest;
//import jakarta.servlet.http.HttpServletResponse;
//import java.io.IOException;
//
//@WebServlet("/EliminarPersona")
//public class EliminarPersona extends HttpServlet {
//	private static final long serialVersionUID = 1L;
//
//	public EliminarPersona() {
//		super();
//		// TODO Auto-generated constructor stub
//	}
//
//	protected void doGet(HttpServletRequest request, HttpServletResponse response)
//			throws ServletException, IOException {
//		// 1.- Obtener los parámetros (si me los envían)
//
//		Integer id = Integer.parseInt(request.getParameter("id"));
//
//		// 2.- Hablo con el modelo para obtener los datos (si los necesito)
//
//		Persona enviada = Persona.getById(id);
//
//		// 3.- Envío los datos a la vista
//
//		request.setAttribute("persona", enviada);
//		request.getRequestDispatcher("eliminar.jsp").forward(request, response);
//
//	}
//
//	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
//		// 1.- Obtener los parámetros (si me los envían)
//
//		Integer id = Integer.parseInt(request.getParameter("id"));
//
//		// 2.- Hablo con el modelo para obtener los datos (si los necesito)
//
//		Persona.eliminar(id);
//
//		// 3.- Envío los datos a la vista
//
//		response.sendRedirect("listar"); // Este listar corresponde el servlet GestionUsuarios que tiene /listar no al
//											// jsp
//	}
//
//}

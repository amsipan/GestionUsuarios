<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Gestión de Usuarios - Eliminar</title>
</head>
<body>
	<h1>Gestión de Usuarios - Eliminar</h1>

	<p>Confirma que quieres eliminar a esta persona. Esta acción no se puede deshacer.</p>

	<form method="POST" action="EliminarPersona">
		<input type="hidden" name="id" value="${persona.id}">

		<p>Id: ${persona.id}</p>
		<p>Cédula: <c:out value="${persona.cedula}"/></p>
		<p>Nombre: <c:out value="${persona.nombre}"/></p>
		<p>Apellido: <c:out value="${persona.apellido}"/></p>

		<a href="listar">Cancelar</a>
		<input type="submit" value="Eliminar">
	</form>
</body>
</html>

<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core"%>


<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Gestión de Usuarios - Eliminar</title>
</head>
<body>
<h1> Gestión de Usuarios - Eliminar</h1>

<form method="POST" action="EliminarPersona">
	<label for="id">Id: </label>
	<input type="text" id="id" name="id" value="${persona.id}" readonly><br><br>
	
	<label for="cedula">Cédula: </label>
	<input type="text" id="cedula" name="cedula" value="<c:out value='${persona.cedula}'/>" readonly> <br><br>
	
	<label for="nombre">Nombre: </label>
	<input type="text" id="nombre" name="nombre" value="<c:out value='${persona.nombre}'/>" readonly> <br><br>
	
	<label for="apellido">Apellido: </label>
	<input type="text" id="apellido" name="apellido" value="<c:out value='${persona.apellido}'/>" readonly> <br><br>
	
	<input type="submit" value="Eliminar">
	
	<a href="listar"> Cancelar </a>
</form>
</body>
</html>

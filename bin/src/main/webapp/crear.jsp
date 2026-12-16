<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Crear Persona</title>
</head>
<body>

    <h1>Gestión de Usuarios - Crear</h1>

    <form method="POST" action="CrearPersona">

        <label for="cedula">Cédula: </label>
        <input type="text" id="cedula" name="cedula"
               maxlength="10" required>
        <br><br>

        <label for="nombre">Nombre: </label>
        <input type="text" id="nombre" name="nombre"
               maxlength="50" required>
        <br><br>

        <label for="apellido">Apellido: </label>
        <input type="text" id="apellido" name="apellido"
               maxlength="50" required>
        <br><br>

        <input type="submit" value="Guardar">

        <a href="listar">Cancelar</a>

    </form>

</body>
</html>
# Gestión de usuarios

Aplicación web en Java para crear, listar, editar y eliminar personas en MySQL.

## Dependencia de MySQL en el pom.xml

MySQL Connector/J es el controlador JDBC que usa `Conexion.java` para conectarse a MySQL. Maven descarga el controlador y lo incluye en el archivo WAR que se despliega en Tomcat.

El [pom.xml](pom.xml) ya incluye la versión que usa el proyecto. Si estás configurando el proyecto desde cero, coloca este bloque una sola vez dentro de `<dependencies>`, junto a las demás dependencias y antes de `</dependencies>`.

```xml
<dependency>
    <groupId>com.mysql</groupId>
    <artifactId>mysql-connector-j</artifactId>
    <version>9.1.0</version>
</dependency>
```

En Eclipse, guarda el POM, haz clic derecho sobre el proyecto y selecciona **Maven → Update Project… → OK**. Al expandir **Maven Dependencies**, deberías ver `mysql-connector-j-9.1.0.jar`.

## Preparar la base de datos y Tomcat

1. Inicia MySQL. En una instalación nueva, abre [sql/personas.sql](sql/personas.sql) en MySQL Workbench y ejecuta el script completo. Si ya tienes la tabla `sistema_personas.Persona`, puedes usarla directamente.
2. Revisa la URL, el usuario y la contraseña en [Conexion.java](src/main/java/conexion/Conexion.java). La URL configurada es `jdbc:mysql://localhost:3306/sistema_personas`. La cuenta necesita permisos de lectura y escritura sobre la tabla.
3. En Eclipse, configura el proyecto y el servidor Tomcat 10.1 con JDK 25. Haz clic derecho sobre el proyecto y selecciona **Run As → Run on Server**. Elige Tomcat e inicia la aplicación.

## Probar desde el navegador

1. Abre [el listado de personas](http://localhost:8080/GestionUsuarios/listar). Si Tomcat usa otro puerto, ajusta el enlace. Debe aparecer una tabla con las columnas ID, Cédula, Nombre y Apellido. Si la base está vacía, verás los encabezados sin filas.
2. Pulsa **Nueva Persona**, ingresa una cédula de prueba que aún no exista, un nombre y un apellido. Pulsa **Guardar** y comprueba que la nueva fila aparece en el listado. La columna `cedula` es única y admite hasta 10 caracteres.
3. Para verificar que los datos se guardaron en MySQL, ejecuta esta consulta en Workbench y sustituye el texto entre comillas por la cédula de la prueba.

   ```sql
   SELECT id, cedula, nombre, apellido
   FROM sistema_personas.Persona
   WHERE cedula = 'TU_CEDULA';
   ```

4. En el listado, pulsa **Editar** sobre esa misma fila, cambia el nombre y guarda. Repite la consulta para comprobar el cambio. Para terminar, pulsa **Eliminar** sobre el registro de prueba y confirma. La misma consulta debe devolver cero filas.

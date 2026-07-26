# 💎 Belleza Total

## Sistema de Gestión de Joyas

Proyecto desarrollado como evidencia de formación del SENA utilizando Java Web.

## Tecnologías utilizadas

- Java JDK 17
- JSP
- Servlets
- Apache Maven
- MySQL
- JDBC
- Bootstrap 5
- Patrón MVC
- Apache Tomcat 10

## Funcionalidades

- Registrar joyas
- Listar joyas
- Editar joyas
- Eliminar joyas
- Conexión a base de datos MySQL
- Validación de datos
- Interfaz web con Bootstrap

## Estructura del proyecto

```
src/
 ├── main/
 │   ├── java/
 │   │   ├── config/
 │   │   ├── controlador/
 │   │   ├── modelo/
 │   │   └── dao/
 │   └── webapp/
 │       ├── index.jsp
 │       ├── registrar.jsp
 │       ├── listar.jsp
 │       └── css/
```

## Base de datos

Nombre de la base de datos:

```
belleza_total
```

Tabla principal:

```
joyas
```

Campos:

- id
- nombre
- categoria
- material
- precio
- cantidad

## Cómo ejecutar el proyecto

1. Clonar el repositorio.
2. Abrir el proyecto en NetBeans.
3. Crear la base de datos en MySQL.
4. Configurar la conexión en la clase `Conexion.java`.
5. Ejecutar el proyecto con Apache Tomcat.
6. Abrir en el navegador:

```
http://localhost:8080/BellezaTotal
```

## Autor

**Viviana Gallo**

Tecnólogo en Análisis y Desarrollo de Software

SENA

## Licencia

Proyecto académico desarrollado como evidencia de aprendizaje para el SENA.

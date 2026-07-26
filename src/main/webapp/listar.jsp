<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="java.util.List"%>
<%@page import="com.bellezatotal.modelo.Joya"%>

<!DOCTYPE html>
<html lang="es">

<head>

    <meta charset="UTF-8">

    <title>Inventario de Joyas</title>

    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">

</head>

<body class="bg-light">

<div class="container mt-5">

    <div class="card shadow">

        <div class="card-header bg-primary text-white">

            <h2 class="text-center">💎 Inventario de Joyas</h2>

        </div>

        <div class="card-body">

            <div class="mb-3">

                <a href="registrar.jsp" class="btn btn-success">
                    ➕ Registrar Nueva Joya
                </a>

                <a href="index.jsp" class="btn btn-secondary">
                    🏠 Inicio
                </a>

            </div>

            <table class="table table-bordered table-hover table-striped">

                <thead class="table-dark">

                    <tr>

                        <th>ID</th>
                        <th>Nombre</th>
                        <th>Descripción</th>
                        <th>Precio</th>
                        <th>Imagen</th>
                        <th>Editar</th>
                        <th>Eliminar</th>

                    </tr>

                </thead>

                <tbody>

<%
List<Joya> lista = (List<Joya>) request.getAttribute("listaJoyas");

if (lista != null) {

    for (Joya j : lista) {
%>

<tr>

    <td><%=j.getIdJoya()%></td>

    <td><%=j.getNombre()%></td>

    <td><%=j.getDescripcion()%></td>

    <td>$ <%=j.getPrecio()%></td>

    <td><%=j.getImagen()%></td>

    <td>

        <a href="JoyaServlet?accion=editar&id=<%=j.getIdJoya()%>"
           class="btn btn-warning btn-sm">

            ✏️ Editar

        </a>

    </td>

    <td>

        <a href="JoyaServlet?accion=eliminar&id=<%=j.getIdJoya()%>"
           class="btn btn-danger btn-sm"
           onclick="return confirm('¿Desea eliminar esta joya?');">

            🗑 Eliminar

        </a>

    </td>

</tr>

<%

    }

}

%>

                </tbody>

            </table>

        </div>

    </div>

</div>

</body>

</html>
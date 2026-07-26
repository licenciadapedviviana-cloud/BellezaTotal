<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="com.bellezatotal.modelo.Joya"%>

<%
Joya j = (Joya) request.getAttribute("joya");
%>

<!DOCTYPE html>
<html lang="es">

<head>

    <meta charset="UTF-8">

    <title>Editar Joya</title>

    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">

</head>

<body class="bg-light">

<div class="container mt-5">

    <div class="card shadow">

        <div class="card-header bg-warning text-dark text-center">

            <h2>✏️ Editar Joya</h2>

        </div>

        <div class="card-body">

            <form action="JoyaServlet" method="post">

                <input type="hidden" name="accion" value="actualizar">

                <input type="hidden" name="idJoya" value="<%=j.getIdJoya()%>">

                <div class="mb-3">

                    <label class="form-label">Nombre</label>

                    <input type="text"
                           class="form-control"
                           name="nombre"
                           value="<%=j.getNombre()%>"
                           required>

                </div>

                <div class="mb-3">

                    <label class="form-label">Descripción</label>

                    <input type="text"
                           class="form-control"
                           name="descripcion"
                           value="<%=j.getDescripcion()%>"
                           required>

                </div>

                <div class="mb-3">

                    <label class="form-label">Precio</label>

                    <input type="number"
                           step="0.01"
                           class="form-control"
                           name="precio"
                           value="<%=j.getPrecio()%>"
                           required>

                </div>

                <div class="mb-3">

                    <label class="form-label">Imagen</label>

                    <input type="text"
                           class="form-control"
                           name="imagen"
                           value="<%=j.getImagen()%>"
                           required>

                </div>

                <button type="submit" class="btn btn-warning">
                    💾 Actualizar
                </button>

                <a href="JoyaServlet?accion=listar" class="btn btn-primary">
                    📋 Volver al Inventario
                </a>

                <a href="index.jsp" class="btn btn-secondary">
                    🏠 Inicio
                </a>

            </form>

        </div>

    </div>

</div>

</body>

</html>
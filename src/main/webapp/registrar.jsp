<%@page contentType="text/html" pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html lang="es">

<head>

    <meta charset="UTF-8">

    <title>Registrar Joya</title>

    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">

</head>

<body class="bg-light">

<div class="container mt-5">

    <div class="card shadow">

        <div class="card-header bg-success text-white text-center">

            <h2>💎 Registrar Nueva Joya</h2>

        </div>

        <div class="card-body">

            <form action="JoyaServlet" method="post">

                <div class="mb-3">
                    <label class="form-label">Nombre</label>
                    <input type="text" class="form-control" name="nombre" required>
                </div>

                <div class="mb-3">
                    <label class="form-label">Descripción</label>
                    <input type="text" class="form-control" name="descripcion" required>
                </div>

                <div class="mb-3">
                    <label class="form-label">Precio</label>
                    <input type="number" step="0.01" class="form-control" name="precio" required>
                </div>

                <div class="mb-3">
                    <label class="form-label">Imagen</label>
                    <input type="text" class="form-control" name="imagen" required>
                </div>

                <input type="hidden" name="accion" value="guardar">

                <div class="d-grid gap-2">

                    <button type="submit" class="btn btn-success">
                        💾 Guardar Joya
                    </button>

                    <a href="JoyaServlet?accion=listar" class="btn btn-primary">
                        📋 Ver Inventario
                    </a>

                    <a href="index.jsp" class="btn btn-secondary">
                        🏠 Volver al Inicio
                    </a>

                </div>

            </form>

        </div>

    </div>

</div>

</body>
</html>
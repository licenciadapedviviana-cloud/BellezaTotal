<%@page contentType="text/html" pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html lang="es">

<head>

    <meta charset="UTF-8">

    <title>Belleza Total</title>

    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">

</head>

<body class="bg-light">

<div class="container mt-5">

    <div class="card shadow">

        <div class="card-header bg-dark text-white text-center">

            <h1>💎 BELLEZA TOTAL 💎</h1>

            <h4>Sistema de Gestión de Joyas</h4>

        </div>

        <div class="card-body text-center">

            <p class="lead">
                Bienvenido al sistema de administración del inventario de joyas.
            </p>

            <br>

            <a href="registrar.jsp" class="btn btn-success btn-lg">
                ➕ Registrar Nueva Joya
            </a>

            <br><br>

            <a href="JoyaServlet?accion=listar" class="btn btn-primary btn-lg">
                📋 Ver Inventario
            </a>

        </div>

    </div>

</div>

</body>

</html>
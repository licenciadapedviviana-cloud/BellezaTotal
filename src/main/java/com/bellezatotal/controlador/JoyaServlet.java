package com.bellezatotal.controlador;

import com.bellezatotal.dao.JoyaDAO;
import com.bellezatotal.modelo.Joya;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;
import java.util.List;

@WebServlet(name = "JoyaServlet", urlPatterns = {"/JoyaServlet"})
public class JoyaServlet extends HttpServlet {

    JoyaDAO dao = new JoyaDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String accion = request.getParameter("accion");

        if (accion == null) {
            accion = "listar";
        }

        switch (accion) {

            case "listar":

                List<Joya> lista = dao.listar();

                request.setAttribute("listaJoyas", lista);

                request.getRequestDispatcher("listar.jsp").forward(request, response);

                break;

            case "editar":

                int idEditar = Integer.parseInt(request.getParameter("id"));

                Joya joya = dao.obtenerPorId(idEditar);

                request.setAttribute("joya", joya);

                request.getRequestDispatcher("editar.jsp").forward(request, response);

                break;

            case "eliminar":

                int idEliminar = Integer.parseInt(request.getParameter("id"));

                dao.eliminar(idEliminar);

                response.sendRedirect("JoyaServlet?accion=listar");

                break;

            default:

                response.sendRedirect("index.jsp");

                break;

        }

    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String accion = request.getParameter("accion");

        if ("guardar".equals(accion)) {

            Joya j = new Joya();

            j.setNombre(request.getParameter("nombre"));
            j.setDescripcion(request.getParameter("descripcion"));
            j.setPrecio(Double.parseDouble(request.getParameter("precio")));
            j.setImagen(request.getParameter("imagen"));

            dao.insertar(j);

            response.sendRedirect("JoyaServlet?accion=listar");

        } else if ("actualizar".equals(accion)) {

            Joya j = new Joya();

            j.setIdJoya(Integer.parseInt(request.getParameter("idJoya")));
            j.setNombre(request.getParameter("nombre"));
            j.setDescripcion(request.getParameter("descripcion"));
            j.setPrecio(Double.parseDouble(request.getParameter("precio")));
            j.setImagen(request.getParameter("imagen"));

            dao.actualizar(j);

            response.sendRedirect("JoyaServlet?accion=listar");

        }

    }

}
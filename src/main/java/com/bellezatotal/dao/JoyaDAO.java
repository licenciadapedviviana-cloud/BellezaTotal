package com.bellezatotal.dao;

import com.bellezatotal.config.Conexion;
import com.bellezatotal.modelo.Joya;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class JoyaDAO {

    // INSERTAR
    public boolean insertar(Joya j) {

        String sql = "INSERT INTO joya(nombre,descripcion,precio,imagen) VALUES(?,?,?,?)";

        try (Connection con = Conexion.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, j.getNombre());
            ps.setString(2, j.getDescripcion());
            ps.setDouble(3, j.getPrecio());
            ps.setString(4, j.getImagen());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {

            System.out.println(e.getMessage());

            return false;
        }

    }

    // LISTAR
    public List<Joya> listar() {

        List<Joya> lista = new ArrayList<>();

        String sql = "SELECT * FROM joya";

        try (Connection con = Conexion.getConexion();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                Joya j = new Joya();

                j.setIdJoya(rs.getInt("id_joya"));
                j.setNombre(rs.getString("nombre"));
                j.setDescripcion(rs.getString("descripcion"));
                j.setPrecio(rs.getDouble("precio"));
                j.setImagen(rs.getString("imagen"));

                lista.add(j);

            }

        } catch (SQLException e) {

            System.out.println(e.getMessage());

        }

        return lista;

    }

    // BUSCAR POR ID
    public Joya obtenerPorId(int id) {

        Joya j = new Joya();

        String sql = "SELECT * FROM joya WHERE id_joya=?";

        try (Connection con = Conexion.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                j.setIdJoya(rs.getInt("id_joya"));
                j.setNombre(rs.getString("nombre"));
                j.setDescripcion(rs.getString("descripcion"));
                j.setPrecio(rs.getDouble("precio"));
                j.setImagen(rs.getString("imagen"));

            }

        } catch (SQLException e) {

            System.out.println(e.getMessage());

        }

        return j;

    }

    // ACTUALIZAR
    public boolean actualizar(Joya j) {

        String sql = "UPDATE joya SET nombre=?,descripcion=?,precio=?,imagen=? WHERE id_joya=?";

        try (Connection con = Conexion.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, j.getNombre());
            ps.setString(2, j.getDescripcion());
            ps.setDouble(3, j.getPrecio());
            ps.setString(4, j.getImagen());
            ps.setInt(5, j.getIdJoya());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {

            System.out.println(e.getMessage());

            return false;

        }

    }

    // ELIMINAR
    public boolean eliminar(int id) {

        String sql = "DELETE FROM joya WHERE id_joya=?";

        try (Connection con = Conexion.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {

            System.out.println(e.getMessage());

            return false;

        }

    }

}
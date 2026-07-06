package mx.edu.utez.integradora_poo_2026.model.dao;

import mx.edu.utez.integradora_poo_2026.model.Contacto;
import mx.edu.utez.integradora_poo_2026.utils.SQLConnector;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ContactoDao implements Dao<Contacto, Integer> {

    @Override
    public boolean create(Contacto entidad) {
        String sql = "INSERT INTO CONTACTOS(NOMBRE, APELLIDOS, TELEFONO, TELEFONO_ALTERNATIVO, CORREO_ELECTRONICO, RED_SOCIAL) VALUES(?, ?, ?, ?, ?, ?)";
        try (Connection con = SQLConnector.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, entidad.getNombres());
            ps.setString(2, entidad.getApellidos());
            ps.setString(3, entidad.getTelefono());
            ps.setString(4, entidad.getTelefonoAlternativo());
            ps.setString(5, entidad.getCorreo());
            ps.setString(6, entidad.getRedSoscial());

            int filasAfectadas = ps.executeUpdate();
            return filasAfectadas > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public List<Contacto> getAll() {
        List<Contacto> listaContactos = new ArrayList<>();
        String sql = "SELECT * FROM CONTACTOS";

        try (Connection con = SQLConnector.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Contacto c = new Contacto();
                c.setID(rs.getInt("ID"));
                c.setNombres(rs.getString("NOMBRE"));
                c.setApellidos(rs.getString("APELLIDOS"));
                c.setTelefono(rs.getString("TELEFONO"));
                c.setTelefonoAlternativo(rs.getString("TELEFONO_ALTERNATIVO"));
                c.setCorreo(rs.getString("CORREO_ELECTRONICO"));
                c.setRedSoscial(rs.getString("RED_SOCIAL"));

                listaContactos.add(c);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return listaContactos;
    }

    @Override
    public Contacto getById(Integer id) {
        String sql = "SELECT * FROM CONTACTOS WHERE id = ?";
        try (Connection con = SQLConnector.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    Contacto c = new Contacto();
                    c.setID(rs.getInt("id"));
                    c.setNombres(rs.getString("nombres"));
                    c.setApellidos(rs.getString("apellidos"));
                    c.setTelefono(rs.getString("telefono"));
                    c.setTelefonoAlternativo(rs.getString("telefonoAlternativo"));
                    c.setCorreo(rs.getString("correo"));
                    c.setRedSoscial(rs.getString("redSocial"));

                    return c;
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    @Override
    public boolean update(Contacto entidad) {
        String sql = "UPDATE CONTACTOS SET nombres = ?, apellidos = ?, telefono = ?, telefonoAlternativo = ?, correo = ?, redSocial = ? WHERE id = ?";
        try (Connection con = SQLConnector.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, entidad.getNombres());
            ps.setString(2, entidad.getApellidos());
            ps.setString(3, entidad.getTelefono());
            ps.setString(4, entidad.getTelefonoAlternativo());
            ps.setString(5, entidad.getCorreo());
            ps.setString(6, entidad.getRedSoscial());
            ps.setInt(7, entidad.getID());

            int filasAfectadas = ps.executeUpdate();
            return filasAfectadas > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public boolean delete(Integer id) {
        String sql = "DELETE FROM CONTACTOS WHERE id = ?";
        try (Connection con = SQLConnector.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
            int filasAfectadas = ps.executeUpdate();
            return filasAfectadas > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}
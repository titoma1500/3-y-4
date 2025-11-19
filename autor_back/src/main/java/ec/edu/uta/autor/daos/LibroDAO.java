package ec.edu.uta.autor.daos;

import ec.edu.uta.autor.connection.Conexion;
import ec.edu.uta.autor.models.Libro;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class LibroDAO {

    public List<Libro> listar() {
        List<Libro> lista = new ArrayList<>();
        String sql = "SELECT * FROM libro";
        try (Connection conn = Conexion.obtenerConexion(); Statement st = conn.createStatement(); ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                lista.add(new Libro(rs.getString("id"), rs.getString("titulo"), rs.getString("id_autor")));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return lista;
    }

    public Libro agregar(Libro l) {
        String sql = "INSERT INTO libro (id, titulo, id_autor) VALUES (?, ?, ?)";
        try (Connection conn = Conexion.obtenerConexion(); PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, l.getId());
            ps.setString(2, l.getTitulo());
            ps.setString(3, l.getIdAutor());
            ps.executeUpdate();
            return l;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public boolean actualizar(Libro l) {
        String sql = "UPDATE libro SET titulo = ?, id_autor = ? WHERE id = ?";
        try (Connection conn = Conexion.obtenerConexion(); PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, l.getTitulo());
            ps.setString(2, l.getIdAutor());
            ps.setString(3, l.getId());
            return ps.executeUpdate() > 0;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean eliminar(String id) {
        String sql = "DELETE FROM libro WHERE id = ?";
        try (Connection conn = Conexion.obtenerConexion(); PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, id);
            return ps.executeUpdate() > 0;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
}

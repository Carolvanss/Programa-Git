import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class NinoDAO {

    public void insertarNino(Nino nino) {
        String sql = "INSERT INTO ninos (nombre, edad, grupo, acudiente) VALUES (?, ?, ?, ?)";
        try (Connection con = Conexion.obtenerConexion();
             PreparedStatement stmt = con.prepareStatement(sql)) {
            stmt.setString(1, nino.getNombre());
            stmt.setInt(2, nino.getEdad());
            stmt.setString(3, nino.getGrupo());
            stmt.setString(4, nino.getAcudiente());
            stmt.executeUpdate();
            System.out.println("Niño insertado correctamente.");
        } catch (SQLException e) {
            System.out.println("Error al insertar: " + e.getMessage());
        }
    }

    public List<Nino> consultarNinos() {
        List<Nino> lista = new ArrayList<>();
        String sql = "SELECT * FROM ninos";
        try (Connection con = Conexion.obtenerConexion();
             Statement stmt = con.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                Nino nino = new Nino(
                    rs.getInt("id"),
                    rs.getString("nombre"),
                    rs.getInt("edad"),
                    rs.getString("grupo"),
                    rs.getString("acudiente")
                );
                lista.add(nino);
            }
        } catch (SQLException e) {
            System.out.println("Error al consultar: " + e.getMessage());
        }
        return lista;
    }

    public void actualizarNino(Nino nino) {
        String sql = "UPDATE ninos SET nombre=?, edad=?, grupo=?, acudiente=? WHERE id=?";
        try (Connection con = Conexion.obtenerConexion();
             PreparedStatement stmt = con.prepareStatement(sql)) {
            stmt.setString(1, nino.getNombre());
            stmt.setInt(2, nino.getEdad());
            stmt.setString(3, nino.getGrupo());
            stmt.setString(4, nino.getAcudiente());
            stmt.setInt(5, nino.getId());
            stmt.executeUpdate();
            System.out.println("Niño actualizado correctamente.");
        } catch (SQLException e) {
            System.out.println("Error al actualizar: " + e.getMessage());
        }
    }

    public void eliminarNino(int id) {
        String sql = "DELETE FROM ninos WHERE id=?";
        try (Connection con = Conexion.obtenerConexion();
             PreparedStatement stmt = con.prepareStatement(sql)) {
            stmt.setInt(1, id);
            stmt.executeUpdate();
            System.out.println("Niño eliminado correctamente.");
        } catch (SQLException e) {
            System.out.println("Error al eliminar: " + e.getMessage());
        }
    }
}
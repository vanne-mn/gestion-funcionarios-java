package dao;

import conexion.ConexionBD;
import modelo.Funcionario;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class FuncionarioDAOImpl implements FuncionarioDAO {

    @Override
    public void insertar(Funcionario f) {
        String sql = "INSERT INTO funcionario(nombre, apellido, id_cargo, id_departamento) VALUES (?, ?, ?, ?)";

        try (Connection con = ConexionBD.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, f.getNombre());
            ps.setString(2, f.getApellido());
            ps.setInt(3, f.getIdCargo());
            ps.setInt(4, f.getIdDepartamento());

            ps.executeUpdate();
            System.out.println("✅ Funcionario insertado");

        } catch (SQLException e) {
            System.out.println("❌ Error al insertar: " + e.getMessage());
        }
    }

    @Override
    public List<Funcionario> listar() {
        List<Funcionario> lista = new ArrayList<>();
        String sql = "SELECT * FROM funcionario";

        try (Connection con = ConexionBD.getConexion();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                Funcionario f = new Funcionario();
                f.setId(rs.getInt("id_funcionario"));
                f.setNombre(rs.getString("nombre"));
                f.setApellido(rs.getString("apellido"));
                f.setIdCargo(rs.getInt("id_cargo"));
                f.setIdDepartamento(rs.getInt("id_departamento"));

                lista.add(f);
            }

        } catch (SQLException e) {
            System.out.println("❌ Error al listar: " + e.getMessage());
        }

        return lista;
    }

    @Override
    public void actualizar(Funcionario f) {
        String sql = "UPDATE funcionario SET nombre=?, apellido=?, id_cargo=?, id_departamento=? WHERE id_funcionario=?";

        try (Connection con = ConexionBD.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, f.getNombre());
            ps.setString(2, f.getApellido());
            ps.setInt(3, f.getIdCargo());
            ps.setInt(4, f.getIdDepartamento());
            ps.setInt(5, f.getId());

            ps.executeUpdate();
            System.out.println("✅ Funcionario actualizado");

        } catch (SQLException e) {
            System.out.println("❌ Error al actualizar: " + e.getMessage());
        }
    }

    @Override
    public void eliminar(int id) {
        String sql = "DELETE FROM funcionario WHERE id_funcionario=?";

        try (Connection con = ConexionBD.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
            ps.executeUpdate();
            System.out.println("✅ Funcionario eliminado");

        } catch (SQLException e) {
            System.out.println("❌ Error al eliminar: " + e.getMessage());
        }
    }
}
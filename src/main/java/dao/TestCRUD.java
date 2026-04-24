import dao.FuncionarioDAOImpl;
import modelo.Funcionario;

import java.util.List;

public class TestCRUD {

    public static void main(String[] args) {

        FuncionarioDAOImpl dao = new FuncionarioDAOImpl();

        // 🔹 INSERTAR
        Funcionario f = new Funcionario();
        f.setNombre("Juan");
        f.setApellido("Perez");
        f.setIdCargo(1);
        f.setIdDepartamento(1);

        dao.insertar(f);

        // 🔹 LISTAR
        List<Funcionario> lista = dao.listar();
        System.out.println("📋 Lista de funcionarios:");

        for (Funcionario fun : lista) {
            System.out.println(fun.getId() + " - " + fun.getNombre() + " " + fun.getApellido());
        }

        // 🔹 ACTUALIZAR (ejemplo: id = 1)
        Funcionario actualizar = new Funcionario();
        actualizar.setId(1);
        actualizar.setNombre("Juan Actualizado");
        actualizar.setApellido("Perez");
        actualizar.setIdCargo(1);
        actualizar.setIdDepartamento(1);

        dao.actualizar(actualizar);

        // 🔹 ELIMINAR (ejemplo: id = 2)
        dao.eliminar(2);
    }
}
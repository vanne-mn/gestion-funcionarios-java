package modelo;

public class Funcionario {

    private int id;
    private String nombre;
    private String apellido;
    private int idCargo;
    private int idDepartamento;

    public Funcionario() {
    }

    public Funcionario(int id, String nombre, String apellido, int idCargo, int idDepartamento) {
        this.id = id;
        this.nombre = nombre;
        this.apellido = apellido;
        this.idCargo = idCargo;
        this.idDepartamento = idDepartamento;
    }

    // GETTERS Y SETTERS

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public int getIdCargo() {
        return idCargo;
    }

    public void setIdCargo(int idCargo) {
        this.idCargo = idCargo;
    }

    public int getIdDepartamento() {
        return idDepartamento;
    }

    public void setIdDepartamento(int idDepartamento) {
        this.idDepartamento = idDepartamento;
    }
}
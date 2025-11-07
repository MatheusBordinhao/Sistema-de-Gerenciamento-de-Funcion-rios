public class Gerente extends Funcionario {
    private String departamento;

    public Gerente(int id, String nome, double salario, String departamento) {
        super(id, nome, salario);
        this.departamento = departamento;
    }

    @Override
    public String getTipo() {
        return "Gerente";
    }

    public String getDepartamento() {
        return departamento;
    }
    public void setDepartamento(String departamento) {
        this.departamento = departamento;
    }

    @Override
    public String toString() {
        return super.toString() + " - Departamento: " + departamento;
    }
}

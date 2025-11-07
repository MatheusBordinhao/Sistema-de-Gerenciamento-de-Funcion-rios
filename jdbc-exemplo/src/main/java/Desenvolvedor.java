public class Desenvolvedor extends Funcionario {
    private String linguagem;

    public Desenvolvedor(int id, String nome, double salario, String linguagem) {
        super(id, nome, salario);
        this.linguagem = linguagem;
    }

    @Override
    public String getTipo() {
        return "Desenvolvedor";
    }

    public String getLinguagem() {
        return linguagem;
    }
    public void setLinguagem(String linguagem) {
        this.linguagem = linguagem;
    }

    @Override
    public String toString() {
        return super.toString() + " - Linguagem: " + linguagem;
    }
}

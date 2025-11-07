import java.util.List;
import java.util.Scanner;

public class Main {
	public static void main(String[] args) {
		FuncionarioDAO dao = new FuncionarioDAO();
		Scanner sc = new Scanner(System.in);

		while (true) {
			System.out.println("\n*** Sistema de Gerenciamento ***");
			System.out.println("1. Cadastrar novo registro");
			System.out.println("2. Listar todos os registros");
			System.out.println("3. Atualizar registro");
			System.out.println("4. Excluir registro");
			System.out.println("5. Sair");
			System.out.print("Escolha uma opção: ");

			int op = sc.nextInt();
			sc.nextLine();

			switch (op) {
			case 1: {
				System.out.print("Tipo (1-Gerente, 2-Desenvolvedor): ");
				int tipo = sc.nextInt();
				sc.nextLine();

				System.out.print("Nome: ");
				String nome = sc.nextLine();

				System.out.print("Salário: ");
				double salario = sc.nextDouble();
				sc.nextLine();

				if (tipo == 1) {
					System.out.print("Departamento: ");
					String departamento = sc.nextLine();
					dao.inserir(new Gerente(0, nome, salario, departamento));
				} else if (tipo == 2) {
					System.out.print("Linguagem: ");
					String linguagem = sc.nextLine();
					dao.inserir(new Desenvolvedor(0, nome, salario, linguagem));
				} else {
					System.out.println("Tipo inválido!");
				}
				break;
			}
			case 2: {
				List<Funcionario> lista = dao.listarTodos();
				if (lista.isEmpty()) {
					System.out.println("Nenhum funcionário cadastrado.");
				} else {
					for (Funcionario f : lista) {
						System.out.println(
								f.getId() + " - " + f.getNome() + " (" + f.getTipo() + ") - R$" + f.getSalario());
						if (f instanceof Gerente) {
							Gerente g = (Gerente) f;
							System.out.println("  Departamento: " + g.getDepartamento());
						} else if (f instanceof Desenvolvedor) {
							Desenvolvedor d = (Desenvolvedor) f;
							System.out.println("  Linguagem: " + d.getLinguagem());
						}
					}
				}
				break;
			}
			case 3: {
				System.out.print("ID do funcionário para atualizar: ");
				int id = sc.nextInt();
				sc.nextLine();

				System.out.print("Nome: ");
				String nome = sc.nextLine();

				System.out.print("Salário: ");
				double salario = sc.nextDouble();
				sc.nextLine();

				System.out.print("Tipo (1-Gerente, 2-Desenvolvedor): ");
				int tipo = sc.nextInt();
				sc.nextLine();

				if (tipo == 1) {
					System.out.print("Departamento: ");
					String departamento = sc.nextLine();
					dao.atualizar(new Gerente(id, nome, salario, departamento));
				} else if (tipo == 2) {
					System.out.print("Linguagem: ");
					String linguagem = sc.nextLine();
					dao.atualizar(new Desenvolvedor(id, nome, salario, linguagem));
				} else {
					System.out.println("Tipo inválido!");
				}
				break;
			}
			case 4: {
				System.out.print("ID do funcionário para deletar: ");
				int id = sc.nextInt();
				sc.nextLine();

				dao.deletar(id);
				break;
			}
			case 5: {
				System.out.println("Encerrando o sistema...");
				sc.close();
				return;
			}
			default:
				System.out.println("Opção inválida!");
			}
		}
	}
}

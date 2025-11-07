import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class FuncionarioDAO {
    private static final String URL = "jdbc:h2:~/atividade2db";
    private static final String USER = "sa";
    private static final String PASS = "";

    public FuncionarioDAO() {
        // Cria tabela se não existir
        try (Connection con = DriverManager.getConnection(URL, USER, PASS);
             Statement stmt = con.createStatement()) {
            String sql = "CREATE TABLE IF NOT EXISTS funcionarios (" +
                    "id INT AUTO_INCREMENT PRIMARY KEY, " +
                    "nome VARCHAR(255), " +
                    "salario DOUBLE, " +
                    "tipo VARCHAR(50), " +
                    "departamento VARCHAR(255), " +
                    "linguagem VARCHAR(255)" +
                    ")";
            stmt.execute(sql);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void inserir(Funcionario f) {
        String sql = "INSERT INTO funcionarios (nome, salario, tipo, departamento, linguagem) VALUES (?, ?, ?, ?, ?)";
        try (Connection con = DriverManager.getConnection(URL, USER, PASS);
             PreparedStatement ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, f.getNome());
            ps.setDouble(2, f.getSalario());
            ps.setString(3, f.getTipo());
            if (f instanceof Gerente) {
                ps.setString(4, ((Gerente) f).getDepartamento());
                ps.setString(5, null);
            } else if (f instanceof Desenvolvedor) {
                ps.setString(4, null);
                ps.setString(5, ((Desenvolvedor) f).getLinguagem());
            } else {
                ps.setString(4, null);
                ps.setString(5, null);
            }
            ps.executeUpdate();

            // Obtém o ID gerado
            ResultSet rs = ps.getGeneratedKeys();
            if (rs.next()) {
                f.setId(rs.getInt(1));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public List<Funcionario> listarTodos() {
        List<Funcionario> lista = new ArrayList<>();
        String sql = "SELECT * FROM funcionarios";
        try (Connection con = DriverManager.getConnection(URL, USER, PASS);
             Statement stmt = con.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                int id = rs.getInt("id");
                String nome = rs.getString("nome");
                double salario = rs.getDouble("salario");
                String tipo = rs.getString("tipo");
                if ("Gerente".equalsIgnoreCase(tipo)) {
                    String departamento = rs.getString("departamento");
                    lista.add(new Gerente(id, nome, salario, departamento));
                } else if ("Desenvolvedor".equalsIgnoreCase(tipo)) {
                    String linguagem = rs.getString("linguagem");
                    lista.add(new Desenvolvedor(id, nome, salario, linguagem));
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return lista;
    }

    public void atualizar(Funcionario f) {
        String sql = "UPDATE funcionarios SET nome=?, salario=?, tipo=?, departamento=?, linguagem=? WHERE id=?";
        try (Connection con = DriverManager.getConnection(URL, USER, PASS);
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, f.getNome());
            ps.setDouble(2, f.getSalario());
            ps.setString(3, f.getTipo());
            if (f instanceof Gerente) {
                ps.setString(4, ((Gerente) f).getDepartamento());
                ps.setString(5, null);
            } else if (f instanceof Desenvolvedor) {
                ps.setString(4, null);
                ps.setString(5, ((Desenvolvedor) f).getLinguagem());
            } else {
                ps.setString(4, null);
                ps.setString(5, null);
            }
            ps.setInt(6, f.getId());
            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void deletar(int id) {
        String sql = "DELETE FROM funcionarios WHERE id=?";
        try (Connection con = DriverManager.getConnection(URL, USER, PASS);
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}

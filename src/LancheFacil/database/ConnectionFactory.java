package LancheFacil.database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConnectionFactory {

    // Dados de conexão corrigidos
    private static final String URL = "jdbc:mysql://localhost:3306/lanchefácil?useSSL=false&serverTimezone=UTC&useUnicode=true&characterEncoding=utf-8";
    private static final String USUARIO = "root";
    private static final String SENHA = "Zawarudo@10"; // Deixe em branco se não tiver senha

    public static Connection getConnection() {
        try {
            // Tenta carregar o driver (opcional para JDBC 4+, mas útil para garantir)
            Class.forName("com.mysql.cj.jdbc.Driver");
            return DriverManager.getConnection(URL, USUARIO, SENHA);
        } catch (ClassNotFoundException e) {
            throw new RuntimeException("Driver JDBC não encontrado! Certifique-se de que o arquivo .jar foi adicionado ao projeto.", e);
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao conectar ao banco de dados. Verifique a URL, usuário e senha.\nErro: " + e.getMessage(), e);
        }
    }
    
    // ... (método closeConnection permanece igual)
}
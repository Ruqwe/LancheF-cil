package DAO;

import LancheFacil.database.ConnectionFactory;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import lanchefacil.model.Categoria;

public class CategoriaDAO {
    
    // CORRIGIDO: retorna List<Categoria>
    public List<Categoria> listarTodas() {
        String sql = "SELECT * FROM Categorias";
        List<Categoria> categorias = new ArrayList<>();  // ← List<Categoria>
        
        try (Connection conn = ConnectionFactory.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                Categoria categoria = new Categoria();
                categoria.setId(rs.getInt("id_categoria"));
                categoria.setNome(rs.getString("nome_categoria"));
                categorias.add(categoria);  // ← adiciona Categoria
            }
            
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao listar categorias: " + e.getMessage(), e);
        }
        
        return categorias;
    }
    
    public Categoria buscarPorId(int id) {
        String sql = "SELECT * FROM Categorias WHERE id_categoria = ?";
        
        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, id);
            ResultSet rs = stmt.executeQuery();
            
            if (rs.next()) {
                Categoria categoria = new Categoria();
                categoria.setId(rs.getInt("id_categoria"));
                categoria.setNome(rs.getString("nome_categoria"));
                return categoria;
            }
            
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao buscar categoria: " + e.getMessage(), e);
        }
        
        return null;
    }
}
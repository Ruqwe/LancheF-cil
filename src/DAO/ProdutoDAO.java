package DAO;

import LancheFacil.database.ConnectionFactory;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import lanchefacil.model.Categoria;
import lanchefacil.model.Produto;

public class ProdutoDAO {
    
    public void inserir(Produto produto) {
        String sql = "INSERT INTO Produtos (nome_produto, preco, Categorias_id_categoria) VALUES (?, ?, ?)";
        
        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            
            stmt.setString(1, produto.getNome());
            stmt.setDouble(2, produto.getPreco());
            stmt.setInt(3, produto.getCategoria().getId());
            
            stmt.executeUpdate();
            
            ResultSet rs = stmt.getGeneratedKeys();
            if (rs.next()) {
                produto.setId(rs.getInt(1));
            }
            
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao inserir produto: " + e.getMessage(), e);
        }
    }
    
    // CORRIGIDO: retorna List<Produto>
    public List<Produto> listarTodos() {
        String sql = "SELECT p.*, c.* FROM Produtos p " +
                     "INNER JOIN Categorias c ON p.Categorias_id_categoria = c.id_categoria";
        
        List<Produto> produtos = new ArrayList<>();  // ← List<Produto>
        
        try (Connection conn = ConnectionFactory.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                Produto produto = new Produto();
                produto.setId(rs.getInt("id_produto"));
                produto.setNome(rs.getString("nome_produto"));
                produto.setPreco(rs.getDouble("preco"));
                
                Categoria categoria = new Categoria();
                categoria.setId(rs.getInt("id_categoria"));
                categoria.setNome(rs.getString("nome_categoria"));
                
                produto.setCategoria(categoria);
                produtos.add(produto);  // ← adiciona Produto
            }
            
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao listar produtos: " + e.getMessage(), e);
        }
        
        return produtos;
    }
    
    public Produto buscarPorId(int id) {
        String sql = "SELECT p.*, c.* FROM Produtos p " +
                     "INNER JOIN Categorias c ON p.Categorias_id_categoria = c.id_categoria " +
                     "WHERE p.id_produto = ?";
        
        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, id);
            ResultSet rs = stmt.executeQuery();
            
            if (rs.next()) {
                Produto produto = new Produto();
                produto.setId(rs.getInt("id_produto"));
                produto.setNome(rs.getString("nome_produto"));
                produto.setPreco(rs.getDouble("preco"));
                
                Categoria categoria = new Categoria();
                categoria.setId(rs.getInt("id_categoria"));
                categoria.setNome(rs.getString("nome_categoria"));
                
                produto.setCategoria(categoria);
                return produto;
            }
            
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao buscar produto: " + e.getMessage(), e);
        }
        
        return null;
    }
    
    public void atualizar(Produto produto) {
        String sql = "UPDATE Produtos SET nome_produto = ?, preco = ?, Categorias_id_categoria = ? " +
                     "WHERE id_produto = ?";
        
        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, produto.getNome());
            stmt.setDouble(2, produto.getPreco());
            stmt.setInt(3, produto.getCategoria().getId());
            stmt.setInt(4, produto.getId());
            
            stmt.executeUpdate();
            
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao atualizar produto: " + e.getMessage(), e);
        }
    }
    
    public void deletar(int id) {
        String sql = "DELETE FROM Produtos WHERE id_produto = ?";
        
        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, id);
            stmt.executeUpdate();
            
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao deletar produto: " + e.getMessage(), e);
        }
    }
}
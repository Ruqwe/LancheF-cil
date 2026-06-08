package LancheFacil.service;

import DAO.*;
import java.util.List;
import lanchefacil.model.Categoria;
import lanchefacil.model.Cliente;
import lanchefacil.model.Produto;
import lanchefacil.model.Usuario;

public class SistemaService {
    
    private ProdutoDAO produtoDAO;
    private ClienteDAO clienteDAO;
    private CategoriaDAO categoriaDAO;
    private UsuarioDAO usuarioDAO;
    
    public SistemaService() {
        produtoDAO = new ProdutoDAO();
        clienteDAO = new ClienteDAO();
        categoriaDAO = new CategoriaDAO();
        usuarioDAO = new UsuarioDAO();
    }
    
    // ========== PRODUTOS ==========
    public List<Produto> listarProdutos() {
        return produtoDAO.listarTodos();
    }
    
    public void cadastrarProduto(String nome, double preco, int idCategoria) {
        Categoria categoria = categoriaDAO.buscarPorId(idCategoria);
        if (categoria == null) {
            throw new RuntimeException("Categoria não encontrada!");
        }
        
        Produto produto = new Produto();
        produto.setNome(nome);
        produto.setPreco(preco);
        produto.setCategoria(categoria);
        
        produtoDAO.inserir(produto);
    }
    
    public void atualizarProduto(int id, String nome, double preco, int idCategoria) {
        Categoria categoria = categoriaDAO.buscarPorId(idCategoria);
        if (categoria == null) {
            throw new RuntimeException("Categoria não encontrada!");
        }
        
        Produto produto = produtoDAO.buscarPorId(id);
        if (produto == null) {
            throw new RuntimeException("Produto não encontrado!");
        }
        
        produto.setNome(nome);
        produto.setPreco(preco);
        produto.setCategoria(categoria);
        
        produtoDAO.atualizar(produto);
    }
    
    public void excluirProduto(int id) {
        produtoDAO.deletar(id);
    }
    
    public Produto getProdutoById(int id) {
        return produtoDAO.buscarPorId(id);
    }
    
    // ========== CLIENTES ==========
    public List<Cliente> listarClientes() {
        return clienteDAO.listarTodos();  // ← Agora funciona!
    }
    
    public void cadastrarCliente(String nome, String telefone) {
        Cliente cliente = new Cliente();
        cliente.setNome(nome);
        cliente.setTelefone(telefone);
        clienteDAO.inserir(cliente);  // ← corrigido: inserir (não insertar)
    }
    
    public void atualizarCliente(int id, String nome, String telefone) {
        Cliente cliente = clienteDAO.buscarPorId(id);
        if (cliente == null) {
            throw new RuntimeException("Cliente não encontrado!");
        }
        cliente.setNome(nome);
        cliente.setTelefone(telefone);
        clienteDAO.atualizar(cliente);
    }
    
    public void excluirCliente(int id) {
        clienteDAO.deletar(id);
    }
    
    public Cliente getClienteById(int id) {
        return clienteDAO.buscarPorId(id);
    }
    
    // ========== CATEGORIAS ==========
    public List<Categoria> listarCategorias() {
        return categoriaDAO.listarTodas();
    }
    
    public Categoria getCategoriaById(int id) {
        return categoriaDAO.buscarPorId(id);
    }
    
    // ========== USUÁRIOS ==========
    public Usuario autenticar(String login, String senha) {
        return usuarioDAO.autenticar(login, senha);
    }
    
    public Usuario getUsuarioById(int id) {
        return usuarioDAO.buscarPorId(id);
    }
}
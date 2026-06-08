package lanchefacil.model;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

public class Pedido {
    private int id;
    private LocalDate dataPedido;
    private Cliente cliente;
    private Caixa caixaMovimento;
    private List<ItemPedido> itens;

    public Pedido() {
        this.itens = new ArrayList<>();
    }

    public Pedido(int id, LocalDate dataPedido, Cliente cliente, Caixa caixaMovimento) {
        this.id = id;
        this.dataPedido = dataPedido;
        this.cliente = cliente;
        this.caixaMovimento = caixaMovimento;
        this.itens = new ArrayList<>();
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public LocalDate getDataPedido() { return dataPedido; }
    public void setDataPedido(LocalDate dataPedido) { this.dataPedido = dataPedido; }

    public Cliente getCliente() { return cliente; }
    public void setCliente(Cliente cliente) { this.cliente = cliente; }

    public Caixa getCaixaMovimento() { return caixaMovimento; }
    public void setCaixaMovimento(Caixa caixaMovimento) { this.caixaMovimento = caixaMovimento; }

    public List<ItemPedido> getItens() { return itens; }
    public void setItens(List<ItemPedido> itens) { this.itens = itens; }

    public void adicionarItem(ItemPedido item) {
        this.itens.add(item);
    }

    public double getValorTotal() {
        double total = 0;
        for (ItemPedido item : itens) {
            total += item.getSubtotal();
        }
        return total;
    }

    public String getDataFormatada() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        return dataPedido.format(formatter);
    }

    @Override
    public String toString() {
        return "Pedido #" + id + " | Data: " + getDataFormatada() + 
               " | Cliente: " + (cliente != null ? cliente.getNome() : "N/A") +
               " | Total: R$ " + String.format("%.2f", getValorTotal());
    }
}
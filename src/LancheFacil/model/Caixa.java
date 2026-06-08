package lanchefacil.model;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Caixa {
    private int id;
    private String tipoMovimento; // entrada, saida
    private double valor;
    private LocalDateTime dataMovimento;
    private String descricao;
    private Usuario usuario;

    public Caixa() {}

    public Caixa(int id, String tipoMovimento, double valor, LocalDateTime dataMovimento, 
                 String descricao, Usuario usuario) {
        this.id = id;
        this.tipoMovimento = tipoMovimento;
        this.valor = valor;
        this.dataMovimento = dataMovimento;
        this.descricao = descricao;
        this.usuario = usuario;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getTipoMovimento() { return tipoMovimento; }
    public void setTipoMovimento(String tipoMovimento) { this.tipoMovimento = tipoMovimento; }

    public double getValor() { return valor; }
    public void setValor(double valor) { this.valor = valor; }

    public LocalDateTime getDataMovimento() { return dataMovimento; }
    public void setDataMovimento(LocalDateTime dataMovimento) { this.dataMovimento = dataMovimento; }

    public String getDescricao() { return descricao; }
    public void setDescricao(String descricao) { this.descricao = descricao; }

    public Usuario getUsuario() { return usuario; }
    public void setUsuario(Usuario usuario) { this.usuario = usuario; }

    public String getDataFormatada() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
        return dataMovimento.format(formatter);
    }

    @Override
    public String toString() {
        return id + " - " + tipoMovimento + " | R$ " + String.format("%.2f", valor) + 
               " | " + getDataFormatada() + " | " + descricao;
    }
}
package fag.objetos;

public class Mercadoria {
    private String descricao;
    private double preco;
    private int estoque;

    public Mercadoria(String descricao, double preco, int estoque) {
        if (descricao == null || descricao.trim().isEmpty()) 
            throw new IllegalArgumentException("Descrição inválida");
        if (preco <= 0) 
            throw new IllegalArgumentException("Preço deve ser positivo");
        if (estoque < 0) 
            throw new IllegalArgumentException("Estoque não pode ser negativo");

        this.descricao = descricao.trim();
        this.preco = preco;
        this.estoque = estoque;
    }

    public String getDescricao() {
        return descricao;
    }

    public double getPreco() {
        return preco;
    }

    public int getEstoque() {
        return estoque;
    }

    public void setEstoque(int novoEstoque) {
        if (novoEstoque < 0)
            throw new IllegalArgumentException("Estoque não pode ser negativo");
        this.estoque = novoEstoque;
    }

    @Override
    public String toString() {
        return descricao + " - R$ " + String.format("%.2f", preco) + " - Estoque: " + estoque;
    }
}
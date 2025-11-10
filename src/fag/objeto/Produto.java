package fag.objeto;

public class Produto {
    private String nome;
    private double preco;
    private int estoque;

    public Produto(String nome, double preco, int estoque) {
        if (preco < 0 || estoque < 0) {
            throw new IllegalArgumentException("❌ Preço e estoque não podem ser negativos.");
        }
        this.nome = nome;
        this.preco = preco;
        this.estoque = estoque;
    }

    public String getNome() {
        return nome;
    }

    public double getPreco() {
        return preco;
    }

    public int getEstoque() {
        return estoque;
    }

    public void vender(int quantidade) {
        if (quantidade > 0 && quantidade <= estoque) {
            estoque -= quantidade;
        } else {
            System.out.println("❌ Estoque insuficiente para " + nome);
        }
    }

    public void mostrarInfo() {
        System.out.println("Produto: " + nome + " | Preço: R$" + preco + " | Estoque: " + estoque);
    }
}

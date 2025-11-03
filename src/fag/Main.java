package fag;

import fag.objeto.Objeto;

public class Main {
    public static void main(String[] args) {
        Objeto produto1 = new Objeto("Camisa", 50.0, 10);
        Objeto produto2 = new Objeto("Calça", 120.0, 5);
        Objeto produto3 = new Objeto("Tênis", 250.0, 3);

        System.out.println("=== Produtos Cadastrados ===");
        produto1.mostrarInfo();
        produto2.mostrarInfo();
        produto3.mostrarInfo();

        produto1.setEstoque(produto1.getEstoque() - 2);
        System.out.println("Após vender 2 camisas:");
        produto1.mostrarInfo();
    }
}


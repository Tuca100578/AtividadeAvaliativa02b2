package fag;

import java.util.Scanner;

import fag.objeto.Produto;

public class Principal {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int notas5 = 5;
        int notas10 = 5;
        int notas20 = 5;
        double caixa = notas5 * 5 + notas10 * 10 + notas20 * 20; 
        System.out.println("💰 Caixa inicial: R$" + caixa);

        Produto p1 = new Produto("Camiseta", 30.0, 5);
        Produto p2 = new Produto("Boné", 20.0, 3);
        Produto p3 = new Produto("Tênis", 80.0, 2);

        boolean executando = true;
        while (executando) {
            System.out.println("\n===== MENU =====");
            System.out.println("1. Listar produtos");
            System.out.println("2. Realizar venda");
            System.out.println("3. Mostrar caixa e notas");
            System.out.println("4. Cadastrar novo produto");
            System.out.println("5. Sair");
            System.out.print("Escolha: ");
            int opcao = sc.nextInt();

            switch (opcao) {
                case 1:
                    System.out.println("\n📦 PRODUTOS DISPONÍVEIS:");
                    p1.mostrarInfo();
                    p2.mostrarInfo();
                    p3.mostrarInfo();
                    break;

                case 2:
                    sc.nextLine(); 
                    System.out.print("Digite o nome do produto: ");
                    String nome = sc.nextLine();

                    Produto escolhido = null;
                    if (nome.equalsIgnoreCase(p1.getNome())) escolhido = p1;
                    else if (nome.equalsIgnoreCase(p2.getNome())) escolhido = p2;
                    else if (nome.equalsIgnoreCase(p3.getNome())) escolhido = p3;
                    else {
                        System.out.println("❌ Produto não encontrado!");
                        break;
                    }

                    System.out.print("Quantidade: ");
                    int qtd = sc.nextInt();
                    if (qtd <= 0 || qtd > escolhido.getEstoque()) {
                        System.out.println("❌ Quantidade inválida ou estoque insuficiente!");
                        break;
                    }

                    double total = escolhido.getPreco() * qtd;
                    System.out.println("Total da compra: R$" + total);
                    System.out.print("Valor pago pelo cliente: R$");
                    double pago = sc.nextDouble();

                    if (pago < total) {
                        System.out.println("❌ Valor insuficiente!");
                        break;
                    }

                    double troco = pago - total;
                    if (troco > (notas5 * 5 + notas10 * 10 + notas20 * 20)) {
                        System.out.println("❌ Caixa não possui dinheiro suficiente para o troco!");
                        break;
                    }

                    int trocoRestante = (int) troco;
                    int usar20 = Math.min(trocoRestante / 20, notas20);
                    trocoRestante -= usar20 * 20;

                    int usar10 = Math.min(trocoRestante / 10, notas10);
                    trocoRestante -= usar10 * 10;

                    int usar5 = Math.min(trocoRestante / 5, notas5);
                    trocoRestante -= usar5 * 5;

                    if (trocoRestante > 0) {
                        System.out.println("❌ Não há notas suficientes para formar o troco exato.");
                        break;
                    }

                   notas20 -= usar20;
                    notas10 -= usar10;
                    notas5 -= usar5;

                    notas20 += (int) (pago / 20);
                    caixa += total;

                    escolhido.vender(qtd);

                    System.out.println("✅ Venda concluída!");
                    System.out.println("Troco entregue: R$" + troco);
                    if (usar20 > 0) System.out.println("  → " + usar20 + " nota(s) de R$20");
                    if (usar10 > 0) System.out.println("  → " + usar10 + " nota(s) de R$10");
                    if (usar5 > 0) System.out.println("  → " + usar5 + " nota(s) de R$5");
                    break;

                case 3:
                    System.out.println("\n💵 Situação do caixa:");
                    System.out.println("Notas de R$5: " + notas5);
                    System.out.println("Notas de R$10: " + notas10);
                    System.out.println("Notas de R$20: " + notas20);
                    System.out.println("Total em caixa: R$" + (notas5 * 5 + notas10 * 10 + notas20 * 20));
                    break;

                case 4:
                    sc.nextLine();
                    System.out.print("Nome do produto: ");
                    String novoNome = sc.nextLine();
                    System.out.print("Preço: R$");
                    double novoPreco = sc.nextDouble();
                    System.out.print("Estoque inicial: ");
                    int novoEstoque = sc.nextInt();

                    try {
                        Produto novo = new Produto(novoNome, novoPreco, novoEstoque);
                        p3 = novo;
                        System.out.println("✅ Produto cadastrado com sucesso!");
                    } catch (IllegalArgumentException e) {
                        System.out.println(e.getMessage());
                    }
                    break;

                case 5:
                    executando = false;
                    System.out.println("Encerrando o sistema...");
                    break;

                default:
                    System.out.println("❌ Opção inválida!");
            }
        }

        sc.close();
    }
}

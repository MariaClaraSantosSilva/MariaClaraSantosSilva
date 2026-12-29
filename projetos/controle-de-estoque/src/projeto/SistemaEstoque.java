package projeto;

import java.util.ArrayList;
import java.util.Scanner;

public class SistemaEstoque {
	public static void main(String[] args) {
		Scanner teclado = new Scanner(System.in);

		ArrayList<Produto> listaDeProdutos = new ArrayList<>();
		ArrayList<Venda> listaDeVendas = new ArrayList<>();

		int opcao = -1;

		do {
			System.out.println("\n--- MENU DO MERCADINHO ---");
			System.out.println("1 - Cadastrar Produto");
			System.out.println("2 - Listar Produtos");
			System.out.println("3 - Buscar Produto por Nome");
			System.out.println("4 - Registrar Venda (Saída)");
			System.out.println("5 - Relatório Financeiro");
			System.out.println("0 - Sair");
			System.out.print("Escolha uma opção: ");

			opcao = teclado.nextInt();
			teclado.nextLine();

			switch (opcao) {
			case 1:
				// CADASTRAR PRODUTO
				System.out.print("Nome do produto: ");
				String nome = teclado.nextLine();
				System.out.print("Preço: ");
				double preco = teclado.nextDouble();
				teclado.nextLine();
				System.out.print("Validade: ");
				String validade = teclado.nextLine();
				System.out.print("Quantidade inicial: ");
				int quant = teclado.nextInt();
				teclado.nextLine();

				Produto p = new Produto(nome, preco, validade, quant);
				listaDeProdutos.add(p);
				System.out.println("Produto cadastrado!");
				break;

			case 2:
				// LISTAR PRODUTOS
				System.out.println("\n--- PRODUTOS NO ESTOQUE ---");
				for (int i = 0; i < listaDeProdutos.size(); i++) {
					Produto prod = listaDeProdutos.get(i);
					System.out.println("Nome: " + prod.getNome() + " | Preço: " + prod.getPreco() + " | Qtd: "
							+ prod.getQuantidade());

					if (prod.verificarEstoqueBaixo()) {
						System.out.println("--> AVISO: Estoque Baixo!");
					}
				}
				break;

			case 3:
				// BUSCAR PRODUTO
				System.out.print("Qual nome deseja buscar? ");
				String busca = teclado.nextLine();
				boolean achou = false;

				for (int i = 0; i < listaDeProdutos.size(); i++) {
					Produto prod = listaDeProdutos.get(i);
					if (prod.getNome().equalsIgnoreCase(busca)) {
						System.out.println("Produto encontrado: " + prod.getNome() + " custa R$" + prod.getPreco());
						achou = true;
					}
				}
				if (achou == false) {
					System.out.println("Produto não encontrado.");
				}
				break;

			case 4:
				// REGISTRAR VENDA
				System.out.print("Nome do produto vendido: ");
				String nomeVenda = teclado.nextLine();

				for (int i = 0; i < listaDeProdutos.size(); i++) {
					Produto prod = listaDeProdutos.get(i);
					if (prod.getNome().equalsIgnoreCase(nomeVenda)) {
						System.out.print("Quantidade vendida: ");
						int qtdVendida = teclado.nextInt();
						teclado.nextLine();

						if (prod.getQuantidade() >= qtdVendida) {
							int novaQtd = prod.getQuantidade() - qtdVendida;
							prod.setQuantidade(novaQtd);

							double totalVenda = qtdVendida * prod.getPreco();

							Venda v = new Venda(prod.getNome(), qtdVendida, totalVenda);
							listaDeVendas.add(v);

							System.out.println("Venda realizada com sucesso!");
						} else {
							System.out.println("Erro: Não temos estoque suficiente.");
						}
					}
				}
				break;

			case 5:
				// RELATÓRIO FINANCEIRO
				double faturamentoTotal = 0;
				System.out.println("\n--- RESUMO DE VENDAS ---");
				for (int i = 0; i < listaDeVendas.size(); i++) {
					Venda v = listaDeVendas.get(i);
					System.out.println("Produto: " + v.getNomeProduto() + " | Valor: R$" + v.getValorTotalVenda());
					faturamentoTotal = faturamentoTotal + v.getValorTotalVenda();
				}
				System.out.println("Faturamento Total do Dia: R$" + faturamentoTotal);
				break;

			case 0:
				System.out.println("Saindo do sistema...");
				break;

			default:
				System.out.println("Opção inválida!");
				break;
			}

		} while (opcao != 0);

		teclado.close();
	}
}

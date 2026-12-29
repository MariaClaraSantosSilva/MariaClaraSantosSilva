package projeto;

public class Produto {
	private String nome;
	private double preco;
	private String validade;
	private int quantidade;

	public Produto(String nome, double preco, String validade, int quantidade) {
		this.nome = nome;
		this.preco = preco;
		this.validade = validade;
		this.quantidade = quantidade;
	}

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public double getPreco() {
		return preco;
	}

	public void setPreco(double preco) {
		this.preco = preco;
	}

	public String getValidade() {
		return validade;
	}

	public void setValidade(String validade) {
		this.validade = validade;
	}

	public int getQuantidade() {
		return quantidade;
	}

	public void setQuantidade(int quantidade) {
		this.quantidade = quantidade;
	}

	public boolean verificarEstoqueBaixo() {
		if (this.quantidade <= 5) {
			return true;
		} else {
			return false;
		}
	}
}
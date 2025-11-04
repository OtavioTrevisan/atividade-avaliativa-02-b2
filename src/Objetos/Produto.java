package Objetos;

public class Produto {
	   private String nome;
	   private double preco;
	   private int quantidade;


	   public Produto() {}


	   public Produto(String nome, double preco, int quantidade) {
	       setNome(nome);
	       setPreco(preco);
	       setQuantidade(quantidade);
	   }


	   public void setNome(String nome) {
	       if (nome != null && !nome.isBlank()) this.nome = nome;
	   }


	   public String getNome() {
	       return nome;
	   }


	   public void setPreco(double preco) {
	       if (preco > 0) this.preco = preco;
	   }


	   public double getPreco() {
	       return preco;
	   }


	   public void setQuantidade(int quantidade) {
	       if (quantidade >= 0) this.quantidade = quantidade;
	   }


	   public int getQuantidade() {
	       return quantidade;
	   }
	}

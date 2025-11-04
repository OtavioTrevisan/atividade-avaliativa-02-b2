package Objetos;

import java.util.*;

public class Loja {
   private List<Produto> produtos;
   private List<ItemCarrinho> carrinho;
   private int notasCinquenta;
   private int notasVinte;
   private int notasDez;
   private double saldoLoja;


   public Loja() {
       produtos = new ArrayList<>();
       carrinho = new ArrayList<>();
       setNotasCinquenta(5);
       setNotasVinte(5);
       setNotasDez(5);
       setSaldoLoja(400);
   }

   public void adicionarAoCarrinho(int codigo, int quantidade) {
       if (codigo < 0 || codigo >= produtos.size()) {
           System.out.println("Código inválido!");
           return;
       }
       Produto p = produtos.get(codigo);
       if (p.getQuantidade() < quantidade) {
           System.out.println("Estoque insuficiente!");
           return;
       }


       carrinho.add(new ItemCarrinho(p, quantidade));
       System.out.println("Produto adicionado ao carrinho!");
   }
   
   public void removerDoCarrinho(int codigo) {
       if (codigo <= 0 || codigo >= carrinho.size()) {
           System.out.println("Código inválido!");
           return;
       }

       carrinho.remove(codigo - 1);
       System.out.println("Produto removido ao carrinho!");
   }


   public void listarCarrinho() {
       if (carrinho.isEmpty()) {
           System.out.println("Carrinho vazio!");
           return;
       }


       System.out.println("\n======= CARRINHO =======");
       double total = 0;
       for (int i = 0; i < carrinho.size(); i++) {
           ItemCarrinho item = carrinho.get(i);
           System.out.printf("%d - %s | Qtd: %d | Subtotal: R$%.2f%n",
                   i + 1,
                   item.getProduto().getNome(),
                   item.getQuantidade(),
                   item.getSubtotal());
           total += item.getSubtotal();
       }
       System.out.printf("Total: R$%.2f%n", total);
   }


   public void finalizarVenda(int notasCinquenta, int notasVinte, int notasDez) {
       if (carrinho.isEmpty()) {
           System.out.println("Carrinho está vazio!");
           return;
       }


       double totalCompra = 0;
       for (ItemCarrinho item : carrinho) {
           totalCompra += item.getSubtotal();
       }


       double valorPago = (notasCinquenta * 50) + (notasVinte * 20) + (notasDez * 10);


       if (valorPago < totalCompra) {
           System.out.println("Valor insuficiente! Falta R$" + (totalCompra - valorPago));
           return;
       }


       double troco = valorPago - totalCompra;
       int qtd50 = 0, qtd20 = 0, qtd10 = 0;
       double resto = troco;


       while (resto >= 50) {
           resto -= 50;
           qtd50++;
       }
       while (resto >= 20) {
           resto -= 20;
           qtd20++;
       }
       while (resto >= 10) {
           resto -= 10;
           qtd10++;
       }


       if (resto == 0) {
           for (ItemCarrinho item : carrinho) {
               Produto p = item.getProduto();
               p.setQuantidade(p.getQuantidade() - item.getQuantidade());
           }

           setNotasCinquenta(getNotasCinquenta() + notasCinquenta - qtd50);
           setNotasVinte(getNotasVinte() + notasVinte - qtd20);
           setNotasDez(getNotasDez() + notasDez - qtd10);
           setSaldoLoja(getSaldoLoja() + totalCompra);
           carrinho.clear();

           System.out.println("\n======= TROCO =======");
           System.out.println("Notas de 50: " + qtd50);
           System.out.println("Notas de 20: " + qtd20);
           System.out.println("Notas de 10: " + qtd10);
           System.out.println("Compra finalizada com sucesso!");
       } else {
           System.out.println("Não é possível dar troco exato com as notas atuais!");
       }
   }


   public List<Produto> getProdutos() {
       return this.produtos;
   }


   public void cadastrarProdutos(Produto produto) {
       if (produto != null && !produtos.contains(produto)) {
           produtos.add(produto);
           System.out.println("Produto cadastrado com sucesso!");
       } else {
           System.out.println("Produto duplicado!");
       }
   }


   public void listarProdutos() {
       if (produtos.isEmpty()) {
           System.out.println("Nenhum produto cadastrado!");
           return;
       }


       for (int i = 0; i < produtos.size(); i++) {
           Produto p = produtos.get(i);
           System.out.println("\n======= PRODUTO " + (i + 1) + " =======");
           System.out.println("Nome: " + p.getNome());
           System.out.println("Preço: R$" + p.getPreco());
           System.out.println("Quantidade: " + p.getQuantidade());
       }
   }


   public void exibirSaldo() {
       System.out.println("\n======= SALDO DO CAIXA =======");
       System.out.println("Saldo total: R$" + getSaldoLoja());
       System.out.println("Notas de 50: " + getNotasCinquenta());
       System.out.println("Notas de 20: " + getNotasVinte());
       System.out.println("Notas de 10: " + getNotasDez());
   }


   public int getNotasCinquenta() {
       return notasCinquenta;
   }


   public void setNotasCinquenta(int notasCinquenta) {
       if (notasCinquenta >= 0) this.notasCinquenta = notasCinquenta;
   }


   public int getNotasVinte() {
       return notasVinte;
   }


   public void setNotasVinte(int notasVinte) {
       if (notasVinte >= 0) this.notasVinte = notasVinte;
   }


   public int getNotasDez() {
       return notasDez;
   }


   public void setNotasDez(int notasDez) {
       if (notasDez >= 0) this.notasDez = notasDez;
   }


   public double getSaldoLoja() {
       return saldoLoja;
   }


   public void setSaldoLoja(double saldoLoja) {
       this.saldoLoja = saldoLoja;
   }
}

package Principal;

import Objetos.*;

import java.util.Scanner;

public class Main {


   static Loja loja = new Loja();
   static Scanner scan = new Scanner(System.in);
   static boolean rodando = true;


   public static void main(String[] args) {
       while (rodando) {
           menuPrincipal();
       }
   }


   public static void menuPrincipal() {
       System.out.println("\n======= MENU PRINCIPAL =======");
       System.out.println("1 -> Cadastrar produtos");
       System.out.println("2 -> Listar produtos");
       System.out.println("3 -> Menu de vendas (carrinho)");
       System.out.println("4 -> Exibir saldo");
       System.out.println("5 -> Sair");
       System.out.print("Escolha: ");


       int escolha = scan.nextInt();
       scan.nextLine();


       switch (escolha) {
           case 1:
               menuCadastrar();
               break;


           case 2:
               loja.listarProdutos();
               break;


           case 3:
               menuCarrinho();
               break;


           case 4:
               loja.exibirSaldo();
               break;


           case 5:
               System.out.println("Obrigado por usar a loja!");
               rodando = false;
               break;


           default:
               System.out.println("Escolha inválida!");
               break;
       }
   }


   public static void menuCadastrar() {
       Produto produtoNovo = new Produto();
       System.out.println("\n======= CADASTRAR PRODUTO =======");
       System.out.print("Nome: ");
       produtoNovo.setNome(scan.nextLine());
       System.out.print("Preço: ");
       produtoNovo.setPreco(scan.nextDouble());
       System.out.print("Quantidade: ");
       produtoNovo.setQuantidade(scan.nextInt());
       scan.nextLine();


       boolean existe = false;
       for (Produto pro : loja.getProdutos()) {
           if (pro.getNome() != null && pro.getNome().equalsIgnoreCase(produtoNovo.getNome())) {
               existe = true;
               break;
           }
       }


       if (!existe) loja.cadastrarProdutos(produtoNovo);
       else System.out.println("Produto duplicado!");
   }


   public static void menuCarrinho() {
       int escolha;
       do {
           System.out.println("\n======= MENU DE VENDAS =======");
           System.out.println("1 -> Adicionar item ao carrinho");
           System.out.println("2 -> Listar carrinho");
           System.out.println("3 -> Finalizar compra");
           System.out.println("4 -> Remover itens do carrinho");
           System.out.println("5 -> Voltar");
           System.out.print("Escolha: ");
           escolha = scan.nextInt();

           switch (escolha) {
               case 1:
                   loja.listarProdutos();
                   System.out.print("Código do produto: ");
                   int cod = scan.nextInt();
                   System.out.print("Quantidade: ");
                   int qtd = scan.nextInt();
                   loja.adicionarAoCarrinho(cod - 1, qtd);
                   break;

               case 2:
                   loja.listarCarrinho();
                   break;

               case 3:
                   System.out.print("Notas de cinquenta: ");
                   int n50 = scan.nextInt();
                   System.out.print("Notas de vinte: ");
                   int n20 = scan.nextInt();
                   System.out.print("Notas de dez: ");
                   int n10 = scan.nextInt();
                   loja.finalizarVenda(n50, n20, n10);
                   break;
                   
               case 4:
            	   loja.listarCarrinho();
            	   int codigo = scan.nextInt();
            	   scan.nextLine();
            	   loja.removerDoCarrinho(codigo);
                   break;

               case 5:
                   System.out.println("Voltando ao menu principal");
                   break;

               default:
                   System.out.println("Opção inválida!");
                   break;
           }
       } while (escolha != 5);
   }
}

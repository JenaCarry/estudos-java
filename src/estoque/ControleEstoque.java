package estoque;

import java.util.Scanner;

public class ControleEstoque {

  public static void main(String[] args) {
    Scanner leitor = new Scanner(System.in);
    int estoque = 50;
    int opcao = -1;

    while (opcao != 0) {
      exibirMenu();
      opcao = leitor.nextInt();

      switch (opcao) {
        case 1 -> {
          int quantidade = lerQuantidade(leitor, "Digite a quantidade de entrada: ");
          estoque = registrarEntrada(quantidade, estoque);
        }
        case 2 -> {
          int quantidade = lerQuantidade(leitor, "Digite a quantidade de entrada: ");
          estoque = registrarSaida(quantidade, estoque);
        }
        case 3 -> consultarSaldo(estoque);
        case 0 -> System.out.println("Encerrando o sistema...");
        default -> System.out.println("Opção inválida!");
      }
    }

    leitor.close();
  }

  public static void exibirMenu() {
    System.out.println("\n=== MENU ===");
    System.out.println("1 - Registrar Entrada (Compra)");
    System.out.println("2 - Registrar Saída (Venda)");
    System.out.println("3 - Consultar Saldo Atual");
    System.out.println("0 - Sair");
    System.out.print("Escolha uma opcao: ");
  }

  public static int lerQuantidade(Scanner sc, String mensagem) {
    System.out.print(mensagem);
    return sc.nextInt();
  }

  public static int registrarEntrada(int quantidade, int estoque) {
    if (quantidade <= 0) {
      System.out.println("Quantidade inválida!");
      return estoque;
    }
    return quantidade + estoque;
  }

  public static int registrarSaida(int quantidade, int estoque) {
    if (quantidade <= 0) {
      System.out.println("Quantidade inválida!");
      return estoque;
    } else if (quantidade > estoque) {
      System.out.println("Estoque insuficiente!");
      return estoque;
    }
    return estoque - quantidade;
  }

  public static void consultarSaldo(int estoque) {
    System.out.println("Saldo atual: " + estoque);
    if (estoque < 10) {
      System.out.println("ATENÇÃO: Estoque baixo!");
    }
  }
}
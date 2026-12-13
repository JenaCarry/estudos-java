package caixa.app;

import caixa.service.OperacoesBancarias;
import java.util.Scanner;

public class CaixaEletronicoApp {

  public static void main(String[] args) {
    Scanner leitor = new Scanner(System.in);
    double saldo = 1000;
    int opcao = -1;

    while (opcao != 0) {
      exibirMenu();
      opcao = leitor.nextInt();

      switch (opcao) {
        case 1 -> System.out.println("Saldo atual: " + saldo);
        case 2 -> {
          double valor = lerValor(leitor, "Digite o valor para depositar: ");
          saldo = OperacoesBancarias.depositar(saldo, valor);
        }
        case 3 -> {
          double valor = lerValor(leitor, "Digite o valor para sacar: ");
          saldo = OperacoesBancarias.sacar(saldo, valor);
        }
        case 4 -> {
          // nextLine para limpar o Enter não entendi muito bem...
          leitor.nextLine();
          System.out.print("Digite a chave PIX: ");
          String chavePix = leitor.nextLine().strip();
          double valor = lerValor(leitor, "Digite o valor para transferir: ");
          saldo = OperacoesBancarias.transferirViaPix(saldo, valor, chavePix);
        }
        case 0 -> System.out.println("Encerrando o sistema...");
        default -> System.out.println("Opção inválida!");
      }

    }

    leitor.close();

  }

  public static void exibirMenu() {
    System.out.println("\n=== MENU ===");
    System.out.println("1 - Consultar Saldo");
    System.out.println("2 - Depositar");
    System.out.println("3 - Sacar");
    System.out.println("4 - Transferir via PIX");
    System.out.println("0 - Sair");
    System.out.print("Escolha uma opcao: ");
  }

  public static double lerValor(Scanner leitor, String mensagem) {
    System.out.print(mensagem);
    return leitor.nextDouble();
  }

}
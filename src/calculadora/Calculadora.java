package calculadora;

import java.util.Scanner;

public class Calculadora {

  public static void main(String[] args) {
    Scanner leitor = new Scanner(System.in);
    int opcao = -1;

    while (opcao != 0) {
      exibirMenu();
      opcao = leitor.nextInt();

      if (opcao >= 1 && opcao <= 4) {
        double[] entrada = entradaDados(leitor);
        switch (opcao) {
          case 1 -> exibirResultado("Soma", somar(entrada[0], entrada[1]));
          case 2 -> exibirResultado("Subtração", subtrair(entrada[0], entrada[1]));
          case 3 -> exibirResultado("Multiplicação", multiplicar(entrada[0], entrada[1]));
          case 4 -> exibirResultado("Divisão", dividir(entrada[0], entrada[1]));
        }
      } else if (opcao == 0) {
        System.out.println("Encerrando o sistema...");
      } else {
        System.out.println("Opção inválida! Tente novamente!");
      }
    }

    leitor.close();
  }

  public static void exibirMenu() {
    System.out.println("\n=== MENU ===");
    System.out.println("1 - Somar");
    System.out.println("2 - Subtrair");
    System.out.println("3 - Multiplicar");
    System.out.println("4 - Dividir");
    System.out.println("0 - Sair");
    System.out.print("Escolha uma opcao: ");
  }

  public static double[] entradaDados(Scanner leitor) {
    double[] entrada = new double[2];
    System.out.println("Digite o primeiro número: ");
    entrada[0] = leitor.nextDouble();
    System.out.println("Digite o segundo número: ");
    entrada[1] = leitor.nextDouble();
    return entrada;
  }

  public static void exibirResultado(String operacao, double valor) {
    System.out.println("Resultado da " + operacao + ": " + String.format("%.2f", valor));
  }

  public static double somar(double a, double b) {
    return a + b;
  }

  public static double subtrair(double a, double b) {
    return a - b;
  }

  public static double multiplicar(double a, double b) {
    return a * b;
  }

  public static double dividir(double a, double b) {
    if (b == 0) {
      System.out.println("Não é possível dividir por zero!");
      return 0.0;
    }
    return a / b;
  }
}
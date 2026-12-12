package fundamentos;

import java.util.Scanner;

public class NormalizadorCadastro {

  public static void main(String[] args) {
    Scanner leitor = new Scanner(System.in);
    String nome = solicitarNome(leitor).toUpperCase();
    String email = solicitarEmail(leitor).toLowerCase();

    System.out.println("Nome de usuário: " + nome);
    System.out.println("E-mail de usuário: " + email);

    leitor.close();
  }

  public static String solicitarNome(Scanner leitor) {
    String nome = "";
    while (nome.isEmpty()) {
      System.out.print("Digite seu nome: ");
      nome = leitor.nextLine().strip();
      if (nome.isEmpty()) {
        System.out.println("Erro: O nome não pode ser vazio!");
      }
    }
    return nome;
  }

  public static String solicitarEmail(Scanner leitor) {
    String email = "";
    while (email.isEmpty() || !email.contains("@")) {
      System.out.print("Digite seu email: ");
      email = leitor.nextLine().strip();
      if (email.isEmpty()) {
        System.out.println("Erro: O e-mail não pode ser vazio!");
      } else if (!email.contains("@")) {
        System.out.println("Erro: E-mail inválido!");
      }
    }
    return email;
  }
}

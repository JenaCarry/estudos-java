package fundamentos;

import java.util.Scanner;

public class ValidadorAcesso {

  public static void main(String[] args) {
    Scanner leitor = new Scanner(System.in);
    System.out.print("Informe o nome do usuário: ");
    String usuario = leitor.nextLine();

    System.out.print("Informe a senha do usuario: ");
    String senha = leitor.nextLine();

    // "admin".equals(usuario) && "1234".equals(senha) também é possível
    if (usuario.equals("admin") && senha.equals("1234")) {
      System.out.println("Acesso permitido!");
    } else {
      System.out.println("Usuário ou senha inválidos");
    }
    leitor.close();
  }
}

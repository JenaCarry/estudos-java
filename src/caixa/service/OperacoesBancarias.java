package caixa.service;

public class OperacoesBancarias {

  public static double depositar(double saldoAtual, double valor) {
    if (valor <= 0) {
      System.out.println("Valor inválido! Digite um valor maior que zero.");
      return saldoAtual;
    }
    return valor + saldoAtual;
  }

  public static double sacar(double saldoAtual, double valor) {
    if (!validarOperacaoFinanceira(saldoAtual, valor)) {
      return saldoAtual;
    }
    return saldoAtual - valor;
  }

  public static double transferirViaPix(double saldoAtual, double valor, String chavePix) {
    if (chavePix == null || chavePix.isBlank()) {
      System.out.println("Por favor digite um chave PIX válida!");
      return saldoAtual;
    }
    chavePix = chavePix.strip();
    if (!validarOperacaoFinanceira(saldoAtual, valor)) {
      return saldoAtual;
    }

    System.out.println("PIX enviado para " + chavePix);
    return saldoAtual - valor;
  }

  private static boolean validarOperacaoFinanceira(double saldoAtual, double valor) {
    if (valor <= 0) {
      System.out.println("Valor inválido! Digite um valor maior que zero.");
      return false;
    }
    if (valor > saldoAtual) {
      System.out.println("Saldo insuficiente!");
      return false;

    }
    return true;
  }
}

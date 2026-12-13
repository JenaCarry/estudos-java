package caixa.service;

public class OperacoesBancarias {

  public static double depositar(double saldoAtual, double valor) {
    if (valor <= 0) {
      System.out.println("Valor de depósito inválido!");
      return saldoAtual;
    }
    return valor + saldoAtual;
  }

  public static double sacar(double saldoAtual, double valor) {
    if (valor <= 0) {
      System.out.println("Valor de saque inválido!");
      return saldoAtual;
    }
    if (valor > saldoAtual) {
      System.out.println("Saldo insuficiente!");
      return saldoAtual;
    }
    return saldoAtual - valor;
  }

  public static double transferirViaPix(double saldoAtual, double valor, String chavePix) {
    if (chavePix.isEmpty()) {
      System.out.println("Por favor digite um chave PIX válida!");
      return saldoAtual;
    }
    if (valor <= 0) {
      System.out.println("Valor de PIX inválido!");
      return saldoAtual;
    }
    if (valor > saldoAtual) {
      System.out.println("Saldo insuficiente!");
      return saldoAtual;
    }

    System.out.println("PIX enviado para " + chavePix);
    return saldoAtual - valor;
  }
}

public class AnaliseNotas {

  public static void main(String[] args) {
    // A média geral da turma (soma de todas as notas dividida pela quantidade de notas).
    // Quantos alunos foram aprovados (nota maior ou igual a 7.0).
    // A menor nota registrada na turma.
    double[] notas = {7.5, 4.0, 9.2, 6.0, 8.5, 3.5, 10.0};
    double soma = 0.0;
    double media = 0.0;
    int alunosAprovados = 0;
    double menorNota = 10.0;

    for (int i = 0; i < notas.length; i++) {
      double notaAtual = notas[i];
      soma += notaAtual;
      if (notaAtual >= 7.0) {
        alunosAprovados++;
      }
      if (notaAtual < menorNota) {
        menorNota = notaAtual;
      }
    }

    media = soma / notas.length;

    System.out.println("media = " + media);
    System.out.println("alunosAprovados = " + alunosAprovados);
    System.out.println("menorNota = " + menorNota);
  }
}
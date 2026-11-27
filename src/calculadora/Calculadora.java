
package calculadora;
/**
 * Classe responsável por realizar operações matemáticas básicas.
 *
 * @author Felipe Matheus Vieira Tota
 * @version 1.0
 */
public class Calculadora {
    /**
     * Realiza uma operação matemática entre dois números inteiros.
     *
     * @param primeiroOperando primeiro número da operação
     * @param segundoOperando segundo número da operação
     * @param operacao operador matemático (+, -, * ou /)
     * @return resultado da operação ou zero caso a operação seja inválida
     */
    public double calc(int primeiroOperando, int segundoOperando, String operacao) {

        switch (operacao) {
            case "+":
                return primeiroOperando + segundoOperando;

            case "-":
                return primeiroOperando - segundoOperando;

            case "*":
                return primeiroOperando * segundoOperando;

            case "/":
                return dividir(primeiroOperando, segundoOperando);

            default:
                System.out.println("Operação inválida");
                return 0;
        }
    }
    /**
     * Realiza a divisão entre dois números inteiros.
     *
     * Verifica se o divisor é zero antes de realizar a operação.
     *
     * @param dividendo número que será dividido
     * @param divisor número pelo qual será feita a divisão
     * @return resultado da divisão ou zero caso o divisor seja zero
     */
    private double dividir(int dividendo, int divisor) {

        if (divisor == 0) {
            System.out.println("Não se pode dividir por zero.");
            return 0;
        }

        return (double) dividendo / divisor;
    }
}

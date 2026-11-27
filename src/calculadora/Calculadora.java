
package calculadora;

public class Calculadora {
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
    private double dividir(int dividendo, int divisor) {

        if (divisor == 0) {
            System.out.println("Não se pode dividir por zero.");
            return 0;
        }

        return (double) dividendo / divisor;
    }
}

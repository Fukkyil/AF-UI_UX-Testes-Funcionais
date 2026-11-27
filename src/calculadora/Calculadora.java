package calculadora;

public class Calculadora {

    //Retorno no tipo "double", pois nenhum tipo de retorno foi especificado pelo enunciado.
    public double calc(int a, int b, String op) {
        switch (op) {
            case "+":
                return a + b;

            case "-":
                return a - b;

            case "*":
                return a * b;

            case "/":
                //Caso a ou b sejam zero, retornar zero e printar erro.
                if (b == 0) {
                    System.out.println("Não se pode dividir por zero.");
                    return 0;
                }
                return (double)a/(double)b;
        }

        System.out.println("Operação inválida");
        return 0;
    }
}

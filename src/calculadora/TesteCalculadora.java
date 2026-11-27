package calculadora;


import java.security.spec.RSAOtherPrimeInfo;

public class TesteCalculadora {
    public static void main(String[] args) {
        //Instanciando nova calculadora.
        Calculadora c = new Calculadora();

        //Teste de soma
        System.out.println("Teste de soma\nEntrada: 2,2,+\nResultado Esperado: 4\nResultado Obtido: "
        + c.calc(2, 2, "+") + "\n");

        //Teste de subtração
        System.out.println("Teste de subtração\nEntrada: 5,2,-\nResultado Esperado: 3\nResultado Obtido: "
        + c.calc(5,2,"-") + "\n");

        //Teste de multiplicação
        double rmu = c.calc(5,10,"*");
        System.out.println("Teste de multiplicação\nEntrada: 5,10,*\nResultado Esperado: 50\nResultado Obtido: "
        + rmu + "\n");

        //Teste de divisão
        System.out.println("Teste de divisão\nEntrada: 10,10,/\nResultado Esperado: 1\nResultado Obtido: "
        + c.calc(10,10, "/") + "\n");

        //Teste de divisão por zero
        System.out.println("Teste de divisão por zero\nEntrada: 10,0,/\nResultado Esperado: 0, erro\nResultado Obtido: "
        + c.calc(10,0,"/") + "\n");

        //Tesde de operador inválido
        System.out.println("Teste de operador invalido\nEntrada: 2,4/^^\nResultado Esperado: 0, erro\nResultado Obtido: "
        + c.calc(2,4,"^^") + "\n");
    }
}

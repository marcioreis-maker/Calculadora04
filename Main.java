import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Calculadora calc = new Calculadora();

        System.out.println("Digite dois números para soma:");
        double a = sc.nextDouble();
        double b = sc.nextDouble();

        System.out.println("Soma: " + calc.somar(a, b));
        System.out.println("Subtração: " + calc.subtrair(a, b));
        System.out.println("Multiplicação: " + calc.multiplicar(a, b));
        System.out.println("Divisão: " + calc.dividir(a, b));

        System.out.println("Raiz Quadrada de " + a + ": " + calc.raizQuadrada(a));
        System.out.println("Raiz Cúbica de " + a + ": "+ calc.raizCubica(a));
        System.out.println("Potência: " + calc.potencia(a, b));
        System.out.println("10 elevado a " + a + " = " + calc.dezElevado(a));
        System.out.println("Fatorial de " + a + ": " + calc.fatorial((int)a));
        System.out.println(a + " em binário: " + calc.converterParaBinario((int)a));
        System.out.println("Valor de PI: " + calc.calcularPi());

        sc.close();
    }
}
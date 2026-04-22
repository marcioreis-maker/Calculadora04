public class Calculadora {

    public double somar(double a, double b) {
        return a + b;
    }

    public double subtrair(double a, double b) {
        return a - b;
    }

    public double multiplicar(double a, double b) {
        return a * b;
    }

    public double dividir(double a, double b) {
        return a / b;
    }

    public double raizQuadrada(double a) {
        return Math.sqrt(a);
    }

    public double raizCubica(double a) {
        return Math.cbrt(a);
    }

    public double potencia(double base, double expoente) {
        return Math.pow(base, expoente);
    }

    public String converterParaBinario(int numero) {
        return Integer.toBinaryString(numero);
    }

    public double dezElevado(double expoente) {
        return Math.pow(10, expoente);
    }

    public long fatorial(int numero) {
        long resultado = 1;
        for (int i = 1; i <= numero; i++) {
            resultado *= i;
        }
        return resultado;
    }

    public double calcularPi() {
        return Math.PI;
    }
}
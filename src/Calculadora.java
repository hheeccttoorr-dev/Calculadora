public class Calculadora {

    // Hace la operación indicada con a y b
    public int calcular(int a, int b, String operacion) throws OperacionNoValidaException {
        switch (operacion) {
            case "suma":
                return a + b;
            case "resta":
                return a - b;
            case "multiplicacion":
                return a * b;
            case "division":
                return a / b;   // si b es 0 salta ArithmeticException
            default:
                throw new OperacionNoValidaException("Operación no válida: " + operacion);
        }
    }
}

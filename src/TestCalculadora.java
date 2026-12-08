// Clase de prueba
public class TestCalculadora {
    public static void main(String[] args) {
        Calculadora calc = new Calculadora();

        // Una operación de cada tipo y una que no existe
        try {
            System.out.println("Suma: " + calc.calcular(10, 5, "suma"));
            System.out.println("Resta: " + calc.calcular(10, 5, "resta"));
            System.out.println("Multiplicación: " + calc.calcular(10, 5, "multiplicacion"));
            System.out.println("División: " + calc.calcular(10, 5, "division"));
            System.out.println(calc.calcular(10, 5, "potencia"));
        } catch (OperacionNoValidaException e) {
            System.out.println("Error: " + e.getMessage());
        }

        // División entre cero
        try {
            calc.calcular(10, 0, "division");
        } catch (ArithmeticException e) {
            System.out.println("Error: no se puede dividir entre cero");
        } catch (OperacionNoValidaException e) {
            System.out.println("Error: " + e.getMessage());
        }

        /*
         ¿Por qué OperacionNoValidaException hereda de Exception y no de RuntimeException?
         Para que sea comprobada: es un error previsible que queremos obligar a tratar.

         ¿Por qué el compilador obliga a capturarla o declararla?
         Porque las excepciones comprobadas se revisan al compilar.

         ¿Por qué no hace falta declarar ArithmeticException con throws?
         Porque hereda de RuntimeException, o sea, es no comprobada.

         ¿Qué diferencia hay entre throw y throws?
         throw lanza una excepción dentro del método.
         throws va en la cabecera y avisa de que el método puede lanzarla.
         */
    }
}

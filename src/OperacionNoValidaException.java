// Excepción comprobada (hereda de Exception)
public class OperacionNoValidaException extends Exception {

    public OperacionNoValidaException(String mensaje) {
        super(mensaje);
    }
}

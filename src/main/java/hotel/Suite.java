package hotel;

public class Suite extends Habitacion {
    public Suite(int numero, double precio, int capacidad) {
        super(numero, precio, capacidad);
    }

    @Override
    public String getTipo() { return "Suite"; }
}

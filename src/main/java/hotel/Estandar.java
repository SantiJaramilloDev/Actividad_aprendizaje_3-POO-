package hotel;

public class Estandar extends Habitacion {
    public Estandar(int numero, double precio, int capacidad) {
        super(numero, precio, capacidad);
    }

    @Override
    public String getTipo() { return "Estándar"; }
}

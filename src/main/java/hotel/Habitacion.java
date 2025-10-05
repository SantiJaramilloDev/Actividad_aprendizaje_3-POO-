package hotel;

public abstract class Habitacion {
    protected int numero;
    protected double precio;
    protected int capacidad;

    public Habitacion(int numero, double precio, int capacidad) {
        this.numero = numero;
        this.precio = precio;
        this.capacidad = capacidad;
    }

    // 🔹 getter para usar en Main
    public int getNumero() {
        return numero;
    }

    public double getPrecio() {
        return precio;
    }

    public int getCapacidad() {
        return capacidad;
    }

    public abstract String getTipo();
}

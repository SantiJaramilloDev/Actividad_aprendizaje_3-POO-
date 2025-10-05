package hotel;

public class HabitacionFactory {
    public static Habitacion crearHabitacion(String tipo, int numero, double precio, int capacidad) {
        switch (tipo.toLowerCase()) {
            case "suite": return new Suite(numero, precio, capacidad);
            case "estandar": return new Estandar(numero, precio, capacidad);
            default: throw new IllegalArgumentException("Tipo de habitación no válido");
        }
    }
}
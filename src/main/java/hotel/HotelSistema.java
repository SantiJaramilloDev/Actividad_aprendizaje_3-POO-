package hotel;
import java.util.ArrayList;
import java.util.List;

public class HotelSistema {
    private static HotelSistema instancia;
    private List<Reserva> reservas = new ArrayList<>();
    private List<Habitacion> habitaciones = new ArrayList<>();

    private HotelSistema() {}

    public static HotelSistema getInstancia() {
        if (instancia == null) {
            instancia = new HotelSistema();
        }
        return instancia;
    }

    public void agregarHabitacion(Habitacion h) {
        habitaciones.add(h);
    }

    public void agregarReserva(Reserva r) {
        reservas.add(r);
    }

    public List<Habitacion> getHabitaciones() {
        return habitaciones;
    }

    // 🔹 Métodos que te faltaban
    public void mostrarReservasCliente(String documento) {
        reservas.stream()
                .filter(r -> r.getCliente().getDocumento().equals(documento))
                .forEach(r -> System.out.println(
                        "Reserva: Habitación " + r.getHabitacion().getNumero() +
                                " (" + r.getHabitacion().getTipo() + ") " +
                                "del " + r.getFechaEntrada() +
                                " al " + r.getFechaSalida()
                ));
    }

    public double precioPromedioHabitaciones() {
        return reservas.stream()
                .mapToDouble(r -> r.getHabitacion().getPrecio())
                .average()
                .orElse(0.0);
    }
}
package hotel;

import java.time.LocalDate;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        HotelSistema sistema = HotelSistema.getInstancia();

        System.out.println("=== SISTEMA DE RESERVAS DE HOTEL ===");

        // Registrar cliente
        System.out.print("Ingrese nombre del cliente: ");
        String nombre = sc.nextLine();
        System.out.print("Ingrese documento del cliente: ");
        String documento = sc.nextLine();
        System.out.print("Ingrese email del cliente: ");
        String email = sc.nextLine();

        Cliente cliente = new Cliente(nombre, documento, email);

        // Crear habitaciones con Factory
        Habitacion h1 = HabitacionFactory.crearHabitacion("suite", 101, 150000.0, 2);
        Habitacion h2 = HabitacionFactory.crearHabitacion("estandar", 102, 90000.0, 2);

        sistema.agregarHabitacion(h1);
        sistema.agregarHabitacion(h2);

        // Ingreso de reserva
        try {
            System.out.print("Ingrese el número de habitación (101 o 102): ");
            int numHabitacion = sc.nextInt();

            Habitacion habitacionSeleccionada = sistema.getHabitaciones()
                    .stream()
                    .filter(h -> h.getNumero() == numHabitacion)
                    .findFirst()
                    .orElseThrow(() -> new IllegalArgumentException("Habitación no encontrada"));

            System.out.print("Ingrese fecha de entrada (AAAA-MM-DD): ");
            String entrada = sc.next();
            System.out.print("Ingrese fecha de salida (AAAA-MM-DD): ");
            String salida = sc.next();

            LocalDate fechaEntrada = LocalDate.parse(entrada);
            LocalDate fechaSalida = LocalDate.parse(salida);

            Reserva reserva = new Reserva(cliente, habitacionSeleccionada, fechaEntrada, fechaSalida);
            sistema.agregarReserva(reserva);

            System.out.println("\nReserva creada exitosamente!");
        } catch (Exception e) {
            System.out.println("Error al crear la reserva: " + e.getMessage());
        }

        // Mostrar reservas del cliente
        System.out.println("\n=== Reservas del cliente ===");
        sistema.mostrarReservasCliente(documento);

        // Mostrar precio promedio
        System.out.println("\nPrecio promedio de habitaciones reservadas: " +
                sistema.precioPromedioHabitaciones());

        sc.close();
    }
}

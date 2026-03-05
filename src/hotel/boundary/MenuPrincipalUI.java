package hotel.boundary;

import hotel.control.GestionReservaControl;
import hotel.entity.*;
import java.time.LocalDate;
import java.util.Scanner;

// Interfaz de consola para crear reservas
public class MenuPrincipalUI {
    private GestionReservaControl control;
    private Scanner scanner;

    public MenuPrincipalUI(GestionReservaControl control) {
        this.control = control;
        this.scanner = new Scanner(System.in);
    }

    public void iniciar() {
        System.out.println("Bienvenido al sistema de reservas del hotel");

        System.out.print("Nombre: ");
        String nombre = scanner.nextLine().trim();
        System.out.print("Apellido: ");
        String apellido = scanner.nextLine().trim();
        System.out.print("Telefono: ");
        String telefono = scanner.nextLine().trim();
        System.out.print("Email: ");
        String email = scanner.nextLine().trim();

        Cliente cliente = new Cliente(1, nombre, apellido, telefono, email);

        System.out.println("Tipos disponibles: SIMPLE, DOBLE, SUITE");
        System.out.print("Tipo de habitación: ");
        String tipoStr = scanner.nextLine().trim().toUpperCase();
        TipoHabitacion tipo;
        try {
            tipo = TipoHabitacion.valueOf(tipoStr);
        } catch (IllegalArgumentException e) {
            System.out.println("Tipo de habitación no válido.");
            return;
        }

        try {
            System.out.print("Fecha entrada (YYYY-MM-DD): ");
            LocalDate entrada = LocalDate.parse(scanner.nextLine().trim());
            System.out.print("Fecha salida (YYYY-MM-DD): ");
            LocalDate salida = LocalDate.parse(scanner.nextLine().trim());

            Reserva r = control.crearReserva(cliente, tipo, entrada, salida);
            if (r == null) {
                System.out.println("No hay habitaciones disponibles para las fechas seleccionadas o datos inválidos.");
            } else {
                System.out.println("Reserva creada con ID: " + r.getIdReserva());
                System.out.println("Cliente: " + r.getCliente().getNombreCompleto());
                System.out.println("Habitación: " + r.getHabitacion().getNumero() + " (" + r.getHabitacion().getTipo() + ")");
                System.out.println("Noches: " + java.time.temporal.ChronoUnit.DAYS.between(r.getFechaEntrada(), r.getFechaSalida()));
                System.out.printf("Total: %.2f€\n", r.calcularTotal());
            }
        } catch (Exception e) {
            System.out.println("Error al leer fechas. Asegúrese del formato YYYY-MM-DD.");
        }
    }
}

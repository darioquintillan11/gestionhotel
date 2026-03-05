package hotel.entity;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

// Agrega y gestiona habitaciones y reservas
public class Hotel {
    private List<Habitacion> habitaciones;
    private List<Reserva> reservas;

    public Hotel() {
        this.habitaciones = new ArrayList<>();
        this.reservas = new ArrayList<>();
    }

    public void agregarHabitacion(Habitacion h) {
        if (h != null) habitaciones.add(h);
    }

    // Busca una habitación disponible del tipo solicitado
    public Habitacion buscarHabitacionDisponible(TipoHabitacion tipo, LocalDate entrada, LocalDate salida) {
        for (Habitacion h : habitaciones) {
            if (h.getTipo() == tipo && h.estaDisponible(entrada, salida)) {
                return h;
            }
        }
        return null;
    }

    public void registrarReserva(Reserva r) {
        if (r != null) {
            reservas.add(r);
            r.getHabitacion().agregarReserva(r);
        }
    }

    public List<Habitacion> getHabitaciones() {
        return habitaciones;
    }

    public List<Reserva> getReservas() {
        return reservas;
    }
}

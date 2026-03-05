package hotel.control;

import hotel.entity.*;
import java.time.LocalDate;

// Control que maneja la lógica de creación y cancelación de reservas
public class GestionReservaControl {
    private Hotel hotel;
    private int contadorReservas;

    public GestionReservaControl(Hotel hotel) {
        this.hotel = hotel;
        this.contadorReservas = 1;
    }

    // Crea una reserva si hay habitación disponible
    public Reserva crearReserva(Cliente cliente, TipoHabitacion tipo, LocalDate entrada, LocalDate salida) {
        if (cliente == null || tipo == null || entrada == null || salida == null) return null;
        if (!entrada.isBefore(salida)) return null;

        Habitacion h = hotel.buscarHabitacionDisponible(tipo, entrada, salida);
        if (h == null) return null;

        int id = contadorReservas++;
        Reserva r = new Reserva(id, entrada, salida, cliente, h);
        hotel.registrarReserva(r);
        return r;
    }

    // Cancela una reserva por id
    public boolean cancelarReserva(int idReserva) {
        for (Reserva r : hotel.getReservas()) {
            if (r.getIdReserva() == idReserva) {
                r.cancelar();
                return true;
            }
        }
        return false;
    }

    public Hotel getHotel() {
        return hotel;
    }
}

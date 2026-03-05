package hotel.entity;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

// Representa una habitación del hotel
public class Habitacion {
    private int numero;
    private TipoHabitacion tipo;
    private double precioPorNoche;
    private EstadoHabitacion estado;
    private List<Reserva> reservas;

    public Habitacion(int numero, TipoHabitacion tipo, double precioPorNoche) {
        this.numero = numero;
        this.tipo = tipo;
        this.precioPorNoche = precioPorNoche;
        this.estado = EstadoHabitacion.DISPONIBLE;
        this.reservas = new ArrayList<>();
    }

    public int getNumero() {
        return numero;
    }

    public TipoHabitacion getTipo() {
        return tipo;
    }

    public double getPrecioPorNoche() {
        return precioPorNoche;
    }

    public EstadoHabitacion getEstado() {
        return estado;
    }

    public List<Reserva> getReservas() {
        return reservas;
    }

    public void agregarReserva(Reserva r) {
        if (r != null) {
            reservas.add(r);
            this.estado = EstadoHabitacion.OCUPADA;
        }
    }

    // Verifica disponibilidad entre dos fechas (no se permiten solapamientos)
    public boolean estaDisponible(LocalDate entrada, LocalDate salida) {
        if (entrada == null || salida == null || !entrada.isBefore(salida)) {
            return false;
        }
        if (this.estado == EstadoHabitacion.MANTENIMIENTO) return false;

        for (Reserva r : reservas) {
            if (r.getEstado() == EstadoReserva.CANCELADA || r.getEstado() == EstadoReserva.FINALIZADA) {
                continue; // no bloquea
            }
            // Si las fechas se solapan: (entrada < r.salida) && (salida > r.entrada)
            if (entrada.isBefore(r.getFechaSalida()) && salida.isAfter(r.getFechaEntrada())) {
                return false;
            }
        }

        return true;
    }
}

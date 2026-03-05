package hotel.entity;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.List;

// Representa una reserva de habitación
public class Reserva {
    private int idReserva;
    private LocalDate fechaEntrada;
    private LocalDate fechaSalida;
    private EstadoReserva estado;
    private Cliente cliente;
    private Habitacion habitacion;
    private List<ServicioAdicional> servicios;

    public Reserva(int idReserva, LocalDate fechaEntrada, LocalDate fechaSalida, Cliente cliente, Habitacion habitacion) {
        this.idReserva = idReserva;
        this.fechaEntrada = fechaEntrada;
        this.fechaSalida = fechaSalida;
        this.cliente = cliente;
        this.habitacion = habitacion;
        this.estado = EstadoReserva.ACTIVA;
        this.servicios = new ArrayList<>();
    }

    public int getIdReserva() {
        return idReserva;
    }

    public LocalDate getFechaEntrada() {
        return fechaEntrada;
    }

    public LocalDate getFechaSalida() {
        return fechaSalida;
    }

    public EstadoReserva getEstado() {
        return estado;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public Habitacion getHabitacion() {
        return habitacion;
    }

    public List<ServicioAdicional> getServicios() {
        return servicios;
    }

    public void agregarServicio(ServicioAdicional s) {
        if (s != null) {
            servicios.add(s);
        }
    }

    // Calcula el total en base a noches * precio por noche + servicios
    public double calcularTotal() {
        long noches = ChronoUnit.DAYS.between(fechaEntrada, fechaSalida);
        if (noches < 0) noches = 0;
        double totalHabitacion = noches * habitacion.getPrecioPorNoche();
        double totalServicios = servicios.stream().mapToDouble(ServicioAdicional::getPrecio).sum();
        return totalHabitacion + totalServicios;
    }

    public void cancelar() {
        this.estado = EstadoReserva.CANCELADA;
    }
}

package hotel.boundary;

import hotel.control.GestionReservaControl;
import hotel.entity.*;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;

// Interfaz gráfica Swing para crear reservas de forma sencilla y agradable
public class HotelSwingUI extends JFrame {
    private GestionReservaControl control;

    private JTextField tfNombre;
    private JTextField tfApellido;
    private JTextField tfTelefono;
    private JTextField tfEmail;
    private JComboBox<TipoHabitacion> cbTipo;
    private JTextField tfEntrada;
    private JTextField tfSalida;
    private JButton btnReservar;
    private JLabel lbResultado;

    public HotelSwingUI(GestionReservaControl control) {
        super("Gestión de Reservas - Hotel");
        this.control = control;
        initComponents();
        pack();
    }

    private void initComponents() {
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JPanel content = new JPanel(new BorderLayout(12,12));
        content.setBorder(BorderFactory.createEmptyBorder(12,12,12,12));

        // Formulario
        JPanel form = new JPanel(new GridBagLayout());
        GridBagConstraints c = new GridBagConstraints();
        c.insets = new Insets(6,6,6,6);
        c.fill = GridBagConstraints.HORIZONTAL;

        int row = 0;

        tfNombre = new JTextField(20);
        addRow(form, c, row++, "Nombre:", tfNombre);
        tfApellido = new JTextField(20);
        addRow(form, c, row++, "Apellido:", tfApellido);
        tfTelefono = new JTextField(20);
        addRow(form, c, row++, "Teléfono:", tfTelefono);
        tfEmail = new JTextField(20);
        addRow(form, c, row++, "Email:", tfEmail);

        cbTipo = new JComboBox<>(TipoHabitacion.values());
        addRow(form, c, row++, "Tipo habitación:", cbTipo);

        tfEntrada = new JTextField(10);
        addRow(form, c, row++, "Fecha entrada (YYYY-MM-DD):", tfEntrada);
        tfSalida = new JTextField(10);
        addRow(form, c, row++, "Fecha salida (YYYY-MM-DD):", tfSalida);

        btnReservar = new JButton("Crear Reserva");
        btnReservar.addActionListener(this::onReservar);

        lbResultado = new JLabel(" ");
        lbResultado.setVerticalAlignment(SwingConstants.TOP);

        JPanel bottom = new JPanel(new BorderLayout());
        bottom.add(btnReservar, BorderLayout.NORTH);
        bottom.add(lbResultado, BorderLayout.CENTER);

        content.add(form, BorderLayout.CENTER);
        content.add(bottom, BorderLayout.SOUTH);

        setContentPane(content);
    }

    private void addRow(JPanel panel, GridBagConstraints c, int row, String label, Component comp) {
        c.gridy = row;
        c.gridx = 0;
        c.weightx = 0.0;
        panel.add(new JLabel(label), c);
        c.gridx = 1;
        c.weightx = 1.0;
        panel.add(comp, c);
    }

    private void onReservar(ActionEvent e) {
        String nombre = tfNombre.getText().trim();
        String apellido = tfApellido.getText().trim();
        String telefono = tfTelefono.getText().trim();
        String email = tfEmail.getText().trim();
        TipoHabitacion tipo = (TipoHabitacion) cbTipo.getSelectedItem();

        if (nombre.isEmpty() || apellido.isEmpty()) {
            showMessage("El nombre y apellido son obligatorios.");
            return;
        }

        LocalDate entrada;
        LocalDate salida;
        try {
            entrada = LocalDate.parse(tfEntrada.getText().trim());
            salida = LocalDate.parse(tfSalida.getText().trim());
        } catch (DateTimeParseException ex) {
            showMessage("Formato de fecha inválido. Use YYYY-MM-DD.");
            return;
        }

        if (!entrada.isBefore(salida)) {
            showMessage("La fecha de entrada debe ser anterior a la de salida.");
            return;
        }

        Cliente cliente = new Cliente(1, nombre, apellido, telefono, email);
        Reserva r = control.crearReserva(cliente, tipo, entrada, salida);
        if (r == null) {
            showMessage("No hay habitaciones disponibles para esas fechas.");
        } else {
            StringBuilder sb = new StringBuilder();
            sb.append(String.format("Reserva creada (ID: %d)\n", r.getIdReserva()));
            sb.append(String.format("Cliente: %s\n", r.getCliente().getNombreCompleto()));
            sb.append(String.format("Habitación: %d (%s)\n", r.getHabitacion().getNumero(), r.getHabitacion().getTipo()));
            long noches = java.time.temporal.ChronoUnit.DAYS.between(r.getFechaEntrada(), r.getFechaSalida());
            sb.append(String.format("Noches: %d\n", noches));
            sb.append(String.format("Total: %.2f €\n", r.calcularTotal()));

            showMessage(sb.toString());
        }
    }

    private void showMessage(String text) {
        lbResultado.setText("<html>" + text.replaceAll("\n", "<br>") + "</html>");
    }
}

package hotel.main;

import hotel.entity.*;
import hotel.control.GestionReservaControl;
import hotel.boundary.HotelSwingUI;
import javax.swing.UIManager;
import javax.swing.UnsupportedLookAndFeelException;

// Punto de entrada de la aplicación: lanza la interfaz gráfica Swing
public class Main {
    public static void main(String[] args) {
        Hotel hotel = new Hotel();

        // Agregar habitaciones de ejemplo
        hotel.agregarHabitacion(new Habitacion(101, TipoHabitacion.SIMPLE, 50.0));
        hotel.agregarHabitacion(new Habitacion(102, TipoHabitacion.DOBLE, 80.0));
        hotel.agregarHabitacion(new Habitacion(201, TipoHabitacion.SUITE, 150.0));

        GestionReservaControl control = new GestionReservaControl(hotel);

        // Intentar look-and-feel moderno (Nimbus) si está disponible
        try {
            for (UIManager.LookAndFeelInfo info : UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException | InstantiationException | IllegalAccessException | UnsupportedLookAndFeelException ex) {
            // Ignorar y usar L&F por defecto
        }

        javax.swing.SwingUtilities.invokeLater(() -> {
            HotelSwingUI ui = new HotelSwingUI(control);
            ui.setLocationRelativeTo(null);
            ui.setVisible(true);
        });
    }
}

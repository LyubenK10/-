package cars;

import javax.swing.SwingUtilities;
import javax.swing.UIManager;

/** Application entry point. */
public class Main {

    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception ignored) {
            // fall back to the default look and feel
        }

        // Swing components must be created on the Event Dispatch Thread
        SwingUtilities.invokeLater(() -> new MainWindow().setVisible(true));
    }
}

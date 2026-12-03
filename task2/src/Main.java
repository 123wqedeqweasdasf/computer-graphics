import java.awt.Color;
import javax.swing.JFrame;
import javax.swing.SwingUtilities;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(Main::showWindow);
    }

    private static void showWindow() {
        JFrame window = new JFrame("DDA");
        window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        window.setSize(500, 300);
        window.getContentPane().setBackground(Color.WHITE);
        window.setLocationRelativeTo(null);
        window.setVisible(true);
    }
}
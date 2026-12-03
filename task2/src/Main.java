import java.awt.Color;
import java.awt.image.BufferedImage;
import javax.swing.ImageIcon;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.SwingUtilities;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(Main::showWindow);
    }

    private static void showWindow() {
        BufferedImage image = new BufferedImage(500, 300, BufferedImage.TYPE_INT_ARGB);

        drawLine(image, 40, 50, 440, 50, Color.RED, Color.BLUE);
        drawLine(image, 40, 90, 440, 250, Color.BLUE, Color.RED);
        drawLine(image, 80, 260, 80, 150, Color.RED, Color.BLUE);

        JLabel canvas = new JLabel(new ImageIcon(image));
        canvas.setOpaque(true);
        canvas.setBackground(Color.WHITE);

        JFrame window = new JFrame("DDA");
        window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        window.add(canvas);
        window.pack();
        window.setLocationRelativeTo(null);
        window.setVisible(true);
    }

    private static void drawLine(BufferedImage image, int x1, int y1,
                                 int x2, int y2, Color start, Color end) {
        int dx = x2 - x1;
        int dy = y2 - y1;
        int steps = Math.max(Math.abs(dx), Math.abs(dy));

        if (steps == 0) {
            image.setRGB(x1, y1, start.getRGB());
            return;
        }

        double stepX = (double) dx / steps;
        double stepY = (double) dy / steps;
        boolean widerThanTall = Math.abs(dx) >= Math.abs(dy);

        for (int i = 0; i <= steps; i++) {
            int x = (int) Math.round(x1 + stepX * i);
            int y = (int) Math.round(y1 + stepY * i);
            double t = (double) i / steps;

            int red = (int) Math.round(start.getRed() + (end.getRed() - start.getRed()) * t);
            int green = (int) Math.round(start.getGreen() + (end.getGreen() - start.getGreen()) * t);
            int blue = (int) Math.round(start.getBlue() + (end.getBlue() - start.getBlue()) * t);
            int rgb = new Color(red, green, blue).getRGB();

            for (int offset = -1; offset <= 1; offset++) {
                int px = widerThanTall ? x : x + offset;
                int py = widerThanTall ? y + offset : y;

                if (px >= 0 && px < image.getWidth() && py >= 0 && py < image.getHeight()) {
                    image.setRGB(px, py, rgb);
                }
            }
        }
    }
}
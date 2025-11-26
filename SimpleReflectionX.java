
import javax.swing.*;
import java.awt.*;

public class SimpleReflectionX extends JPanel {

    // Original point
    int x = 200;
    int y = 150;

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        int width = getWidth();
        int height = getHeight();

        // X-axis is horizontal center
        int xAxisY = height / 2;

        // Draw X-axis
        g.setColor(Color.BLACK);
        g.drawLine(0, xAxisY, width, xAxisY);

        // Draw original point (RED)
        g.setColor(Color.RED);
        g.fillOval(x - 5, y - 5, 10, 10);

        // Reflection across X-axis
        int reflectedY = 2 * xAxisY - y;

        // Draw reflected point (BLUE)
        g.setColor(Color.BLUE);
        g.fillOval(x - 5, reflectedY - 5, 10, 10);
    }

    @Override
    public Dimension getPreferredSize() {
        return new Dimension(600, 400);
    }

    public static void main(String[] args) {
        JFrame f = new JFrame("Simple Reflection in X-Axis");
        // f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f.add(new SimpleReflectionX());
        f.pack();
        // f.setLocationRelativeTo(null);
        f.setVisible(true);
    }
}


import javax.swing.*;
import java.awt.*;

public class ScaleFixedPoint extends JPanel {

    // Original point
    int x = 150;
    int y = 150;

    // Fixed point (scaling center)
    int fx = 100;
    int fy = 100;

    // Scaling factors
    double sx = 1.5;  // scale in x direction
    double sy = 1.5;  // scale in y direction

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        // Draw fixed point (BLACK)
        g.setColor(Color.BLACK);
        g.fillOval(fx - 5, fy - 5, 10, 10);

        // Draw original point (RED)
        g.setColor(Color.RED);
        g.fillOval(x - 5, y - 5, 10, 10);

        // Apply scaling about fixed point
        int newX = (int)(fx + sx * (x - fx));
        int newY = (int)(fy + sy * (y - fy));

        // Draw scaled point (BLUE)
        g.setColor(Color.BLUE);
        g.fillOval(newX - 5, newY - 5, 10, 10);

        // Draw lines for connection
        g.setColor(Color.GRAY);
        g.drawLine(fx, fy, x, y);
        g.drawLine(fx, fy, newX, newY);
    }

    public static void main(String[] args) {
        JFrame f = new JFrame("Scaling About a Fixed Point");
        f.add(new ScaleFixedPoint());
        f.setSize(500, 500);
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f.setVisible(true);
    }
}

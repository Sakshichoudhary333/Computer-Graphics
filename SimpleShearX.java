
import javax.swing.*;
import java.awt.*;

public class SimpleShearX extends JPanel {

    int x = 100;      // original point
    int y = 100;
    double sh = 0.5;  // shear factor (change it to see different effects)

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        // Draw original point (RED)
        g.setColor(Color.RED);
        g.fillOval(x - 5, y - 5, 10, 10);

        // Apply shear in X direction
        int newX = (int)(x + sh * y);
        int newY = y;

        // Draw sheared point (BLUE)
        g.setColor(Color.BLUE);
        g.fillOval(newX - 5, newY - 5, 10, 10);

        // Draw guiding lines
        g.setColor(Color.GRAY);
        g.drawLine(0, y, 400, y);     // horizontal line through the point
    }

    public static void main(String[] args) {
        JFrame f = new JFrame("Shear in X Direction");
        SimpleShearX panel = new SimpleShearX();

        f.add(panel);
        f.setSize(500, 500);
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f.setVisible(true);
    }
}

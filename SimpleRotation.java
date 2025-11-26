
import javax.swing.*;
import java.awt.*;

public class SimpleRotation extends JPanel {

    int x = 100;        // original point
    int y = 50;
    double angle = 45;  // rotation angle in degrees

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        // Draw original point (RED)
        g.setColor(Color.RED);
        g.fillOval(x - 5, y - 5, 10, 10);

        // Convert angle to radians
        double theta = Math.toRadians(angle);

        // Apply rotation about origin
        int newX = (int) (x * Math.cos(theta) - y * Math.sin(theta));
        int newY = (int) (x * Math.sin(theta) + y * Math.cos(theta));

        // Draw rotated point (BLUE)
        g.setColor(Color.BLUE);
        g.fillOval(newX - 5, newY - 5, 10, 10);
    }

    public static void main(String[] args) {
        JFrame f = new JFrame("Simple Rotation");
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f.setSize(400, 400);
        f.add(new SimpleRotation());
        f.setVisible(true);
    }
}

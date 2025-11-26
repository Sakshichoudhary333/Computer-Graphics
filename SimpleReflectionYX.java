
import javax.swing.*;
import java.awt.*;

public class SimpleReflectionYX extends JPanel {

    // Original point
    int x = 200;
    int y = 150;

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        int width = getWidth();
        int height = getHeight();

        // Draw the line y = x (diagonal line)
        g.setColor(Color.BLACK);
        g.drawLine(0, 0, width, height);

        // Draw original point (RED)
        g.setColor(Color.RED);
        g.fillOval(x - 5, y - 5, 10, 10);

        // Reflection: swap x and y
        int reflectedX = y;
        int reflectedY = x;

        // Draw reflected point (BLUE)
        g.setColor(Color.BLUE);
        g.fillOval(reflectedX - 5, reflectedY - 5, 10, 10);
    }

    @Override
    public Dimension getPreferredSize() {
        return new Dimension(600, 600);
    }

    public static void main(String[] args) {
        JFrame f = new JFrame("Simple Reflection in Line y = x");
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f.add(new SimpleReflectionYX());
        f.pack();
        f.setLocationRelativeTo(null);
        f.setVisible(true);
    }
}

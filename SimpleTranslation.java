
import javax.swing.*;
import java.awt.*;

public class SimpleTranslation extends JPanel {

    // Original point
    int x = 100;
    int y = 100;

    // Translation distances
    int tx = 150; // move right
    int ty = 100; // move down

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        // Draw original point (RED)
        g.setColor(Color.RED);
        g.fillOval(x - 5, y - 5, 10, 10);

        // Apply translation
        int newX = x + tx;
        int newY = y + ty;

        // Draw translated point (BLUE)
        g.setColor(Color.BLUE);
        g.fillOval(newX - 5, newY - 5, 10, 10);

        // Optional: draw line connecting points
        g.setColor(Color.GRAY);
        g.drawLine(x, y, newX, newY);
    }

    @Override
    public Dimension getPreferredSize() {
        return new Dimension(500, 500);
    }

    public static void main(String[] args) {
        // JFrame f = new JFrame("2D Translation");
        // // f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // f.add(new SimpleTranslation());
        // f.pack();
        // f.setLocationRelativeTo(null);
        JFrame frame = new JFrame("Line DDA Algorithm");
        LineDDA panel = new LineDDA();
        frame.add(panel);
        frame.setSize(1000, 1000);
        frame.setVisible(true);
    }
}

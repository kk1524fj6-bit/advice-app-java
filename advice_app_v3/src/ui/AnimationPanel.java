package ui;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.event.ActionEvent;

import javax.swing.JButton;
import javax.swing.JPanel;
import javax.swing.Timer;

public class AnimationPanel extends JPanel {

    private double angle = 0;
    private Timer timer;
    private JButton centerButton;
    private boolean running = false;

    public AnimationPanel(MainFrame frame) {

        setLayout(null);
        setBackground(Color.BLACK);

        centerButton = new JButton("START");
        centerButton.setBounds(140, 220, 120, 40);
        add(centerButton);

        timer = new Timer(30, (ActionEvent e) -> {
            angle += 0.05;
            repaint();
        });

        centerButton.addActionListener(e -> {
            if (!running) {
                running = true;
                centerButton.setText("STOP");
                timer.start();
            } else {
                timer.stop();
                frame.showResult(); // ★ 変更
            }
        });
    }

    public void reset() {
        timer.stop();
        angle = 0;
        running = false;
        centerButton.setText("START");
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        Graphics2D g2 = (Graphics2D) g;
        g2.setColor(Color.WHITE);

        int w = getWidth();
        int h = getHeight();
        int cx = w / 2;
        int cy = h / 2;
        int r = 150;

        g2.drawOval(cx - r, cy - r, r * 2, r * 2);

        int x = (int) (cx + r * Math.cos(angle));
        int y = (int) (cy + r * Math.sin(angle));

        g2.setColor(Color.YELLOW);
        g2.fillOval(x - 5, y - 5, 10, 10);
    }
}

package ui;

import java.awt.BorderLayout;
import java.net.URL;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;

public class StartPanel extends JPanel {

    public StartPanel(MainFrame frame) {

        setLayout(new BorderLayout());

        // 表紙画像
        URL url = getClass().getResource("/images/cover1.jpg");
        JLabel imageLabel = new JLabel();
        imageLabel.setHorizontalAlignment(JLabel.CENTER);

        if (url != null) {
            imageLabel.setIcon(new ImageIcon(url));
        } else {
            imageLabel.setText("表紙画像が見つかりません");
        }

        // スタートボタン
        JButton startButton = new JButton("始める");
        startButton.addActionListener(e -> {
            frame.showScreen(MainFrame.ANIMATION);
        });

        add(imageLabel, BorderLayout.CENTER);
        add(startButton, BorderLayout.SOUTH);
    }
}

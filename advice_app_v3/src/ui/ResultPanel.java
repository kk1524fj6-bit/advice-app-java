package ui;

import java.awt.BorderLayout;
import java.net.URL;

import javax.swing.BoxLayout;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;

import logic.AdviceLogic;
import logic.AdviceResult;

public class ResultPanel extends JPanel {

    private JLabel imageLabel;
    private JLabel textLabel;

    public ResultPanel(MainFrame frame) {

        setLayout(new BorderLayout());

        JPanel centerPanel = new JPanel();
        centerPanel.setLayout(new BoxLayout(centerPanel, BoxLayout.Y_AXIS));

        imageLabel = new JLabel();
        textLabel = new JLabel();

        centerPanel.add(imageLabel);
        centerPanel.add(textLabel);

        JButton backButton = new JButton("戻る");
        backButton.addActionListener(e -> {
            frame.restart();
        });

        add(centerPanel, BorderLayout.CENTER);
        add(backButton, BorderLayout.SOUTH);
    }

    // ★ RESULT表示直前に呼ばれる
    
    public void updateResult() {
        AdviceResult result = AdviceLogic.draw();

        // 日本語を表示する場合
        textLabel.setText(result.getWord());

        imageLabel.setIcon(null);

        if (result.getImagePath() != null) {
            URL url = getClass().getResource(result.getImagePath());
            if (url != null) {
                imageLabel.setIcon(new ImageIcon(url));
            } else {
                textLabel.setText("画像が見つかりません");
            }
        }
        textLabel.setText(
        	    "<html>" +
        	    result.getWord() +
        	    "<br><br>" +
        	    "<small>" + result.getEngWord() + "</small>" +
        	    "</html>"
        	);

    }
    

}

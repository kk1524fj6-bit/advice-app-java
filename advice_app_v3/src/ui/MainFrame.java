package ui;

import java.awt.CardLayout;

import javax.swing.JFrame;
import javax.swing.JPanel;

public class MainFrame extends JFrame {

    public static final String START = "START";
    public static final String ANIMATION = "ANIMATION";
    public static final String RESULT = "RESULT";

    private CardLayout cardLayout;
    private JPanel cardPanel;

    private ResultPanel resultPanel;
    private AnimationPanel animationPanel;

    public MainFrame() {

        setTitle("アドバイスアプリ");
        setSize(400, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        cardLayout = new CardLayout();
        cardPanel = new JPanel(cardLayout);

        StartPanel startPanel = new StartPanel(this);
        animationPanel = new AnimationPanel(this);
        resultPanel = new ResultPanel(this);

        cardPanel.add(startPanel, START);
        cardPanel.add(animationPanel, ANIMATION);
        cardPanel.add(resultPanel, RESULT);

        add(cardPanel);
    }

    public void showScreen(String name) {
        cardLayout.show(cardPanel, name);
    }

    // ★ RESULT専用
    public void showResult() {
        resultPanel.updateResult();
        showScreen(RESULT);
    }

    // ★ やり直し
    public void restart() {
        animationPanel.reset();
        showScreen(START);
    }
}

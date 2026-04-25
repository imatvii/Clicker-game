
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class ClickableArea extends JPanel {
    public static int count = 1;
    private int x;
    private int y;
    private int w;
    private int h;   
    private JButton clickButton;
 
    private JPanel clickPanel; // Panel to capture mouse events
    public static int score;
    FatGuy piggy;
    public ClickableArea(int x, int y, int w, int h, FatGuy piggy) {
        this.x = x;
        this.y = y;
        this.w = w;
        this.h = h;
        score = 0;

        setBounds(x, y, w, h);
        setBackground(Color.BLACK);
        addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                score++;
                piggy.SubtractFat(count);
            }
        });
        setVisible(true);
    }
    public int getScore(){
        return (score);
    }
}
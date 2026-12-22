/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package week.pkg13;


import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class MoveBallPanel extends JPanel {

    int x = 400, y = 250;
    int targetX = 400, targetY = 250;

    Timer timer;

    public MoveBallPanel() {

        setPreferredSize(new Dimension(800, 500));

        addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                targetX = e.getX();
                targetY = e.getY();
            }
        });

        timer = new Timer(20, e -> {

            if (x < targetX) x += 5;
            if (x > targetX) x -= 5;

            if (y < targetY) y += 5;
            if (y > targetY) y -= 5;

            repaint();
        });

        timer.start();
    }

    public void paintComponent(Graphics g) {
        super.paintComponent(g);

        g.setColor(Color.BLUE);
        g.fillOval(x - 15, y - 15, 30, 30);
    }

   
}

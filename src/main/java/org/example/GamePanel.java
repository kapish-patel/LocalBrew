package org.example;

import Entity.Player;

import javax.swing.*;
import java.awt.*;

public class GamePanel extends JPanel implements Runnable {


    final int FPS = 100;
    int originalTileSize = 16;
    int scale = 3;

    int tileSize = originalTileSize * scale;

    Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
    int width = (int) screenSize.getWidth();
    int height = (int) screenSize.getHeight();

    int maxScreenCols = width / tileSize;
    int maxScreenRows = height / tileSize;

    final int screenWidth = maxScreenCols * tileSize;
    final int screenHeight = maxScreenRows * tileSize;

    KeyHandler keyHandler = new KeyHandler();

    Player player = new Player(this, keyHandler);

    Thread gameThread;

    public GamePanel() {
        this.setPreferredSize(new Dimension(screenWidth, screenHeight));
        this.setBackground(Color.white);
        this.addKeyListener(keyHandler);
        this.setFocusable(true);
    }

    public void startGameThread(){
        gameThread = new Thread(this);
        gameThread.start();
    }

    @Override
    public void run() {
        update();
        repaint();
    }

    private void update() {
        player.update();
    }

    public void paintComponent(Graphics graphics){
        super.paintComponent(graphics);
        Graphics2D graphics2D = (Graphics2D) graphics;
        graphics2D.setColor(Color.RED);
        graphics2D.fillRect(100, 100, tileSize, tileSize); graphics2D.dispose();
        graphics2D.dispose();
    }
}

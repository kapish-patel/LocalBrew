package org.example;

import Entity.Player;
import Entity.Tile.TileManager;

import javax.swing.*;
import java.awt.*;

public class GamePanel extends JPanel implements Runnable {

    // =========================
    // FPS / TIMING
    // =========================
    final int FPS = 60;
    final long SECOND = 1_000_000_000L;

    // =========================
    // ISO TILE SIZE
    // =========================
    int originalTileSize = 16;

    int scale = 2;
    int tileSize = originalTileSize * scale;

    // =========================
    // SCREEN SIZE
    // =========================
    Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();

    int screenWidth = (int) screenSize.getWidth();
    int screenHeight = (int) screenSize.getHeight();

    // =========================
    // WORLD SIZE
    // =========================
    int worldCols = 50;
    int worldRows = 25;

    // =========================
    // GAME OBJECTS
    // =========================
    KeyHandler keyHandler = new KeyHandler();
    Player player = new Player(keyHandler);
    TileManager tileManager;
    Thread gameThread;

    // =========================
    // CONSTRUCTOR
    // =========================
    public GamePanel() {

        this.setPreferredSize(screenSize);
        this.setBackground(Color.BLACK);
        this.setFocusable(true);
        this.addKeyListener(keyHandler);

        tileManager = new TileManager();
    }

    // =========================
    // GAME LOOP
    // =========================
    public void startGameThread() {
        gameThread = new Thread(this);
        gameThread.start();
    }

    @Override
    public void run() {

        double drawInterval = (double) SECOND / FPS;
        double delta = 0;

        long lastTime = System.nanoTime();
        long currentTime;

        while (gameThread != null) {

            currentTime = System.nanoTime();
            delta += (currentTime - lastTime) / drawInterval;
            lastTime = currentTime;

            if (delta >= 1) {
                update();
                repaint();
                delta--;
            }
        }
    }

    // =========================
    // UPDATE
    // =========================
    private void update() {
        player.update();
    }

    // =========================
    // RENDER
    // =========================
    @Override
    public void paintComponent(Graphics graphics) {

        super.paintComponent(graphics);
        Graphics2D graphics2D = (Graphics2D) graphics;
//        drawGrid(graphics2D);
        tileManager.print(graphics2D, tileSize, worldCols, worldRows);
        player.print(graphics2D, tileSize);
        graphics2D.dispose();
    }

    // =========================
    // GRID DEBUG
    // =========================
    private void drawGrid(Graphics2D graphics2D) {
        graphics2D.setColor(Color.LIGHT_GRAY);

        for (int i = 0; i < worldRows; i++) {
            graphics2D.drawLine(i * tileSize, 0, i * tileSize, screenHeight);
        }
        for (int j = 0; j < worldCols; j++) {
            graphics2D.drawLine(0, j * tileSize, screenWidth, j * tileSize);
        }
    }
}
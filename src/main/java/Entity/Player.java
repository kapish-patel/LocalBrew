package Entity;

import org.example.GamePanel;
import org.example.KeyHandler;

public class Player extends Entity{

    GamePanel gamePanel;
    KeyHandler keyHandler;

    public Player (GamePanel gamePanel, KeyHandler keyHandler){
        this.gamePanel = gamePanel;
        this.keyHandler = keyHandler;
    }

    public void update(){
        entityX += speed;
        entityY += speed;
        entityX -= speed;
        entityY -= speed;
    }

    public int getPlayerX(){
        return this.entityX;
    }
    public int getPlayerY(){
        return this.entityY;
    }
}

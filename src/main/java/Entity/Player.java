package Entity;

import Animation.Animation;
import Utility.SpriteLoader;
import org.example.KeyHandler;

import java.awt.*;
import java.awt.image.BufferedImage;

public class Player extends Entity{

    private final KeyHandler keyHandler;

    private int entityX;
    private int entityY;
    private int speed;

    private Animation walkUp;
    private Animation walkDown;
    private Animation walkLeft;
    private Animation walkRight;
    private Animation idle;

    private final SpriteLoader resourceLoader = new SpriteLoader();

    private BufferedImage  playerSprite ;

    public Player (KeyHandler keyHandler){
        this.keyHandler = keyHandler;
        setDefaultValues();
        setPlayerSprite();
        direction = "IDLE";
    }

    private void setDefaultValues(){
        entityX = 100;
        entityY = 100;
        speed = 6;
    }

    private void setPlayerSprite(){
        BufferedImage[] walkupFrames = resourceLoader.getSprites(new String[]{"/Player/walk_up_1.png", "/Player/walk_up_2.png"});
        BufferedImage[] idleFrames = resourceLoader.getSprites(new String[]{"/Player/idle_1.png", "/Player/idle_2.png"});
        BufferedImage[] walkLeftFrames = resourceLoader.getSprites(new String[]{"/Player/walk_left_1.png", "/Player/walk_left_2.png"});
        BufferedImage[] walkRightFrames = resourceLoader.getSprites(new String[]{"/Player/walk_right_1.png", "/Player/walk_right_2.png"});
        BufferedImage[] walkDownFrames = resourceLoader.getSprites(new String[]{"/Player/walk_down_1.png", "/Player/walk_down_2.png"});

        walkUp = new Animation(walkupFrames, 10);
        walkDown = new Animation(walkDownFrames, 10);
        walkLeft = new Animation(walkLeftFrames, 10);
        walkRight = new Animation(walkRightFrames, 10);
        idle = new Animation(idleFrames, 10);

        playerSprite = idle.getCurrentFrame();
    }

    public void update(){
        if(keyHandler.isUpPressed()) {
            entityY -= speed;
            walkUp.update();
            direction = "UP";
            return;
        }
        if(keyHandler.isDownPressed()) {
            entityY += speed;
            walkDown.update();
            direction = "DOWN";
            return;
        }
        if(keyHandler.isRightPressed()) {
            entityX += speed;
            walkRight.update();
            direction = "RIGHT";
            return;
        }
        if(keyHandler.isLeftPressed()) {
            entityX -= speed;
            walkLeft.update();
            direction = "LEFT";
            return;
        }

        direction = "IDLE";
        idle.update();
    }

    public void print(Graphics2D graphics2D, int tileSize){

        switch (direction){
            case "UP":
                playerSprite = walkUp.getCurrentFrame();
                break;
            case "DOWN":
                playerSprite = walkDown.getCurrentFrame();
                break;
            case "LEFT":
                playerSprite = walkLeft.getCurrentFrame();
                break;
            case "RIGHT":
                playerSprite = walkRight.getCurrentFrame();
                break;
            case "IDLE":
                playerSprite = idle.getCurrentFrame();
                break;
        }
        graphics2D.drawImage(this.playerSprite, this.entityX, this.entityY, tileSize, tileSize, null);
    }
}

package Animation;

import java.awt.image.BufferedImage;
import java.nio.Buffer;

public class Animation {

    private BufferedImage [] frames;
    private int currentFrame;
    private int frameCounter;
    private int frameDelay;

    public Animation(BufferedImage[] frames, int frameDelay){
        this.frames = frames;
        this.frameDelay = frameDelay;
    }

    public BufferedImage getCurrentFrame(){
        return this.frames[currentFrame];
    }

    public void reset(){
        this.currentFrame = 0;
        this.frameDelay = 0;
    }

    public void update(){
        frameCounter += 1;

        if(frameCounter >= frameDelay){
            currentFrame = (currentFrame + 1) % frames.length;
            frameCounter = 0;
        }
    }
}

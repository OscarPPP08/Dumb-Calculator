import java.awt.*;
import java.awt.event.KeyEvent;

public class RobotClass extends Robot {
    public RobotClass() throws AWTException {
        System.out.println("Robot Created");
    }

    public void moveMouse(int x, int y) {
        this.mouseMove(x,y);
    }

    public void pressMouse(int x, int y) {

    }

    public void pressKey(int keyCode) {
        this.keyPress(keyCode);
        this.delay(100);
        this.keyRelease(keyCode);
    }

    public  void holdTwoKeys(int keyCodeOne, int keyCodeTwo) {
        this.keyPress(keyCodeOne);
        this.keyPress(keyCodeTwo);
        this.delay(100);
        this.keyRelease(keyCodeOne);
        this.keyRelease(keyCodeTwo);
    }
}

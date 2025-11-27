package game;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;

public class Bullet {
    private int x;
    private int y;
    private  int speed;
    private Rectangle rectangle;

    public Bullet(int x, int y, int speed){
        this.x = x;
        this.y = y;
        this.speed = speed;
        this.rectangle = new Rectangle(x, y, 5, 10);
        rectangle.setFill(Color.ORANGE);
    }
    public void update(){
        y += speed;
        rectangle.setY(y);
    }

    public Rectangle getRectangle() {
        return rectangle;
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }
}

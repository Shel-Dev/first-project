package game;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Pane;

public class Playership {
    private int x;
    private int y;
    private int speed;
    private ImageView imageView;
    private static final int WIDTH = 70;

    public Playership(int x, int y, int speed, Pane root, String selectedShip){
        this.x = x;
        this.y = y;
        this.speed = speed;
        Image image = new Image("file:" + selectedShip + ".png");
        this.imageView = new ImageView(image);
        imageView.setFitWidth(WIDTH);
        imageView.setFitHeight(70);
        imageView.setTranslateX(x);
        imageView.setTranslateY(y);
        root.getChildren().add(imageView);
    }
    public void moveLeft(){
        if(x>=speed){
            x -= speed;
            imageView.setTranslateX(x);
        }
    }
    public void moveRight(){
        x += speed;
        if(x>600-WIDTH){
            x = 600-WIDTH;
        }
        imageView.setTranslateX(x);
    }
    public void shoot(Board board){
        Bullet bullet = new Bullet(x+WIDTH/2-5, y-20, -10);
        board.addBullet(bullet);
    }
    public void update(){

    }
    public ImageView getImageView() {
        return imageView;
    }
    public int getX() {
        return x;
    }
    public int getY() {
        return y;
    }
}








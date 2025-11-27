package game;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Pane;

public class Enemyship {
    private int x;
    private int y;
    private int speed;
    private int hp;
    private ImageView imageView;

    public Enemyship(int x, int y, int speed, int hp, Pane root){
        this.x = x;
        this.y = y;
        this.speed = speed;
        this.hp = hp;
        Image image = new Image("file:enemyshipp.png");
        this.imageView = new ImageView(image);
        imageView.setFitWidth(80);
        imageView.setFitHeight(80);
        imageView.setTranslateX(x);
        imageView.setTranslateY(y);
        root.getChildren().add(imageView);
    }
    public void update(){
        y += speed;
        imageView.setTranslateY(y);
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    public int getHp() {
        return hp;
    }
    public void setHp(int hp){
        this.hp = hp;
    }

    public ImageView getImageView() {
        return imageView;
    }
}

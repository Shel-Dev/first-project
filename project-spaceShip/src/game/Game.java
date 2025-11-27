package game;
import javafx.scene.paint.Color;
import javafx.animation.AnimationTimer;
import javafx.scene.Scene;
import javafx.scene.input.KeyCode;
import javafx.scene.layout.Pane;
import javafx.scene.text.Font;
import javafx.scene.text.Text;
import javafx.scene.shape.Rectangle;

public class Game {
    private Board board;
    private Player player;
    private boolean IsGameOver;
    private Pane root;
    private Scene scene;
    private Text scoreText;

    public Game(Pane root, Scene scene, String selectedShip) {
        this.root = root;
        this.scene = scene;
        this.player = new Player("player1");
        this.board = new Board(600, 800, root, player, selectedShip);
        this.IsGameOver = false;

        this.scoreText = new Text(10, 30, "score: " + player.getScore());
        scoreText.setFill(Color.WHITE);
        root.getChildren().add(scoreText);
        setupInput();
    }

    public void start() {
        AnimationTimer timer = new AnimationTimer() {
            @Override
            public void handle(long now) {
                if (!IsGameOver) {
                    board.update();
                    scoreText.setText("Score: " + player.getScore());
                    if (board.checkGameOver()) {
                        IsGameOver = true;
                        Rectangle background = new Rectangle(150, 350, 300, 100);
                        background.setFill(Color.WHITE);
                        background.setOpacity(0.7);
                        Text gameOverText = new Text(185, 400, "Game Over !!");
                        Text score = new Text(255, 430, "Score: " + Player.getScore());
                        score.setFill(Color.DARKBLUE);
                        score.setFont(new Font("Arial", 20));
                        gameOverText.setFill(Color.RED);
                        gameOverText.setFont(new Font("Arial", 40));
                        root.getChildren().add(background);
                        root.getChildren().add(gameOverText);
                        root.getChildren().add(score);
                        this.stop();
                    }
                }
            }
        };
        timer.start();
    }
    private void setupInput(){
        scene.setOnKeyPressed(event -> {
            //double newX = player.getTranslateX();
            if (event.getCode() == KeyCode.LEFT) {
                Board.getPlayership().moveLeft();
            }
            else if (event.getCode() == KeyCode.RIGHT) {
                Board.getPlayership().moveRight();
            }
            else if (event.getCode() == KeyCode.SPACE) {
                Board.getPlayership().shoot(board);
            }
        });
    }
}
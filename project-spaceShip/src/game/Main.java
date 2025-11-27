package game;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.Background;
import javafx.scene.layout.BackgroundFill;
import javafx.scene.layout.CornerRadii;
import javafx.scene.layout.Pane;
import javafx.scene.paint.CycleMethod;
import javafx.scene.paint.LinearGradient;
import javafx.stage.Stage;
import javafx.scene.paint.Color;
import javafx.scene.paint.Stop;
import javafx.scene.image.ImageView;
import javafx.scene.shape.Circle;
import javafx.util.Duration;
import javafx.scene.control.Button;
import javafx.scene.text.Text;
import javafx.scene.text.Font;
import java.util.ArrayList;
import java.util.Random;

public class Main extends Application {
    private Pane root;
    private Stage stage;
    private Scene scene;
    private String selectedShip = "ship1";
    private ArrayList<Circle> stars = new ArrayList<>();
    private Random random = new Random();

    @Override
    public void start(Stage primaryStage) {
        stage = primaryStage;
        Menu();
    }
    private void Menu() {
        StackPane menuPane = new StackPane();
        Image backgroundImage = new Image("file:start_background.png");
        if (backgroundImage.isError()) {
            System.out.println("Error loading start_background.png!");
        }
        ImageView backgroundView = new ImageView(backgroundImage);
        backgroundView.setFitWidth(600);
        backgroundView.setFitHeight(800);

        Button startButton = new Button("Start");
        startButton.setStyle("-fx-background-color: #3448DB; -fx-text-fill: white; -fx-font-size: 18px; -fx-padding: 10px 20px; -fx-background-radius: 10;");
        startButton.setOnAction(e -> startGame());

        Button shipsButton = new Button("SpaceShips");
        shipsButton.setStyle("-fx-background-color: #3448DB; -fx-text-fill: white; -fx-font-size: 18px; -fx-padding: 10px 20px; -fx-background-radius: 10;");
        shipsButton.setOnAction(e -> {
            System.out.println("SpaceShips button clicked!");
            ShipSelection();
        });
        StackPane.setAlignment(startButton, Pos.CENTER);
        StackPane.setAlignment(shipsButton, Pos.BOTTOM_CENTER);
        shipsButton.setTranslateY(-310);
        menuPane.getChildren().addAll(backgroundView, startButton, shipsButton);

        scene = new Scene(menuPane, 600, 800);
        stage.setScene(scene);
        stage.setTitle("safine :) ");
        stage.show();
    }
    private void ShipSelection() {
        StackPane shipPane = new StackPane();
        Image shipbackgroundImage = new Image("file:ships_background.png");
        if (shipbackgroundImage.isError()) {
            System.out.println("Error loading background in ship selection!");
        }
        ImageView shipbackgroundView = new ImageView(shipbackgroundImage);
        shipbackgroundView.setFitWidth(600);
        shipbackgroundView.setFitHeight(800);

        Text text = new Text("Please choose one of this spaceships.");
        text.setFill(Color.WHITE);
        text.setFont(new Font(40));
        text.setStyle("-fx-font-weight: bold;");
        text.setTranslateY(-50);

        Image ship1Image = new Image("file:ship1.png");
        if (ship1Image.isError()) {
            System.out.println("Error loading ship1.png!");
        } else {
            System.out.println("ship1.png loaded successfully!");
        }
        ImageView ship1View = new ImageView(ship1Image);
        ship1View.setFitWidth(100);
        ship1View.setFitHeight(100);
        ship1View.setTranslateX(-150);
        ship1View.setOnMouseClicked(e -> {
            selectedShip = "ship1";
            startGame();
        });
        Image ship2Image = new Image("file:ship2.png");
        if (ship2Image.isError()) {
            System.out.println("Error loading ship2.png!");
        } else {
            System.out.println("ship2.png loaded successfully!");
        }
        ImageView ship2View = new ImageView(ship2Image);
        ship2View.setFitWidth(100);
        ship2View.setFitHeight(100);
        ship2View.setTranslateX(150);
        ship2View.setOnMouseClicked(e -> {
            selectedShip = "ship2";
            startGame();
        });
        shipPane.getChildren().addAll(shipbackgroundView, ship1View, ship2View);
        scene = new Scene(shipPane, 600, 800);
        stage.setScene(scene);
        stage.show();
    }
    private void startGame() {
        root = new Pane();
        Stop[] stops = new Stop[]{
                new Stop(0, Color.BLACK),
                new Stop(1, Color.DARKBLUE)
        };
        LinearGradient gradient = new LinearGradient(0, 0, 0, 1, true, CycleMethod.NO_CYCLE, stops);
        root.setBackground(new Background(new BackgroundFill(gradient, CornerRadii.EMPTY, Insets.EMPTY)));
        scene.setRoot(root);
        createStars();

        Game game = new Game(root, scene, selectedShip);
        game.start();

        Timeline timeline = new Timeline(
                new KeyFrame(Duration.seconds(0.5), event -> {
                    for(Circle star : stars){
                        star.setOpacity(random.nextDouble());
                    }
                })
        );
        timeline.setCycleCount(timeline.INDEFINITE);
        timeline.play();
        stage.setScene(scene);
        stage.show();

        root.requestFocus();
    }
    private void createStars() {
        int starcount = 50;
        for(int i=0; i<starcount; i++){
            Circle star = new Circle(random.nextInt(600), random.nextInt(800), 2);
            star.setFill(Color.WHITE);
            star.setOpacity(random.nextDouble());
            stars.add(star);
            root.getChildren().add(star);
        }
    }
    public static void main(String[] args) {
        launch(args);
    }
}
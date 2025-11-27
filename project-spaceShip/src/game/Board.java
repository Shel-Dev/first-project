package game;
import javafx.scene.layout.Pane;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.Random;

public class Board {
    private Cell[][] board;
    private int width;
    private int height;
    private ArrayList<Enemyship> enemies;
    private static Playership playership;
    private ArrayList<Bullet> bullets;
    private Pane root;
    private Player player;
    private Random random;
    private long lastEnemySpawnTime;

    public Board(int width, int height, Pane root, Player player, String selectedShip){
        this.width = width;
        this.height = height;
        this.root = root;
        this.player = player;
        this.board = new Cell[width/10][height/10];
        this.enemies = new ArrayList<>();
        this.bullets = new ArrayList<>();
        this.random = new Random();
        this.playership = new Playership(width/2-35 , height-100 , 20 , root, selectedShip);
        this.lastEnemySpawnTime = System.nanoTime();
        spawnEnemy();
    }
    public void addBullet(Bullet bullet){
        bullets.add(bullet);
        root.getChildren().add(bullet.getRectangle());
    }
    public void update(){
        if((System.nanoTime()-lastEnemySpawnTime)/1_000_000_000.0 > 2){
            spawnEnemy();
            lastEnemySpawnTime=System.nanoTime();
        }
        playership.update();
        Iterator<Enemyship> enemyIterator = enemies.iterator();
        while (enemyIterator.hasNext()){
            Enemyship enemy = enemyIterator.next();
            enemy.update();
            if(enemy.getY() > height){
                enemyIterator.remove();
                root.getChildren().remove(enemy.getImageView());
            }
        }
        Iterator<Bullet> bulletIterator = bullets.iterator();
        while (bulletIterator.hasNext()){
            Bullet bullet = bulletIterator.next();
            bullet.update();
            if(bullet.getY() < 0){
                bulletIterator.remove();
                root.getChildren().remove(bullet.getRectangle());
            }
        }
        checkColection();
    }
    private void spawnEnemy(){
        int x = random.nextInt(width-50);
        Enemyship enemy = new Enemyship(x, 0, 5, 0, root);
        enemies.add(enemy);
    }
    public void checkColection(){
        Iterator<Enemyship> enemyshipIterator = enemies.iterator();
        while (enemyshipIterator.hasNext()){
            Enemyship enemy = enemyshipIterator.next();
            Iterator<Bullet> bulletIterator = bullets.iterator();
            while (bulletIterator.hasNext()){
                Bullet bullet = bulletIterator.next();
                if (bullet.getRectangle().getBoundsInParent().intersects(enemy.getImageView().getBoundsInParent())){
                    enemy.setHp(enemy.getHp()-1);
                    bulletIterator.remove();
                    root.getChildren().remove(bullet.getRectangle());
                    if (enemy.getHp() <= 0){
                        // AudioClip explosionSound = new AudioClip("file:explosion.wav");
                        // explosionSound.play();
                        enemyshipIterator.remove();
                        root.getChildren().remove(enemy.getImageView());
                        player.setScore(player.getScore()+10);
                    }
                }
            }
            if(enemy.getImageView().getBoundsInParent().intersects(playership.getImageView().getBoundsInParent())){
                isGameOver = true;
            }
        }
    }
    public boolean checkGameOver(){
        return isGameOver || enemies.stream().anyMatch(e -> e.getY() > height-100);
    }

    public static Playership getPlayership() {
        return playership;
    }
    private boolean isGameOver=false;
}








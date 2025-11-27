package game;

public class Player {
    private String id;
    private static int score;
    public Player(String id){
        this.id = id;
        this.score = 0;
    }
    public String getId(){
        return id;
    }
    public static int getScore(){
        return score;
    }
    public void setScore(int score){
        this.score = score;
    }
}

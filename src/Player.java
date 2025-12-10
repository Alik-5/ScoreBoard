public class Player {
    String name;
    int score;
    int gamesPlayed;
    int lastGameId;

    public Player(String name) {
        this.name = name;
        score = 0;
        gamesPlayed = 0;
        lastGameId = 0;
    }
}

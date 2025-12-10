public class Main {
    public static void main(String[] args) {
        Scoreboard board = new Scoreboard();

        board.add("Anna");
        board.add("Frank");
        board.add("Jack");
        board.game("Anna",200);
        board.game("Frank",50);
        board.game("Jack",300);

        board.stats("Jack");
        board.topScore(3);

//        board.rename("Frank","John");
    }
}
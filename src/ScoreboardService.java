public interface ScoreboardService {
    void add(String name);
    void game(String name, int setScore);
    void stats(String name);
    void rename(String oldName, String newName);
    void topScore(int k);
}

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Scoreboard implements ScoreboardService{
    Map<String,Player> players = new HashMap<>();
    int currentGameId = 0;


    @Override
    public void add(String name) {
        players.putIfAbsent(name, new Player(name));
    }

    @Override
    public void game(String name, int setScore) {
        currentGameId++;
        Player p  = players.get(name);
        p.score += setScore;
        p.gamesPlayed++;
        p.lastGameId = currentGameId;
    }

    @Override
    public void stats(String name) {
        if (!players.containsKey(name)){
            System.out.println("NOT FOUND");
        }

        Player p = players.get(name);
        System.out.println(name+"-s Stats: "+"\n"+"Score: "+p.score+"\n"+"Games played: "+p.gamesPlayed+"\n"+"Last Game Id: "+p.lastGameId);
    }

    @Override
    public void rename(String oldName, String newName) {
        if (oldName==newName) return;
        if (!players.containsKey(oldName)) return;

        Player oldPlayer = players.get(oldName);

        if (players.containsKey(newName)){
            Player newPlayer = players.get(newName);

            newPlayer.score += oldPlayer.score;
            newPlayer.gamesPlayed+= oldPlayer.gamesPlayed;
            newPlayer.lastGameId +=oldPlayer.lastGameId;
            players.remove(oldName);
        }
        else {
            oldPlayer.name = newName;
            players.remove(oldName);
            players.put(newName,oldPlayer);
        }
    }

    public void topScore(int k) {

        List<Player> list = new ArrayList<>();

        for (Player p : players.values())
            if (p.gamesPlayed > 0)
                list.add(p);

        if (list.isEmpty()) {
            System.out.println("-");
            return;
        }

        list.sort((a,b) -> {
            if (b.score != a.score)
                return b.score - a.score;

            if (b.gamesPlayed != a.gamesPlayed)
                return b.gamesPlayed - a.gamesPlayed;

            if (b.lastGameId != a.lastGameId)
                return b.lastGameId - a.lastGameId;

            return a.name.compareTo(b.name);
        });

        int limit = Math.min(k, list.size());

        for (int i = 0; i < limit; i++) {
            System.out.println(list.get(i).name);
        }
    }

}




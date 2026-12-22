import java.util.*;

public class Registry {
    private final Map<String, Player> players = new HashMap<>();

    // Checks for duplicates
    public boolean register(Player player) {
        if (players.containsKey(player.getName())) {
            return false;
        } else {
            players.put(player.getName(), player);
            return true;
        }
    }

    public Player find(String name) {
        return players.get(name);
    }

    public boolean remove(String name) {
        if (players.containsKey(name)) {
            players.remove(name);
            return true;
        } else {
            return false;
        }
    }

    public int count() {
        return players.size();
    }

    public List<Player> rankByScore() {
        List<Player> playerRank = new ArrayList<>(players.values());
        playerRank.sort(Comparator.comparingInt(Player::getScore).reversed().thenComparing(Comparator.comparingInt(Player::getLevel).reversed()));
        return playerRank;
    }
}

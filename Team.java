public class Team {
    private final String teamName;
    private final FootballPlayer[] players;
    private int playerCount;

    public Team(String teamName, int capacity) {
        if (teamName == null || teamName.trim().isEmpty()) {
            throw new IllegalArgumentException("Team name cannot be empty.");
        }
        if (capacity <= 0) {
            throw new IllegalArgumentException("Capacity must be positive.");
        }

        this.teamName = teamName.trim();
        this.players = new FootballPlayer[capacity];
        this.playerCount = 0;
    }

    public String getTeamName() {
        return teamName;
    }

    public int getCapacity() {
        return players.length;
    }

    public int getPlayerCount() {
        return playerCount;
    }

    public boolean addPlayer(FootballPlayer player) {
        if (player == null) {
            throw new IllegalArgumentException("Player cannot be null.");
        }
        if (playerCount == players.length) {
            return false;
        }
        if (findPlayerById(player.getId()) != null) {
            return false;
        }

        players[playerCount] = player;
        playerCount++;
        return true;
    }

    public boolean removePlayerById(int id) {
        for (int i = 0; i < playerCount; i++) {
            if (players[i].getId() == id) {
                for (int j = i; j < playerCount - 1; j++) {
                    players[j] = players[j + 1];
                }
                players[playerCount - 1] = null;
                playerCount--;
                return true;
            }
        }
        return false;
    }

    public FootballPlayer findPlayerById(int id) {
        for (int i = 0; i < playerCount; i++) {
            if (players[i].getId() == id) {
                return players[i];
            }
        }
        return null;
    }

    public double averageAge() {
        if (playerCount == 0) {
            return 0.0;
        }

        int totalAge = 0;
        for (int i = 0; i < playerCount; i++) {
            totalAge += players[i].getAge();
        }
        return (double) totalAge / playerCount;
    }

    public int countActivePlayers() {
        int count = 0;
        for (int i = 0; i < playerCount; i++) {
            if (players[i].isActive()) {
                count++;
            }
        }
        return count;
    }

    public void printAllPlayers() {
        if (playerCount == 0) {
            System.out.println("The team is empty.");
            return;
        }

        for (int i = 0; i < playerCount; i++) {
            System.out.println(players[i]);
        }
    }
}

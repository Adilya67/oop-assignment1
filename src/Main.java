public class Main {
    public static void main(String[] args) {
        Team team = new Team("Astana FC", 4);

        FootballPlayer player1 =
                new FootballPlayer("Arman", 24, "Forward");
        FootballPlayer player2 =
                new FootballPlayer("Daniyar", 31, "Defender", 2, true);
        FootballPlayer player3 =
                new FootballPlayer("Aidar", 27, "Midfielder");

        System.out.println(" FOOTBALL TEAM SYSTEM ");
        System.out.println("Team: " + team.getTeamName());
        System.out.println("Capacity: " + team.getCapacity());

        System.out.println("\n ADD PLAYERS ");
        System.out.println("Player 1 added: " + team.addPlayer(player1));
        System.out.println("Player 2 added: " + team.addPlayer(player2));
        System.out.println("Player 3 added: " + team.addPlayer(player3));

        System.out.println("\n ALL PLAYERS ");
        team.printAllPlayers();

        System.out.println("\n PLAYER BEHAVIOUR ");
        player1.scoreGoal();
        System.out.println("Goals after scoring: " + player1.getGoals());
        System.out.println("Is player 2 experienced? "
                + player2.isExperienced());
        player3.retire();
        System.out.println("Is player 3 active? " + player3.isActive());

        System.out.println("\n SEARCH ");
        FootballPlayer found = team.findPlayerById(player2.getId());
        System.out.println("Found player: " + found);

        System.out.println("\n STATISTICS ");
        System.out.println("Average age: " + team.averageAge());
        System.out.println("Active players: " + team.countActivePlayers());

        System.out.println("\n REMOVE PLAYER ");
        System.out.println("Player removed: "
                + team.removePlayerById(player2.getId()));
        System.out.println("Players after removal:");
        team.printAllPlayers();

        System.out.println("\n VALIDATION ");
        try {
            new FootballPlayer("Invalid Player", 12, "Forward");
        } catch (IllegalArgumentException e) {
            System.out.println("Rejected: " + e.getMessage());
        }

        System.out.println("\n FULL TEAM CASE ");
        team.addPlayer(new FootballPlayer("Bek", 22, "Goalkeeper"));
        team.addPlayer(new FootballPlayer("Miras", 25, "Defender"));
        System.out.println("Adding one more player: "
                + team.addPlayer(new FootballPlayer("Nurlan", 28, "Forward")));
    }
}

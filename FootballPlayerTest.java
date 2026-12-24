public class FootballPlayerTest {
    private static int passed = 0;
    private static int failed = 0;

    public static void main(String[] args) {
        // Normal cases
        FootballPlayer player = new FootballPlayer("Arman", 24, "Forward");
        check("Player name is saved", player.getName().equals("Arman"));
        check("Player age is saved", player.getAge() == 24);
        player.scoreGoal();
        check("Scoring increases goals", player.getGoals() == 1);

        // Boundary cases
        FootballPlayer youngest =
                new FootballPlayer("Young", 16, "Midfielder");
        check("Minimum valid age is accepted", youngest.getAge() == 16);

        Team team = new Team("Test FC", 1);
        check("Player can be added to an empty team", team.addPlayer(player));
        check("Full team rejects another player",
                !team.addPlayer(youngest));
        check("Player can be found by ID",
                team.findPlayerById(player.getId()) == player);
        check("Player can be removed by ID",
                team.removePlayerById(player.getId()));
        check("Empty team has zero average age",
                team.averageAge() == 0.0);

        // Invalid cases
        boolean invalidAgeRejected = false;
        try {
            new FootballPlayer("Invalid", 15, "Forward");
        } catch (IllegalArgumentException e) {
            invalidAgeRejected = true;
        }
        check("Invalid age is rejected", invalidAgeRejected);

        boolean invalidGoalsRejected = false;
        try {
            new FootballPlayer("Invalid Goals", 20, "Forward", -1, true);
        } catch (IllegalArgumentException e) {
            invalidGoalsRejected = true;
        }
        check("Negative goals are rejected", invalidGoalsRejected);

        System.out.println("\nTest summary: " + passed + " PASS, "
                + failed + " FAIL");
    }

    private static void check(String description, boolean condition) {
        if (condition) {
            passed++;
            System.out.println("PASS: " + description);
        } else {
            failed++;
            System.out.println("FAIL: " + description);
        }
    }
}

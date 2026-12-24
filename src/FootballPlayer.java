public class FootballPlayer {
    private static int nextId = 1;

    private final int id;
    private String name;
    private int age;
    private String position;
    private int goals;
    private boolean active;

    public FootballPlayer(String name, int age, String position) {
        this(name, age, position, 0, true);
    }

    public FootballPlayer(String name, int age, String position,
                          int goals, boolean active) {
        this.id = nextId++;
        setName(name);
        setAge(age);
        setPosition(position);
        setGoals(goals);
        this.active = active;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Name cannot be empty.");
        }
        this.name = name.trim();
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        if (age < 16 || age > 50) {
            throw new IllegalArgumentException("Age must be between 16 and 50.");
        }
        this.age = age;
    }

    public String getPosition() {
        return position;
    }

    public void setPosition(String position) {
        if (position == null || position.trim().isEmpty()) {
            throw new IllegalArgumentException("Position cannot be empty.");
        }
        this.position = position.trim();
    }

    public int getGoals() {
        return goals;
    }

    public void setGoals(int goals) {
        if (goals < 0) {
            throw new IllegalArgumentException("Goals cannot be negative.");
        }
        this.goals = goals;
    }

    public boolean isActive() {
        return active;
    }

    // Behaviour method 1
    public void scoreGoal() {
        if (!active) {
            throw new IllegalStateException("An inactive player cannot score.");
        }
        goals++;
    }

    // Behaviour method 2
    public void retire() {
        active = false;
    }

    // Behaviour method 3
    public boolean isExperienced() {
        return age >= 30;
    }

    @Override
    public String toString() {
        return "FootballPlayer{id=" + id
                + ", name='" + name + '\''
                + ", age=" + age
                + ", position='" + position + '\''
                + ", goals=" + goals
                + ", active=" + active + '}';
    }
}

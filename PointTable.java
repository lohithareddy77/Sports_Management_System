public class PointTable {

    private String gameName;
    private String teamName;
    private int matchesPlayed;
    private int matchesWon;
    private int matchesLost;
    private int points;

    // Constructor
    public PointTable(String gameName, String teamName) {

        this.gameName = gameName;
        this.teamName = teamName;
        this.matchesPlayed = 0;
        this.matchesWon = 0;
        this.matchesLost = 0;
        this.points = 0;
    }

    // Getters
    public String getGameName() {
        return gameName;
    }

    public String getTeamName() {
        return teamName;
    }

    public int getMatchesPlayed() {
        return matchesPlayed;
    }

    public int getMatchesWon() {
        return matchesWon;
    }

    public int getMatchesLost() {
        return matchesLost;
    }

    public int getPoints() {
        return points;
    }

    // Update Points
    public void winMatch() {
        matchesPlayed++;
        matchesWon++;
        points += 2;
    }

    public void loseMatch() {
        matchesPlayed++;
        matchesLost++;
    }

    public void drawMatch() {
        matchesPlayed++;
        points += 1;
    }

    // Display Heading
    public static void displayHeader() {
        System.out.println("\n================= POINTS TABLE =================");
        System.out.printf("%-15s %-10s %-10s %-10s %-10s%n",
                "Team","Played","Won","Lost","Points");
        System.out.println("------------------------------------------------------------");
    }

    // Display One Team
    public void displayPointTable() {

        System.out.printf("%-15s %-10d %-10d %-10d %-10d%n",
                teamName,
                matchesPlayed,
                matchesWon,
                matchesLost,
                points);
    }
}
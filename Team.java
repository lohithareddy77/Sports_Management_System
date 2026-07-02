public class Team {

    private String gameName;
    private String teamName;
    private int numberOfPlayers;

    // Constructor
    public Team(String gameName, String teamName, int numberOfPlayers) {
        this.gameName = gameName;
        this.teamName = teamName;
        this.numberOfPlayers = numberOfPlayers;
    }

    // Getters
    public String getGameName() {
        return gameName;
    }

    public String getTeamName() {
        return teamName;
    }

    public int getNumberOfPlayers() {
        return numberOfPlayers;
    }

    // Display Team Details
    public void displayTeam() {
        System.out.println("Game Name        : " + gameName);
        System.out.println("Team Name        : " + teamName);
        System.out.println("Number of Players: " + numberOfPlayers);
    }
}
public class Match {

    private String gameName;
    private String team1;
    private String team2;
    private String matchDate;
    private String matchTime;

    private int team1Score;
    private int team2Score;

    private String winner;

    // Constructor
    public Match(String gameName, String team1, String team2,
                 String matchDate, String matchTime) {

        this.gameName = gameName;
        this.team1 = team1;
        this.team2 = team2;
        this.matchDate = matchDate;
        this.matchTime = matchTime;

        this.team1Score = 0;
        this.team2Score = 0;
        this.winner = "Not Played";
    }

    // Getters
    public String getGameName() {
        return gameName;
    }

    public String getTeam1() {
        return team1;
    }

    public String getTeam2() {
        return team2;
    }

    public String getMatchDate() {
        return matchDate;
    }

    public String getMatchTime() {
        return matchTime;
    }

    public int getTeam1Score() {
        return team1Score;
    }

    public int getTeam2Score() {
        return team2Score;
    }

    public String getWinner() {
        return winner;
    }

    // Update Score
    public void updateScore(int score1, int score2) {

        this.team1Score = score1;
        this.team2Score = score2;

        if (score1 > score2) {
            winner = team1;
        }
        else if (score2 > score1) {
            winner = team2;
        }
        else {
            winner = "Draw";
        }
    }

    // Display Match Details
    public void displayMatch() {

        System.out.println("------------------------------------");
        System.out.println("Game      : " + gameName);
        System.out.println("Match     : " + team1 + " VS " + team2);
        System.out.println("Date      : " + matchDate);
        System.out.println("Time      : " + matchTime);
        System.out.println("Score     : " + team1Score + " - " + team2Score);
        System.out.println("Winner    : " + winner);
        System.out.println("------------------------------------");
    }
}
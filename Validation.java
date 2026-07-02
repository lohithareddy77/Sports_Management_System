import java.util.ArrayList;

public class Validation {

    // Validate number of players
    public static boolean validatePlayers(String gameName, int players) {

        if (gameName.equalsIgnoreCase("Cricket")) {
            return players == 11;
        }

        if (gameName.equalsIgnoreCase("Football")) {
            return players == 11;
        }

        if (gameName.equalsIgnoreCase("Kabaddi")) {
            return players == 7;
        }

        return false;
    }

    // Check duplicate team
    public static boolean isDuplicateTeam(ArrayList<Team> teamList, String gameName, String teamName) {

        for (Team team : teamList) {

            if (team.getGameName().equalsIgnoreCase(gameName)
                    && team.getTeamName().equalsIgnoreCase(teamName)) {

                return true;
            }
        }

        return false;
    }

    // Maximum 4 teams per game
    public static boolean maxTeamsReached(ArrayList<Team> teamList, String gameName) {

        int count = 0;

        for (Team team : teamList) {

            if (team.getGameName().equalsIgnoreCase(gameName)) {
                count++;
            }

        }

        return count >= 4;
    }

    // Check if team exists
    public static boolean teamExists(ArrayList<Team> teamList, String gameName, String teamName) {

        for (Team team : teamList) {

            if (team.getGameName().equalsIgnoreCase(gameName)
                    && team.getTeamName().equalsIgnoreCase(teamName)) {

                return true;
            }
        }

        return false;
    }

    // Check same team
    public static boolean sameTeam(String team1, String team2) {

        return team1.equalsIgnoreCase(team2);
    }

    // Duplicate match
    public static boolean duplicateMatch(ArrayList<Match> matchList,
                                         String gameName,
                                         String team1,
                                         String team2) {

        for (Match match : matchList) {

            if (match.getGameName().equalsIgnoreCase(gameName)) {

                if ((match.getTeam1().equalsIgnoreCase(team1)
                        && match.getTeam2().equalsIgnoreCase(team2))
                        || (match.getTeam1().equalsIgnoreCase(team2)
                        && match.getTeam2().equalsIgnoreCase(team1))) {

                    return true;
                }
            }
        }

        return false;
    }

    // Time conflict
    public static boolean timeConflict(ArrayList<Match> matchList,
                                       String teamName,
                                       String date,
                                       String time) {

        for (Match match : matchList) {

            if ((match.getTeam1().equalsIgnoreCase(teamName)
                    || match.getTeam2().equalsIgnoreCase(teamName))
                    && match.getMatchDate().equalsIgnoreCase(date)
                    && match.getMatchTime().equalsIgnoreCase(time)) {

                return true;
            }
        }

        return false;
    }
}
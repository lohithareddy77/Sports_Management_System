import java.util.ArrayList;
import java.util.Scanner;

public class MatchService {

    private ArrayList<Match> matchList = new ArrayList<>();
    private TeamService teamService;
    private Scanner sc = new Scanner(System.in);

    // Constructor
    public MatchService(TeamService teamService) {
        this.teamService = teamService;
    }

    // Schedule Match
    public void scheduleMatch() {

        ArrayList<Team> teamList = teamService.getTeamList();

        if (teamList.size() < 2) {
            System.out.println("\nAt least 2 teams are required.");
            return;
        }

        System.out.println("\n===== SCHEDULE MATCH =====");
        System.out.println("1. Cricket");
        System.out.println("2. Football");
        System.out.println("3. Kabaddi");
        System.out.print("Enter Game Choice : ");

        int choice = sc.nextInt();
        sc.nextLine();

        String gameName = "";

        switch (choice) {

            case 1:
                gameName = "Cricket";
                break;

            case 2:
                gameName = "Football";
                break;

            case 3:
                gameName = "Kabaddi";
                break;

            default:
                System.out.println("Invalid Choice!");
                return;
        }

        System.out.println("\nAvailable Teams");

        for (Team team : teamList) {

            if (team.getGameName().equalsIgnoreCase(gameName)) {
                System.out.println(team.getTeamName());
            }

        }

        System.out.print("\nEnter Team 1 : ");
        String team1 = sc.nextLine();

        System.out.print("Enter Team 2 : ");
        String team2 = sc.nextLine();

        if (!Validation.teamExists(teamList, gameName, team1)
                || !Validation.teamExists(teamList, gameName, team2)) {

            System.out.println("\nInvalid!");
            System.out.println("One or both teams do not exist.");
            return;
        }

        if (Validation.sameTeam(team1, team2)) {

            System.out.println("\nInvalid!");
            System.out.println("A team cannot play against itself.");
            return;
        }

        if (Validation.duplicateMatch(matchList, gameName, team1, team2)) {

            System.out.println("\nInvalid!");
            System.out.println("Match already scheduled.");
            return;
        }

        System.out.print("Enter Match Date (dd-mm-yyyy): ");
        String date = sc.nextLine();

        System.out.print("Enter Match Time (HH:mm): ");
        String time = sc.nextLine();

        if (Validation.timeConflict(matchList, team1, date, time)
                || Validation.timeConflict(matchList, team2, date, time)) {

            System.out.println("\nInvalid!");
            System.out.println("Selected team already has a match at this time.");
            return;
        }

        Match match = new Match(gameName, team1, team2, date, time);

        matchList.add(match);

        System.out.println("\nValid!");
        System.out.println("Match Scheduled Successfully.");
    }
        // Display Matches
    public void displayMatches() {

        if (matchList.isEmpty()) {
            System.out.println("\nNo Matches Scheduled.");
            return;
        }

        System.out.println("\n===== MATCH SCHEDULE =====");
    

        for (Match m : matchList) {

            System.out.println("---------------------------");
            System.out.println("Game   : " + m.getGameName());
            System.out.println("Team 1 : " + m.getTeam1());
            System.out.println("Team 2 : " + m.getTeam2());
            System.out.println("Date   : " + m.getMatchDate());
            System.out.println("Time   : " + m.getMatchTime());
            System.out.println("Score  : " + m.getTeam1Score() + " - " + m.getTeam2Score());
            System.out.println("Winner : " + m.getWinner());
        }
    }
    // Update Score
    public void updateScore() {

        if (matchList.isEmpty()) {
            System.out.println("\nNo matches available.");
            return;
        }

        System.out.println("\nSelect Match to Update Score:");

        for (int i = 0; i < matchList.size(); i++) {
            Match m = matchList.get(i);
            System.out.println((i + 1) + ". " + m.getTeam1() + " vs " + m.getTeam2());
        }

        System.out.print("Enter choice: ");
        int choice = sc.nextInt();

        if (choice < 1 || choice > matchList.size()) {
            System.out.println("Invalid choice!");
            return;
        }

        Match match = matchList.get(choice - 1);

        System.out.print("Enter " + match.getTeam1() + " score: ");
        int score1 = sc.nextInt();

        System.out.print("Enter " + match.getTeam2() + " score: ");
        int score2 = sc.nextInt();

        match.updateScore(score1, score2);

        System.out.println("\nValid!");
        System.out.println("Score Updated Successfully.");
        System.out.println("Winner: " + match.getWinner());
    }

    // Points Table
    public void displayPointsTable() {

        System.out.println("\n===== POINTS TABLE =====");

        System.out.printf("%-15s %-10s %-10s %-10s %-10s%n",
            "Team","Played","Won","Lost","Points");
        System.out.println("--------------------------------------------------------------");
        ArrayList<Team> teams = teamService.getTeamList();
    
        for (Team t : teams) {

            int played = 0;
            int won = 0;
            int lost = 0;
            int points = 0;

            for (Match m : matchList) {

                if (!m.getGameName().equalsIgnoreCase(t.getGameName())) {
                    continue;
                }

                if (m.getWinner().equals("Not Played")) {
                    continue;
                }

                if (m.getTeam1().equalsIgnoreCase(t.getTeamName())
                        || m.getTeam2().equalsIgnoreCase(t.getTeamName())) {

                    played++;

                    if (m.getWinner().equalsIgnoreCase(t.getTeamName())) {
                        won++;
                        points += 2;
                    } else if (m.getWinner().equalsIgnoreCase("Draw")) {
                        points += 1;
                    } else {
                        lost++;
                    }
                }
            }

            System.out.printf("%-15s %-8d %-8d %-8d %-8d\n",
                    t.getTeamName(),
                    played,
                    won,
                    lost,
                    points);
        }
    }

    // Getter
    public ArrayList<Match> getMatchList(){
         return matchList;
    }
}

    
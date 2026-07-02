import java.util.ArrayList;
import java.util.Scanner;

public class TeamService {

    private ArrayList<Team> teamList = new ArrayList<>();
    private Scanner sc = new Scanner(System.in);

    // Add Team
    public void addTeam() {

        while (true) {

            System.out.println("\n===== ADD TEAM =====");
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
                    System.out.println("\nInvalid Game Choice!");
                    continue;
            }

            // Maximum 4 teams validation
            if (Validation.maxTeamsReached(teamList, gameName)) {
                System.out.println("\nInvalid!");
                System.out.println("Maximum 4 teams are allowed for " + gameName);
                continue;
            }

            System.out.print("Enter Team Name : ");
            String teamName = sc.nextLine();

            // Duplicate team validation
            if (Validation.isDuplicateTeam(teamList, gameName, teamName)) {
                System.out.println("\nInvalid!");
                System.out.println("Team already exists.");
                continue;
            }

            System.out.print("Enter Number of Players : ");
            int players = sc.nextInt();

            // Player count validation
            if (!Validation.validatePlayers(gameName, players)) {

                System.out.println("\nInvalid!");

                if (gameName.equalsIgnoreCase("Kabaddi")) {
                    System.out.println("Kabaddi team must contain exactly 7 players.");
                } else {
                    System.out.println(gameName + " team must contain exactly 11 players.");
                }

                continue;
            }

            Team team = new Team(gameName, teamName, players);
            teamList.add(team);

            System.out.println("\nValid!");
            System.out.println("Team Added Successfully.");

            break;
        }
    }

    // Display Teams
    public void displayTeams() {

        if (teamList.isEmpty()) {
            System.out.println("\nNo Teams Added.");
            return;
        }

        System.out.println("\n===== TEAM DETAILS =====");

        for (Team team : teamList) {
            team.displayTeam();
            System.out.println("----------------------------");
        }
    }

    // Getter
    public ArrayList<Team> getTeamList() {
        return teamList;
    }
}
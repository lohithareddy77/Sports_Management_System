import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        TeamService teamService = new TeamService();
        MatchService matchService = new MatchService(teamService);

        while (true) {

            System.out.println("\n===== SPORTS TOURNAMENT SYSTEM =====");
            System.out.println("1. Add Team");
            System.out.println("2. Display Teams");
            System.out.println("3. Schedule Match");
            System.out.println("4. Display Matches");
            System.out.println("5. Update Score");
            System.out.println("6. Display Points Table");
            System.out.println("7. Exit");

            System.out.print("Enter Choice: ");
            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    teamService.addTeam();
                    break;

                case 2:
                    teamService.displayTeams();
                    break;

                case 3:
                    matchService.scheduleMatch();
                    break;

                case 4:
                    matchService.displayMatches();
                    break;

                case 5:
                    matchService.updateScore();
                    break;

                case 6:
                    matchService.displayPointsTable();
                    break;

                case 7:
                    System.out.println("Thank you!");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid Choice!");
            }
        }
    }
}

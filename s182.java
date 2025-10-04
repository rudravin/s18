import java.util.Scanner;

class CricketPlayer {
    String name;
    int innings;
    int notOut;
    int totalRuns;
    double batAvg;

    CricketPlayer(String name, int innings, int notOut, int totalRuns) {
        this.name = name;
        this.innings = innings;
        this.notOut = notOut;
        this.totalRuns = totalRuns;
        this.batAvg = avg(totalRuns, innings, notOut); 
    }
    static double avg(int runs, int inn, int notOut) {
        return (inn - notOut) > 0 ? (double) runs / (inn - notOut) : runs;
    }
    static void sort(CricketPlayer[] players) {
        for (int i = 0; i < players.length - 1; i++) {
            for (int j = i + 1; j < players.length; j++) {
                if (players[i].batAvg < players[j].batAvg) {
                    CricketPlayer temp = players[i];
                    players[i] = players[j];
                    players[j] = temp;
                }
            }
        }
    }
    void display() {
        System.out.println(name + "\t" + innings + "\t" + notOut + "\t" + totalRuns + "\t" + batAvg);
    }
}

public class s182{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of players: ");
        int n = sc.nextInt();
        CricketPlayer[] players = new CricketPlayer[n];

        for (int i = 0; i < n; i++) {
            sc.nextLine(); 
            System.out.println("\nEnter details of player " + (i + 1));
            System.out.print("Name: "); String name = sc.nextLine();
            System.out.print("No of innings: "); int inn = sc.nextInt();
            System.out.print("No of times not out: "); int notOut = sc.nextInt();
            System.out.print("Total runs: "); int runs = sc.nextInt();

            players[i] = new CricketPlayer(name, inn, notOut, runs);
        }

        CricketPlayer.sort(players);
        System.out.println("\n--- Players sorted by Batting Average ---");
        System.out.println("Name\tInnings\tNotOut\tTotalRuns\tBatAvg");
        for (CricketPlayer p : players) {
            p.display();
        }

        sc.close();
    }
}

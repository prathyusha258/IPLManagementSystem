package com.ipl.player_management;

public class ClassApp {
    public static void main(String[] args) {
        PlayerView view = new PlayerView();
        PlayerController controller = new PlayerController(view);

        Player p1 = new Player(1, "Virat Kohli", "RCB", "Batsman", 730, 0);
        Player p2 = new Player(2, "Jasprit Bumrah", "MI", "Bowler", 50, 25);
        Player p3 = new Player(3, "MS Dhoni", "CSK", "Wicketkeeper", 450, 2);

        controller.addPlayer(p1);
        controller.addPlayer(p2);
        controller.addPlayer(p3);

        controller.showPlayer(1);
        controller.updateStats(1, 20, 0);
        controller.showPlayer(1);

        controller.showTeam("MI");

        controller.showTopScorer();
        controller.showTopWicketTaker();
    }
}
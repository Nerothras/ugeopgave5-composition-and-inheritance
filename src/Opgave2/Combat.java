package Opgave2;

import java.security.PublicKey;

public class Combat {

    private Animal a1;
    private Animal a2;
    private int round;

    public Combat(Animal a1, Animal a2) {
        this.a1 = a1;
        this.a2 = a2;
        this.round = 0;
    }


    public void playRound() {
        round++;
        System.out.println("--- Runde " + round + " ---");
        if (a1.isActive() && a2.isActive()) {
            int attackA1 = a1.attack();
            a2.setEnergy(a2.getEnergy() - attackA1);
            System.out.println(a1.getName() + " angriber " + a2.getName() + " for " + attackA1
                    + "! (" + a2.getName() + " har " + a2.getEnergy() + " energi tilbage)");

            if (a2.isActive()) {
                int attackA2 = a2.attack();
                a1.setEnergy(a1.getEnergy() - attackA2);
                System.out.println(a2.getName() + " angriber " + a1.getName() + " for " + attackA2
                        + "! (" + a1.getName() + " har " + a1.getEnergy() + " energi tilbage)");
            }
        }
    }
    public Animal getWinner() {
        if (a1.isActive() && !a2.isActive()) return a1;
        if (!a1.isActive() && a2.isActive()) return a2;
        if (!a1.isActive() && !a2.isActive()) return null;
        return null;
    }

    public void playUntilWinner() {
        while (getWinner() == null) {
            playRound();
        }
        Animal winner = getWinner();
        if (winner != null) {
            System.out.println("Vinderen er: " + winner.getName() + "!");
        } else {
            System.out.println("alle er døde! Ingen vinder.");
        }
    }
}




package Opgave2;

import java.util.ArrayList;

public class main {

    public static void main(String[] args) {
            ArrayList<Animal> animals = new ArrayList<>();

            animals.add(new Lion("Simba", 80));
            animals.add(new Wolf("Henning", 60));
            animals.add(new HoneyBadger("Thumper", 100));
            animals.add(new Lion("Nala", 70));

            // Konkurrencer i par
            for (int i = 0; i < animals.size(); i += 2) {
                System.out.println("\nKamp mellem " + animals.get(i).getName() + " og " + animals.get(i + 1).getName() + "!");
                Combat contest = new Combat(animals.get(i), animals.get(i + 1));
                contest.playUntilWinner();
            }
        }
    }





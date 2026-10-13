package org.example;

public class Arena {

    private final Hero fighter1;
    private final Hero fighter2;
    private int roundCounter;

    public Arena(Hero fighter1, Hero fighter2) {
        if (fighter1 == null || fighter2 == null) {
            throw new IllegalArgumentException("Оба бойца должны быть заданы.");
        }
        this.fighter1 = fighter1;
        this.fighter2 = fighter2;
        this.roundCounter = 0;
    }

    public void startTournament() {
        System.out.println("НАЧАЛО ТУРНИРА");
        System.out.println("Бойцы: " + fighter1.getName() + " против " + fighter2.getName());

        while (fighter1.isAlive() && fighter2.isAlive()) {
            roundCounter++;
            System.out.println("\n--- Раунд " + roundCounter + " ---");

            Hero attacker;
            Hero defender;
            if (Math.random() < 0.5) {
                attacker = fighter1;
                defender = fighter2;
            } else {
                attacker = fighter2;
                defender = fighter1;
            }

            ActionType action = attacker.makeTurn(defender);
            System.out.println("Игрок " + attacker.getName() + " совершил действие: "
                    + action.getRussianName());

            if (!defender.isAlive()) {
                break;
            }

            action = defender.makeTurn(attacker);
            System.out.println("Игрок " + defender.getName() + " совершил действие: "
                    + action.getRussianName());

            printStatus();
        }

        System.out.println("\nКОНЕЦ ТУРНИРА");
        if (fighter1.isAlive() && !fighter2.isAlive()) {
            System.out.println("Победитель: " + fighter1.getName() + "!");
        } else if (fighter2.isAlive() && !fighter1.isAlive()) {
            System.out.println("Победитель: " + fighter2.getName() + "!");
        } else {
            System.out.println("Бой завершился вничью — оба пали.");
        }
    }

    private void printStatus() {
        System.out.println("Статус: " + fighter1 + " | " + fighter2);
    }
}
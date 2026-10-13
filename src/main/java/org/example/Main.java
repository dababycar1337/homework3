package org.example;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("СИМУЛЯТОР «АРЕНА ГЕРОЕВ»");

        Hero fighter1 = createHero(scanner, 1);
        if (fighter1 == null) {
            scanner.close();
            return;
        }

        Hero fighter2 = createHero(scanner, 2);
        if (fighter2 == null) {
            scanner.close();
            return;
        }

        Arena arena = new Arena(fighter1, fighter2);
        arena.startTournament();

        scanner.close();
    }

    private static Hero createHero(Scanner scanner, int index) {
        System.out.println("\nСоздание бойца " + index);
        System.out.print("Выберите тип (1 — Воин, 2 — Маг): ");

        if (!scanner.hasNextInt()) {
            System.out.println("Ошибка: тип должен быть числом.");
            return null;
        }
        int type = scanner.nextInt();
        scanner.nextLine();

        if (type != 1 && type != 2) {
            System.out.println("Ошибка: неизвестный тип персонажа.");
            return null;
        }

        System.out.print("Введите имя: ");
        String name = scanner.nextLine();

        System.out.print("Введите максимальное здоровье: ");
        if (!scanner.hasNextInt()) {
            System.out.println("Ошибка: здоровье должно быть числом.");
            return null;
        }
        int maxHealth = scanner.nextInt();

        System.out.print("Введите базовую атаку: ");
        if (!scanner.hasNextInt()) {
            System.out.println("Ошибка: атака должна быть числом.");
            return null;
        }
        int baseAttack = scanner.nextInt();

        if (type == 1) {
            System.out.print("Введите броню: ");
            if (!scanner.hasNextInt()) {
                System.out.println("Ошибка: броня должна быть числом.");
                return null;
            }
            int armor = scanner.nextInt();
            return new Warrior(name, maxHealth, baseAttack, armor);
        } else {
            System.out.print("Введите максимальную ману: ");
            if (!scanner.hasNextInt()) {
                System.out.println("Ошибка: мана должна быть числом.");
                return null;
            }
            int maxMana = scanner.nextInt();
            return new Mage(name, maxHealth, baseAttack, maxMana);
        }
    }
}
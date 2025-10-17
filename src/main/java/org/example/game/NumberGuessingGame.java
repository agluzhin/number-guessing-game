package org.example.game;

import java.util.Random;
import java.util.Scanner;
import org.example.game.interfaces.Game;

public class NumberGuessingGame implements Game {
    private static String userName;
    private static int attemptAmount;
    private static int rangeFromNumber;
    private static int rangeToNumber;
    private static int hiddenNumber;

    public NumberGuessingGame(String name) {
        userName = name;
        attemptAmount = 5;
        rangeFromNumber = 0;
        rangeToNumber = 50;
        hiddenNumber = getRandomNumber();
    }

    public NumberGuessingGame(int attempts, int fromNumber, int toNumber) {
        attemptAmount = attempts;
        rangeFromNumber = fromNumber;
        rangeToNumber = toNumber;
        hiddenNumber = getRandomNumber();
    }

    public static int getRandomNumber() {
        Random random = new Random();
        return random.nextInt(rangeFromNumber, rangeToNumber);
    }


    @Override
    public void play(Scanner sc) {
        while (true) {
            if (attemptAmount > 0) {
                System.out.println("\nВведи свое число: ");
                int userNumber = sc.nextInt();
                if (userNumber > hiddenNumber) {
                    System.out.println("\nЗагаданное число - меньше.");
                    attemptAmount--;
                } else if (userNumber < hiddenNumber) {
                    System.out.println("\nЗагаданное число - больше.");
                    attemptAmount--;
                } else {
                    System.out.printf(
                            """
                            
                            %s, поздравляю!
                            Было загадано число - %d.
                            Попыток осталось - %d.
                            
                            """,
                            userName, hiddenNumber, attemptAmount
                    );
                    break;
                }
            } else {
                System.out.printf(
                        "\nТы не угадал число... Было загадано - %d.\n", hiddenNumber
                );
                break;
            }
        }
    }
}

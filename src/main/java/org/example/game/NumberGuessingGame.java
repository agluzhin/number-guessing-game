package org.example.game;

import java.sql.SQLOutput;
import java.util.Random;
import org.example.game.UserInputManager;
import org.example.game.interfaces.Game;
import org.example.game.enums.Status;

public class NumberGuessingGame implements Game {
    private static Status gameStatus;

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

    public NumberGuessingGame(String name, int attempts, int fromNumber, int toNumber) {
        userName = name;
        attemptAmount = attempts;
        rangeFromNumber = fromNumber;
        rangeToNumber = toNumber;
        hiddenNumber = getRandomNumber();
    }

    public static int getRandomNumber() {
        Random random = new Random();
        return random.nextInt(rangeFromNumber, rangeToNumber);
    }


    public void start(UserInputManager userInputManager) {
        gameStatus = Status.STARTED;

        while (gameStatus == Status.STARTED) {

            if (attemptAmount > 0) {
                System.out.println("\nВведи свое число: ");
                int userNumber = userInputManager.sc.nextInt();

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
                    gameStatus = Status.ENDED;
                    break;
                }
            } else {
                System.out.printf(
                        "\nТы не угадал число... Было загадано - %d", hiddenNumber
                );
                gameStatus = Status.ENDED;
                break;
            }
        }
    }

    public void end() {
        gameStatus = Status.ENDED;
    }

    public void setUp() {
        System.out.println(
                "h"
        );
    }
}

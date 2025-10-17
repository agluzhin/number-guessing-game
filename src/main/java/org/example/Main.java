package org.example;

import org.example.game.UserInputManager;
import org.example.game.NumberGuessingGame;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        UserInputManager userInputManager = new UserInputManager();
        String userName = userInputManager.getName(sc);

        label:
        while (true) {
            String command = userInputManager.getCommand(sc, userName);
            NumberGuessingGame game = new NumberGuessingGame(userName);
            switch (command) {
                case "/play":
                    game.play(sc);
                    break;
                case "/customize":
                    int attempts = userInputManager.getAttempts(sc, userName);
                    int fromNumber = userInputManager.getFromNumber(sc, userName);
                    int toNumber = userInputManager.getToNumber(sc, userName);
                    game = new NumberGuessingGame(attempts, fromNumber, toNumber);
                    game.play(sc);
                    break;
                case "/exit":
                    System.out.printf("\nИгра завершена! До свидания, %s.\n", userName);
                    break label;
                default:
                    System.out.printf("\nКоманда /%s - не поддерживается! Введите валидную команду.\n", command);
                    break;
            }
        }
        sc.close();
    }
}
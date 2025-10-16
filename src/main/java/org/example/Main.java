package org.example;

import org.example.game.UserInputManager;
import org.example.game.NumberGuessingGame;

public class Main {
    public static void main(String[] args) {
        UserInputManager userInputManager = new UserInputManager();

        String userName = userInputManager.askUserName(userInputManager.sc);
        String userCommand = userInputManager.askUserCommand(userInputManager.sc, userName);

        if (userCommand.equals("/start")) {
            NumberGuessingGame game = new NumberGuessingGame(userName);
            game.start(userInputManager);
        }

    }
}
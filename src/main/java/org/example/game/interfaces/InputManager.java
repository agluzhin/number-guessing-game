package org.example.game.interfaces;

import java.util.Scanner;

public interface InputManager {
    String askUserName(Scanner sc);
    String askUserCommand(Scanner sc, String userName);
}

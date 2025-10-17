package org.example.game.interfaces;

import java.util.Scanner;

public interface InputManager {
    String getName(Scanner sc);
    String getCommand(Scanner sc, String userName);
    int getAttempts(Scanner sc, String userName);
    int getFromNumber(Scanner sc, String userName);
    int getToNumber(Scanner sc, String userName);

}

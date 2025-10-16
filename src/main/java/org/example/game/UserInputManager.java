package org.example.game;

import java.util.Scanner;
import org.example.game.interfaces.InputManager;

public class UserInputManager implements InputManager {
    public Scanner sc;

    public UserInputManager() {
        this.sc = new Scanner(System.in);
    }

    public String askUserName(Scanner sc) {
        System.out.println("Введите своё \"имя\" или \"никнейм\":");
        return sc.nextLine();
    }

    public String askUserCommand(Scanner sc, String userName) {
        System.out.printf(
                """
                
                Привет, %s!
                Выбери команду:
                1) /start - для "начала" игры с базовыми настройками;
                2) /setUp - для персонализированной "настройки" игры;
                3) /end - для завершения игры.
                
                """,
                userName
        );
        return sc.nextLine();
    }
}

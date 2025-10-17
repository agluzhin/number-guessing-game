package org.example.game;

import java.util.Scanner;
import org.example.game.interfaces.InputManager;

public class UserInputManager implements InputManager {
    @Override
    public String getName(Scanner sc) {
        System.out.println("Введите своё \"имя\" или \"никнейм\":");
        return sc.next();
    }

    @Override
    public String getCommand(Scanner sc, String userName) {
        System.out.printf(
                """
                
                %s, выбери команду:
                1) /play - для "запуска" игры с базовыми настройками;
                2) /customize - для запуска игры с "персонализированными настройками";
                3) /exit - для "выхода" из игры.
                
                """,
                userName
        );
        return sc.next();
    }

    @Override
    public int getAttempts(Scanner sc, String userName) {
        System.out.printf("%s, введи желаемое количество попыток: ", userName);
        return sc.nextInt();
    }

    @Override
    public int getFromNumber(Scanner sc, String userName) {
        System.out.printf("%s, введи нижнюю границу диапазона для определения случайного числа: ", userName);
        return sc.nextInt();
    }

    @Override
    public int getToNumber(Scanner sc, String userName) {
        System.out.printf("%s, введи верхнюю границу диапазона для определения случайного числа: ", userName);
        return sc.nextInt();
    }
}

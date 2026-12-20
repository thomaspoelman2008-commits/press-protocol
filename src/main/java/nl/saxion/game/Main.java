package nl.saxion.game;

import nl.saxion.game.pressprotocol.PressProtocolGameScreen;
import nl.saxion.gameapp.GameApp;

public class Main {
    public static void main(String[] args) {
        GameApp.addScreen("PressProtocolGameScreen", new PressProtocolGameScreen());

        GameApp.start("Press Protocol", 1920, 1000, 60, false, "PressProtocolGameScreen");
    }
}

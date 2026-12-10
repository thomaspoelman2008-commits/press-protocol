package nl.saxion.game;

import nl.saxion.game.pressprotocol.PressProtocolGameScreen;
import nl.saxion.gameapp.GameApp;

public class Main {
    public static void main(String[] args) {
        GameApp.addScreen("PressProtocolGameScreen", new PressProtocolGameScreen());

        GameApp.start("Press Protocol", 1280, 667, 60, false, "PressProtocolGameScreen");
    }
}

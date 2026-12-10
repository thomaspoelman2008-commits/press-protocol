package nl.saxion.game.yourgamename;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.Preferences;
import com.badlogic.gdx.graphics.Color;
import nl.saxion.gameapp.GameApp;
import nl.saxion.gameapp.screens.ScalableGameScreen;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.function.Supplier;

public class YourGameScreen extends ScalableGameScreen {
    private static final String BACKGROUND_TEXTURE = "controlRoom";
    private static final String GAME_OVER_BACKGROUND_TEXTURE = "gameOverBackground";
    private static final String GAME_OVER_TEXTURE = "gameOver";
    private static final float GAME_OVER_IMAGE_WIDTH = 950;
    private static final float GAME_OVER_IMAGE_HEIGHT = 200;
    private static final Color GAME_OVER_BACKGROUND_TINT = new Color(0.65f, 0.65f, 0.65f, 1f);
    private static final String HIGH_SCORE_KEY = "highScore";
    private static final float RESET_BUTTON_WIDTH = 320;
    private static final float RESET_BUTTON_HEIGHT = 72;
    private static final float RESET_BUTTON_Y = 70;
    private static final Color RESET_BUTTON_COLOR = new Color(0.12f, 0.12f, 0.12f, 0.9f);
    private static final float[] BUTTON_X_OFFSETS = {-84, -75, 76, 86};
    private static final float[] BUTTON_Y_OFFSETS = {-209, -103, -103, -209};
    private static final float[] BUTTON_HIT_WIDTHS = {94, 92, 92, 92};
    private static final float[] BUTTON_HIT_HEIGHTS = {68, 58, 58, 68};
    private static final int BLUE_BUTTON = 0;
    private static final int RED_BUTTON = 1;
    private static final int GREEN_BUTTON = 2;
    private static final int YELLOW_BUTTON = 3;
    private static final String[] BUTTON_LABELS = {"blauw", "rood", "groen", "geel"};
    private static final String[] BUTTON_ADJECTIVES = {"blauwe", "rode", "groene", "gele"};
    private static final float MONITOR_X = 454;
    private static final float MONITOR_Y = 510;
    private static final float MONITOR_WIDTH = 375;
    private static final float MONITOR_HEIGHT = 168;
    private static final Color MONITOR_SCREEN_COLOR = new Color(0.01f, 0.02f, 0.05f, 0.92f);
    private static final float START_TIME_SECONDS = 15f;
    private static final float TIME_DECREASE_PER_INSTRUCTION = 0.5f;
    private static final float MIN_TIME_SECONDS = 3f;

    private static final class Instruction {
        private final String prompt;
        private final String hint;
        private final Color promptColor;
        // Knoppen binnen één stap mogen in elke volgorde; verschillende stappen hebben wel een vaste volgorde.
        private final int[][] buttonSteps;
        private final boolean[] anyButtonSteps;
        private final int noScoreButton;
        private final boolean waitForTimer;
        private final int requiredPresses;

        private Instruction(String prompt, String hint, int[]... buttonSteps) {
            this(prompt, hint, Color.WHITE, false, -1, false, buttonSteps);
        }

        private Instruction(String prompt, String hint, boolean anyButtonPerStep, int[]... buttonSteps) {
            this(prompt, hint, Color.WHITE, anyButtonPerStep, -1, false, buttonSteps);
        }

        private Instruction(String prompt, String hint, Color promptColor, boolean anyButtonPerStep, int[]... buttonSteps) {
            this(prompt, hint, promptColor, anyButtonPerStep, -1, false, buttonSteps);
        }

        private Instruction(String prompt, String hint, Color promptColor, boolean anyButtonPerStep, int noScoreButton, int[]... buttonSteps) {
            this(prompt, hint, promptColor, anyButtonPerStep, noScoreButton, false, buttonSteps);
        }

        private Instruction(String prompt, String hint, Color promptColor, boolean anyButtonPerStep, int noScoreButton, boolean waitForTimer, int[]... buttonSteps) {
            this.prompt = prompt;
            this.hint = hint;
            this.promptColor = promptColor;
            this.buttonSteps = buttonSteps;
            this.anyButtonSteps = new boolean[buttonSteps.length];
            this.noScoreButton = noScoreButton;
            this.waitForTimer = waitForTimer;
            int presses = 0;
            for (int i = 0; i < buttonSteps.length; i++) {
                this.anyButtonSteps[i] = anyButtonPerStep;
                presses += anyButtonPerStep ? 1 : buttonSteps[i].length;
            }
            this.requiredPresses = presses;
        }
    }

    private final Random random = new Random();
    private Preferences preferences;
    private int score;
    private int highScore;
    private Instruction currentInstruction;
    private int currentStep;
    private boolean[] pressedButtons;
    private int instructionProgress;
    private float timeRemaining;
    private boolean currentInstructionAwardsScore;
    private boolean gameOver;

    public YourGameScreen() {
        super(1280, 720);
    }

    @Override
    public void show() {
        GameApp.addTexture(BACKGROUND_TEXTURE, "textures/Griezelige controlekamer met knoppen.png");
        GameApp.addTexture(GAME_OVER_BACKGROUND_TEXTURE, "textures/Designer.png");
        GameApp.addTexture(GAME_OVER_TEXTURE, "textures/game_over-removebg-preview.png");
        GameApp.addFont("basic", "fonts/basic.ttf", 20);
        GameApp.addFont("gameOverScores", "fonts/basic.ttf", 40);
        preferences = Gdx.app.getPreferences("your-game");
        highScore = preferences.getInteger(HIGH_SCORE_KEY, 0);
        score = 0;
        gameOver = false;
        createNextInstruction();
    }

    @Override
    public void render(float delta) {
        super.render(delta);

        float centerX = getWorldWidth() / 2;
        float centerY = getWorldHeight() / 2;
        boolean completedInstructionThisFrame = false;

        if (!gameOver) {
            timeRemaining -= delta;
            if (timeRemaining <= 0) {
                timeRemaining = 0;
                if (currentInstruction.waitForTimer) {
                    completeCurrentInstruction();
                    completedInstructionThisFrame = true;
                } else {
                    startGameOver();
                }
            }
        }

        if (!completedInstructionThisFrame && GameApp.isButtonJustPressed(Input.Buttons.LEFT)) {
            if (gameOver) {
                if (isResetButtonClicked(getMouseX(), getMouseY(), centerX)) {
                    resetGame();
                }
            } else {
                int pressedButton = getPressedButton(getMouseX(), getMouseY(), centerX, centerY);
                if (pressedButton >= 0) {
                    handleButtonPress(pressedButton);
                }
            }
        }

        GameApp.clearScreen("black");
        if (gameOver) {
            GameApp.startSpriteRendering();
            GameApp.getSpriteBatch().setColor(GAME_OVER_BACKGROUND_TINT);
            GameApp.drawTexture(GAME_OVER_BACKGROUND_TEXTURE, 0, 0, getWorldWidth(), getWorldHeight());
            GameApp.getSpriteBatch().setColor(Color.WHITE);
            GameApp.drawTexture(
                    GAME_OVER_TEXTURE,
                    (getWorldWidth() - GAME_OVER_IMAGE_WIDTH) / 2,
                    (getWorldHeight() - GAME_OVER_IMAGE_HEIGHT) / 2,
                    GAME_OVER_IMAGE_WIDTH,
                    GAME_OVER_IMAGE_HEIGHT
            );
            GameApp.endSpriteRendering();

            GameApp.startShapeRenderingFilled();
            GameApp.drawRect(
                    centerX - RESET_BUTTON_WIDTH / 2,
                    RESET_BUTTON_Y - RESET_BUTTON_HEIGHT / 2,
                    RESET_BUTTON_WIDTH,
                    RESET_BUTTON_HEIGHT,
                    RESET_BUTTON_COLOR
            );
            GameApp.endShapeRendering();

            GameApp.startSpriteRendering();
            GameApp.drawTextCentered(
                    "gameOverScores",
                    "Score: " + score,
                    centerX,
                    (getWorldHeight() - GAME_OVER_IMAGE_HEIGHT) / 2 - 45,
                    Color.WHITE
            );
            GameApp.drawTextCentered(
                    "gameOverScores",
                    "High score: " + highScore,
                    centerX,
                    (getWorldHeight() - GAME_OVER_IMAGE_HEIGHT) / 2 - 95,
                    Color.WHITE
            );
            GameApp.drawTextCentered("basic", "Opnieuw spelen", centerX, RESET_BUTTON_Y - 7, Color.WHITE);
            GameApp.endSpriteRendering();
            return;
        }

        GameApp.startSpriteRendering();
        GameApp.drawTexture(BACKGROUND_TEXTURE, 0, 0, getWorldWidth(), getWorldHeight());
        GameApp.endSpriteRendering();

        GameApp.startShapeRenderingFilled();
        GameApp.drawRect(MONITOR_X, MONITOR_Y, MONITOR_WIDTH, MONITOR_HEIGHT, MONITOR_SCREEN_COLOR);
        GameApp.endShapeRendering();

        GameApp.startSpriteRendering();
        GameApp.drawText("basic", "Score: " + score + "   High score: " + highScore, 20, getWorldHeight() - 20, Color.WHITE);
        GameApp.drawTextCentered("basic", "INSTRUCTIES", centerX, MONITOR_Y + MONITOR_HEIGHT - 18, Color.WHITE);
        GameApp.drawTextCentered("basic", currentInstruction.prompt, centerX, MONITOR_Y + 118, currentInstruction.promptColor);
        GameApp.drawTextCentered("basic", currentInstruction.hint, centerX, MONITOR_Y + 94, "amber-500");
        String progressText = currentInstruction.waitForTimer
                ? "Wacht tot de tijd op is."
                : "Voortgang: " + instructionProgress + "/" + currentInstruction.requiredPresses;
        GameApp.drawTextCentered("basic", progressText, centerX, MONITOR_Y + 70, Color.WHITE);
        GameApp.drawTextCentered("basic", String.format(java.util.Locale.ROOT, "Tijd: %.1f s", timeRemaining), centerX, MONITOR_Y + 46, Color.WHITE);
        GameApp.endSpriteRendering();
    }

    private void startGameOver() {
        gameOver = true;
    }

    private void resetGame() {
        score = 0;
        gameOver = false;
        createNextInstruction();
    }

    private void createNextInstruction() {
        currentInstruction = createInstruction();
        currentStep = 0;
        pressedButtons = new boolean[BUTTON_LABELS.length];
        instructionProgress = 0;
        currentInstructionAwardsScore = true;
        timeRemaining = Math.max(
                MIN_TIME_SECONDS,
                START_TIME_SECONDS - score * TIME_DECREASE_PER_INSTRUCTION
        );
    }

    private Instruction createInstruction() {
        List<Supplier<Instruction>> instructionMethods = new ArrayList<>();
        // Elke verwijzing is een instructiemethode; per level wordt er willekeurig één gekozen.
        instructionMethods.add(this::createDirectColorInstruction);
        instructionMethods.add(this::createNonPrimaryColorInstruction);
        instructionMethods.add(this::dubbelstenen);
        instructionMethods.add(this::rattenTellenInstruction);
        instructionMethods.add(this::ratknop);

        if (score >= 3) {
            instructionMethods.add(this::klikniet);
            instructionMethods.add(this::createFifteenClicksInstruction);
            instructionMethods.add(this::doyoulikethegame);
            instructionMethods.add(this::press4times);
            instructionMethods.add(this::createPentagonInstruction);
            instructionMethods.add(this::druknietopgeel);
            instructionMethods.add(this::druknietopgroen);
            instructionMethods.add(this::druknietoprood);
            instructionMethods.add(this::geenblauw);
            instructionMethods.add(this::pressColorLight);
        }

        return instructionMethods.get(random.nextInt(instructionMethods.size())).get();
    }

    private Instruction createDirectColorInstruction() {
        int button = random.nextInt(BUTTON_LABELS.length);
        return new Instruction(
                "Druk op de " + BUTTON_ADJECTIVES[button] + " knop.",
                "",
                buttonStep(button)
        );
    }

    private Instruction createNonPrimaryColorInstruction() {
        return new Instruction(
                "Klik op de kleur die geen primaire kleur is.",
                "",
                buttonStep(GREEN_BUTTON)
        );
    }

    private Instruction dubbelstenen() {
        int[] anyButton = buttonStep(BLUE_BUTTON, RED_BUTTON, GREEN_BUTTON, YELLOW_BUTTON);
        return new Instruction(
                "Tel de ogen van twee dobbelsteen-zijden op.",
                "",
                true,
                anyButton,
                anyButton,
                anyButton,
                anyButton,
                anyButton,
                anyButton,
                anyButton
        );
    }

    private Instruction rattenTellenInstruction() {
        return new Instruction(
                "Kijk naar de achtergrond, tel de ratten en klik even vaak op een knop.",
                "Het aantal ratten is willekeurig: 0, 1 of 3.",
                true,
                buttonStep(BLUE_BUTTON, RED_BUTTON, GREEN_BUTTON, YELLOW_BUTTON)
        );
    }

    private Instruction ratknop() {
        return new Instruction(
                "only press when you see a rat.",
                "Druk altijd op een knop zodra de rat verschijnt.",
                true,
                buttonStep(BLUE_BUTTON, RED_BUTTON, GREEN_BUTTON, YELLOW_BUTTON)
        );
    }

    private Instruction pressColorLight() {
        return new Instruction(
                "Welke kleur is het licht uit de deur?",
                "",
                buttonStep(GREEN_BUTTON)
        );
    }

    private Instruction klikniet() {
        return new Instruction(
                "Druk niet op een knop.",
                "Wacht tot de timer op is.",
                Color.WHITE,
                false,
                -1,
                true
        );
    }

    private Instruction doyoulikethegame() {
        return new Instruction(
                "Do you like the game?",
                "Green = yes; Yellow = i don't know; Red = no.",
                Color.WHITE,
                true,
                YELLOW_BUTTON,
                buttonStep(GREEN_BUTTON, YELLOW_BUTTON)
        );
    }

    private Instruction press4times() {
        return new Instruction(
                "press any button 4 times.",
                "druk 4 keer op een knop.",
                true,
                buttonStep(BLUE_BUTTON, RED_BUTTON, GREEN_BUTTON, YELLOW_BUTTON),
                buttonStep(BLUE_BUTTON, RED_BUTTON, GREEN_BUTTON, YELLOW_BUTTON),
                buttonStep(BLUE_BUTTON, RED_BUTTON, GREEN_BUTTON, YELLOW_BUTTON),
                buttonStep(BLUE_BUTTON, RED_BUTTON, GREEN_BUTTON, YELLOW_BUTTON)
        );
    }

    private Instruction createPentagonInstruction() {
        int[] anyButton = buttonStep(BLUE_BUTTON, RED_BUTTON, GREEN_BUTTON, YELLOW_BUTTON);
        return new Instruction(
                "how many conners does a pentagon have?.",
                "hoeveel hoeken heeft een pentagon?",
                true,
                anyButton,
                anyButton,
                anyButton,
                anyButton,
                anyButton
        );
    }

    private Instruction createFifteenClicksInstruction() {
        int[] anyButton = buttonStep(BLUE_BUTTON, RED_BUTTON, GREEN_BUTTON, YELLOW_BUTTON);
        return new Instruction(
                "QUIKLY PRESS ANY BUTTON 15 TIMES!!",
                "SNEL DRUK OP EEN KNOP 15 KEER!!",
                true,
                anyButton,
                anyButton,
                anyButton,
                anyButton,
                anyButton,
                anyButton,
                anyButton,
                anyButton,
                anyButton,
                anyButton,
                anyButton,
                anyButton,
                anyButton,
                anyButton,
                anyButton
        );
    }

    private Instruction druknietopgeel() {
        return new Instruction(
                "dont press yellow.",
                "druk niet op geel.",
                Color.YELLOW,
                true,
                buttonStep(BLUE_BUTTON, GREEN_BUTTON, RED_BUTTON)
        );
    }

    private Instruction druknietopgroen() {
        return new Instruction(
                "dont press green",
                "druk niet op groen",
                Color.GREEN,
                true,
                buttonStep(BLUE_BUTTON, YELLOW_BUTTON, RED_BUTTON)
        );
    }

    private Instruction druknietoprood() {
        return new Instruction(
                "Klik op een knop, behalve rood.",
                "",
                true,
                buttonStep(BLUE_BUTTON, GREEN_BUTTON, YELLOW_BUTTON)
        );
    }

    private Instruction geenblauw() {
        return new Instruction(
                "QUIKLY PRESS EVERYTHING!! except blue",
                "",
                Color.BLUE,
                false,
                buttonStep(RED_BUTTON, YELLOW_BUTTON, GREEN_BUTTON)
        );
    }

    private void handleButtonPress(int pressedButton) {
        if (currentInstruction.waitForTimer) {
            startGameOver();
            return;
        }

        int[] requiredButtons = currentInstruction.buttonSteps[currentStep];
        if (!containsButton(requiredButtons, pressedButton)
                || (!currentInstruction.anyButtonSteps[currentStep] && pressedButtons[pressedButton])) {
            startGameOver();
            return;
        }

        instructionProgress++;
        if (currentInstruction.anyButtonSteps[currentStep]) {
            if (pressedButton == currentInstruction.noScoreButton) {
                currentInstructionAwardsScore = false;
            }
            currentStep++;
            pressedButtons = new boolean[BUTTON_LABELS.length];
        } else {
            pressedButtons[pressedButton] = true;
            if (allButtonsPressed(requiredButtons)) {
                currentStep++;
                pressedButtons = new boolean[BUTTON_LABELS.length];
            }
        }

        if (currentStep == currentInstruction.buttonSteps.length) {
            completeCurrentInstruction();
        }
    }

    private void completeCurrentInstruction() {
        if (currentInstructionAwardsScore) {
            score++;
            if (score > highScore) {
                highScore = score;
                preferences.putInteger(HIGH_SCORE_KEY, highScore);
                preferences.flush();
            }
        }
        createNextInstruction();
    }

    private int[] buttonStep(int... buttons) {
        return buttons;
    }

    private boolean containsButton(int[] buttons, int pressedButton) {
        for (int button : buttons) {
            if (button == pressedButton) {
                return true;
            }
        }
        return false;
    }

    private boolean allButtonsPressed(int[] buttons) {
        for (int button : buttons) {
            if (!pressedButtons[button]) {
                return false;
            }
        }
        return true;
    }

    private int getPressedButton(float mouseX, float mouseY, float centerX, float centerY) {
        for (int i = 0; i < BUTTON_LABELS.length; i++) {
            float dx = mouseX - (centerX + BUTTON_X_OFFSETS[i]);
            float dy = mouseY - (centerY + BUTTON_Y_OFFSETS[i]);
            float normalizedX = dx / (BUTTON_HIT_WIDTHS[i] / 2);
            float normalizedY = dy / (BUTTON_HIT_HEIGHTS[i] / 2);
            if (normalizedX * normalizedX + normalizedY * normalizedY <= 1) {
                return i;
            }
        }
        return -1;
    }

    private boolean isResetButtonClicked(float mouseX, float mouseY, float centerX) {
        return mouseX >= centerX - RESET_BUTTON_WIDTH / 2
                && mouseX <= centerX + RESET_BUTTON_WIDTH / 2
                && mouseY >= RESET_BUTTON_Y - RESET_BUTTON_HEIGHT / 2
                && mouseY <= RESET_BUTTON_Y + RESET_BUTTON_HEIGHT / 2;
    }

    @Override
    public void hide() {
        GameApp.disposeFont("basic");
        GameApp.disposeFont("gameOverScores");
        GameApp.disposeTexture(BACKGROUND_TEXTURE);
        GameApp.disposeTexture(GAME_OVER_BACKGROUND_TEXTURE);
        GameApp.disposeTexture(GAME_OVER_TEXTURE);
    }
}

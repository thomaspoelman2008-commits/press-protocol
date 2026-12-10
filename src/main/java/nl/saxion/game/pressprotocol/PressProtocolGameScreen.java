package nl.saxion.game.pressprotocol;

import com.badlogic.gdx.Input;
import com.badlogic.gdx.graphics.Color;

import nl.saxion.gameapp.GameApp;
import nl.saxion.gameapp.screens.ScalableGameScreen;

public class PressProtocolGameScreen extends ScalableGameScreen {

        public static final float SCREEN_WORLD_WIDTH = 1920;
        public static final float SCREEN_WORLD_HEIGHT = 1000;
        //berrekeningen voor coördinaten één vierde, de helft, en drie vierde, van scherm breete, en scherm hoogte.
        public static final int QUARTER_WIDTH = (int)(SCREEN_WORLD_WIDTH / 4);
        public static final int HALF_WIDTH = (int)(SCREEN_WORLD_WIDTH / 4);
        public static final int THREE_QUARTER_WIDTH = (int)(SCREEN_WORLD_WIDTH * 3 / 4);

        public static final int QUARTER_HEIGHT = (int)(SCREEN_WORLD_HEIGHT / 4);
        public static final int HALF_HEIGHT = (int)(SCREEN_WORLD_HEIGHT / 2);
        public static final int THREE_QUARTER_HEIGHT = (int)(SCREEN_WORLD_HEIGHT * 3 / 4);
        //berrekeningen voor coördinaten één derde, en twee derde breete en hoogte.
        public static final int THIRD_WIDTH = (int)(SCREEN_WORLD_WIDTH * 1.0 / 3);
        public static final int TWO_THIRDS_WIDTH = (int)(SCREEN_WORLD_WIDTH * 2.0 / 3);

        public static final int THIRD_HEIGHT = (int)(SCREEN_WORLD_HEIGHT * 1.0 / 3);
        public static final int TWO_THIRDS_HEIGHT = (int)(SCREEN_WORLD_HEIGHT * 2.0 / 3);
        //berekeningen voor scherm centrum.
        public static final int CENTER_X = (int)(SCREEN_WORLD_WIDTH / 2);
        public static final int CENTER_Y = (int)(SCREEN_WORLD_HEIGHT / 2);

        public static final int CIRCLE_MARGIN = 100; //hoeveel ruimte tussen de knoppen, in pixels
        
        public static final int CIRCLE_RADIUS = 150; //radius, in pixels
        //vastgezette berrekeningen voor de locaties van de 4 circels (knoppen)
        public static final int CIRCLE1_X = CENTER_X - (int)(CIRCLE_RADIUS + CIRCLE_MARGIN);
        public static final int CIRCLE1_Y = CENTER_Y - (int)(CIRCLE_RADIUS + CIRCLE_MARGIN);

        public static final int CIRCLE2_X = CENTER_X + (int)(CIRCLE_RADIUS + CIRCLE_MARGIN);
        public static final int CIRCLE2_Y = CENTER_Y - (int)(CIRCLE_RADIUS + CIRCLE_MARGIN);

        public static final int CIRCLE3_X = CENTER_X - (int)(CIRCLE_RADIUS + CIRCLE_MARGIN);
        public static final int CIRCLE3_Y = CENTER_Y + (int)(CIRCLE_RADIUS + CIRCLE_MARGIN);

        public static final int CIRCLE4_X = CENTER_X + (int)(CIRCLE_RADIUS + CIRCLE_MARGIN);
        public static final int CIRCLE4_Y = CENTER_Y + (int)(CIRCLE_RADIUS + CIRCLE_MARGIN);

        //muis op wereld want de game APP sucks.
        public int mouseX = 0;
        public int mouseY = 0;

        public static int level = 0;

        // gameover variabelen.
        private boolean isGameOver = false;
        private float gameOverTimer = 0f;
        private long gameOverSoundId = -1L;
        private static final float GAME_OVER_DURATION = 3f;

        //levels object (reynout)
        String[] levels = {
            // Dit is de lijst van taken die de speler kan krijgen. (elk level)
            "Press the blue button", //1
            "Press the red button", //2
            "Press the yellow button", //3
            "Press the green button", //4
            "Press blue, then green", //5
            "Press yellow, then red", //6
            "Do not press red", //7
            "Press every button once", //8
            "Press the color of grass", //9
            "Press the color of fire", //10
            "Do nothing", //11
            "Press all buttons once", //12
            "Press the red button when you see a rat", //13
            "DON'T PRESS ANY BUTTON", //14
            "Press the button that is the same color as the door", //15
            "PRESS ANY BUTTON", //16
            "Press either red or blue", //17
            "Press any button that is not green", //18
            "Press any button that is not yellow", //19
            "Press any button that is not red", //20
            "Press any button that is not blue", //21
            "Press blue, then red, then green, then yellow", //22
            "Press red, then yellow, then blue, then green", //23
            "Don't press red", //24
            "Don't press blue", //25
            "Don't press green", //26
            "Don't press yellow", //27
            "Press the 0xFF0000 button", //28
            "Press the 0x00FF00 button", //29
            "Press the 0x0000FF button", //30
            "Press the 0xFFFF00 button", //31
            "Press the red button 0b0111 times", //32
            "Press the blue button 0b0111 times", //33
            "Press the green button 0b0111 times", //34
            "Press the yellow button 0b0111 times", //35
            "Press the red button 0b1000 times", //36
            "Press the blue button 0b1000 times", //37
            "Press the green button 0b1000 times", //38
            "Press the yellow button 0b1000 times", //39
            "Press the button that isn't red, blue or green", //40
            "Press the button that isn't red, blue or yellow", //41
            "Press the button that isn't red, green or yellow", //42
            "Press the button that isn't blue, green or yellow" //43
        };

        //overige variablen
        public double remainingTime = 5;
        // public static final int CIRCLE2_X = CENTER_X + (int)(R * 0.5);


        
        public PressProtocolGameScreen() {
            super((int)SCREEN_WORLD_WIDTH, (int)SCREEN_WORLD_HEIGHT);
        }   

    @Override
    public void show() {
        GameApp.addFont("roboto","fonts/Roboto_SemiBold.ttf", 16);
        GameApp.addFont("roboto32","fonts/Roboto_SemiBold.ttf", 32);
        GameApp.addFont("roboto64","fonts/Roboto_SemiBold.ttf", 64);
        GameApp.addFont("roboto12","fonts/Roboto_SemiBold.ttf", 12);
        GameApp.addTexture("background", "textures/Background.jpg");
        GameApp.addTexture("gameOverImage", "textures/game_over-removebg-preview.png");
        GameApp.addSound("gameOverSound", "audio/gameOverSound.wav");
        isGameOver = false;
        gameOverTimer = 0f;
        gameOverSoundId = -1L;
        remainingTime = 5d;
    }

    @Override
    public void render(float delta) { //delta is de frame duur in ms — volgensmij?
        GameApp.setResizable(true);
        super.render(delta);

        //game over code.
        if (isGameOver) {
            if (isAnyKeyJustPressed()) {
                isGameOver = false;
                remainingTime = 5d;
                if (gameOverSoundId != -1L) {
                    GameApp.stopSound(gameOverSoundId);
                    gameOverSoundId = -1L;
                }
                return;
            }

            gameOverTimer -= delta;
            GameApp.clearScreen("black");
            GameApp.startSpriteRendering();

            float imageWidth = GameApp.getTextureWidth("gameOverImage");
            float imageHeight = GameApp.getTextureHeight("gameOverImage");
            float scale = Math.min(
                getWorldWidth() * 0.8f / imageWidth,
                getWorldHeight() * 0.8f / imageHeight
            );

            GameApp.drawTextureCentered(
                "gameOverImage",
                getWorldWidth() / 2f,
                getWorldHeight() / 2f,
                imageWidth * scale,
                imageHeight * scale
            );

            GameApp.endSpriteRendering();

            if (gameOverTimer <= 0f && gameOverSoundId != -1L) {
                GameApp.stopSound(gameOverSoundId);
                gameOverSoundId = -1L;
            }
            return;
        }

        GameApp.clearScreen();
        GameApp.startShapeRenderingFilled();
        GameApp.startSpriteRendering();

        //update de muis in de mainloop, voor muis Y omdat wereld (0,0) links onder en muis (0,0) links boven, synct deze berekening de muis met wereld alignment
        mouseX = GameApp.getMousePositionInWindowX();
        mouseY = (int)SCREEN_WORLD_HEIGHT - GameApp.getMousePositionInWindowY();

        boolean leftButtonDown = GameApp.isButtonPressed(Input.Buttons.LEFT);

        //reynouts code, tel af per delta (timer die afteld)
        remainingTime -= delta;

        if (remainingTime <= 0) {
            System.out.println("Time's up!");

            //game over scherm
            gameOver();
            remainingTime = 5d;
        };

        //simpele functie met punt(x1,y1,x2,y2) afstand, en dan afstand tot elke cirkel — waarbij circel dus de placeholder/klick radius is voor de speler
        int afstandCirkel1 = (int)hypotenuse(mouseX, mouseY, CIRCLE1_X, CIRCLE1_Y);
        int afstandCirkel2 = (int)hypotenuse(mouseX, mouseY, CIRCLE2_X, CIRCLE2_Y);
        int afstandCirkel3 = (int)hypotenuse(mouseX, mouseY, CIRCLE3_X, CIRCLE3_Y);
        int afstandCirkel4 = (int)hypotenuse(mouseX, mouseY, CIRCLE4_X, CIRCLE4_Y);


    
        
        GameApp.drawCircle(CIRCLE1_X, CIRCLE1_Y, CIRCLE_RADIUS, "yellow-200");
        GameApp.drawCircle(CIRCLE2_X, CIRCLE2_Y, CIRCLE_RADIUS, "yellow-200");
        GameApp.drawCircle(CIRCLE3_X, CIRCLE3_Y, CIRCLE_RADIUS, "yellow-200");
        GameApp.drawCircle(CIRCLE4_X, CIRCLE4_Y, CIRCLE_RADIUS, "yellow-200");


        if (afstandCirkel1 < CIRCLE_RADIUS &&  leftButtonDown) {
            GameApp.drawCircle(CIRCLE1_X, CIRCLE1_Y, CIRCLE_RADIUS, "gray-200");
            pressButton();
        }
        if (afstandCirkel2 < CIRCLE_RADIUS && leftButtonDown) {
            GameApp.drawCircle(CIRCLE2_X, CIRCLE2_Y, CIRCLE_RADIUS, "gray-200");
            pressButton();
        }
        if (afstandCirkel3 < CIRCLE_RADIUS && leftButtonDown) {
            GameApp.drawCircle(CIRCLE3_X, CIRCLE3_Y, CIRCLE_RADIUS, "gray-200");
            pressButton();
        }
        if (afstandCirkel4 < CIRCLE_RADIUS && leftButtonDown) {
            GameApp.drawCircle(CIRCLE4_X, CIRCLE4_Y, CIRCLE_RADIUS, "gray-200");
            pressButton();
        }
        
        

        
        String timeLeft = "Hallo - time left: "+ (int) Math.ceil(remainingTime);
        GameApp.drawText("roboto64",  timeLeft, (int)getTextCentre_X_FromtText("roboto64", timeLeft, (double)CENTER_X), (int)getTextCentre_Y_FromtText("roboto64", timeLeft, (double)CENTER_Y), "white");

        showInstrution(level);
        GameApp.endSpriteRendering();
        GameApp.endShapeRendering();
    }
    @Override
    public void hide() {
        if (gameOverSoundId != -1L) {
            GameApp.stopSound(gameOverSoundId);
            gameOverSoundId = -1L;
        }
        GameApp.disposeSound("gameOverSound");
        GameApp.disposeTexture("background");
        GameApp.disposeTexture("gameOverImage");
        GameApp.disposeFont("roboto32");
        GameApp.disposeFont("roboto64");
        GameApp.disposeFont("roboto");
        GameApp.disposeFont("roboto12");
    }

    public class Level {
        String instruction = "";
        int remainingTime = 0;
        
    }

    //functie voor afstand tussen 2 punten — combinatie van punt1(x1,y1) en punt2(x2,y2).
    public double hypotenuse (double  x1, double y1, double x2 , double y2) {
        return Math.sqrt(Math.pow((x1-x2), 2) + Math.pow((y1-y2), 2));
    }

    // functie die checkt of een toets net is ingedrukt, door alle keycodes te checken.
    private boolean isAnyKeyJustPressed() {
        for (int keyCode = 0; keyCode <= Input.Keys.MAX_KEYCODE; keyCode++) {
            if (GameApp.isKeyJustPressed(keyCode)) {
                return true;
            }
        }
        return false;
    }

    //omdat text links onder begint met tekenen gebruiken we helper functie die de text centrum voor x en y returns..
    public double getTextCentre_X_FromtText(String font, String text, double x) {
        return x - (GameApp.getTextWidth(font, text) / 2d);
    };
    public double getTextCentre_Y_FromtText(String font, String text, double y) {
        return y -GameApp.getTextHeight(font, text) / 2d;
    };


    //code van , fred jumpscare.
    private void gameOver() {
        if (isGameOver) return;

        isGameOver = true;
        gameOverTimer = GAME_OVER_DURATION;
        gameOverSoundId = GameApp.playSound("gameOverSound");
    }

    //code game over
    public void pressButton() {
        
    }


    //laat de instructie zien (reynout).
    public void showInstrution(int level){
       // instructie op scherm laten zien
        GameApp.drawTextCentered(
            "roboto64",
            levels[level],
            getWorldWidth() / 2f,
            getWorldHeight() / 3f - 50,
            Color.WHITE
        );
        
        
    }

}


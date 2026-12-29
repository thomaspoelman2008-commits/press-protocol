package nl.saxion.game.pressprotocol;

import com.badlogic.gdx.Input;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.Texture;

import nl.saxion.gameapp.GameApp;
import nl.saxion.gameapp.screens.ScalableGameScreen;

public class PressProtocolGameScreen extends ScalableGameScreen {

    public static final float SCREEN_WORLD_WIDTH = 1920;
    public static final float SCREEN_WORLD_HEIGHT = 1000;
    //berrekeningen voor coördinaten één vierde, de helft, en drie vierde, van scherm breete, en scherm hoogte.
    public static final int QUARTER_WIDTH = (int)(SCREEN_WORLD_WIDTH / 4);
    public static final int HALF_WIDTH = (int)(SCREEN_WORLD_WIDTH / 2);
    public static final int THREE_QUARTER_WIDTH = (int)(SCREEN_WORLD_WIDTH * 3 / 4);

    public static final int QUARTER_HEIGHT = (int)(SCREEN_WORLD_HEIGHT / 4);
    public static final int HALF_HEIGHT = (int)(SCREEN_WORLD_HEIGHT / 2);
    public static final int THREE_QUARTER_HEIGHT = (int)(SCREEN_WORLD_HEIGHT * 3 / 4);
    //berrekeningen voor coördinaten één derde, en twee derde breete en hoogte.
    public static final int THIRD_WIDTH = (int)(SCREEN_WORLD_WIDTH * 1.0 / 3);
    public static final int TWO_THIRDS_WIDTH = (int)(SCREEN_WORLD_WIDTH * 2.0 / 3);

    public static final int THIRD_HEIGHT = (int)(SCREEN_WORLD_HEIGHT * 1.0 / 3);
    public static final int TWO_THIRDS_HEIGHT = (int)(SCREEN_WORLD_HEIGHT * 2.0 / 3);

    //berrekening voor coördinaten één zeste en vijf zeste (want 2 zeste is derde, 3 zeste is 1 tweede zerste enz...)
    public static final int SIXTH_WIDTH = (int)(SCREEN_WORLD_WIDTH * 1 / 6);
    public static final int FIVE_SIXT_WIDTH = (int)(SCREEN_WORLD_WIDTH * 5 / 6);

    public static final int SIXTH_HEIGHT = (int)(SCREEN_WORLD_HEIGHT * 1 / 6);
    public static final int FIVE_SIXT_HEIGHT = (int)(SCREEN_WORLD_HEIGHT * 5 / 6);

    //berrekening voor coördinaten één vijfde tm vier vijfde.
    public static final int FIFTH_WIDTH = (int)(SCREEN_WORLD_WIDTH * 1 / 5);
    public static final int TWO_FIFTH_WIDTH = (int)(SCREEN_WORLD_WIDTH * 2 / 5);
    public static final int THREE_FIFTH_WIDTH = (int)(SCREEN_WORLD_WIDTH * 3 / 5);
    public static final int FOUR_FIFTH_WIDTH = (int)(SCREEN_WORLD_WIDTH * 4 / 5);

    public static final int FIFTH_HEIGHT = (int)(SCREEN_WORLD_HEIGHT * 1 / 5);
    public static final int TWO_FIFTH_HEIGHT = (int)(SCREEN_WORLD_HEIGHT * 2 / 5);
    public static final int THREE_FIFTH_HEIGHT = (int)(SCREEN_WORLD_HEIGHT * 3 / 5);
    public static final int FOUR_FIFTH_HEIGHT = (int)(SCREEN_WORLD_HEIGHT * 4 / 5);

    //berekeningen voor scherm centrum.
    public static final int CENTER_X = (int)(SCREEN_WORLD_WIDTH / 2);
    public static final int CENTER_Y = (int)(SCREEN_WORLD_HEIGHT / 2);

    //circel waardes en andere extra waardes
    public static final int CIRCLE_MARGIN = 30; //hoeveel ruimte tussen de knoppen, in pixels
    
    public static final int CIRCLE_RADIUS = 100; //radius, in pixels
    public static final int CIRCLE_DIAMETER = 2*CIRCLE_RADIUS; //radius, in pixels

    public static final int BACKGROUND_SCREEN_CENTRE_OFFSET = 46;
    public static final int BACKGROUND_SCREEN_CENTRE_X = CENTER_X + BACKGROUND_SCREEN_CENTRE_OFFSET;
    
    public static final int BACKGROUND_BUTTONPLATE_CENTRE_X = BACKGROUND_SCREEN_CENTRE_X;
    public static final int BACKGROUND_BUTTONPLATE_CENTRE_Y = QUARTER_HEIGHT;
    
    //elementen coördinaten
    
    //vastgezette berrekeningen voor de locaties van de 4 circels (knoppen)
    //red
    public static final int CIRCLE1_X = TWO_FIFTH_WIDTH + BACKGROUND_SCREEN_CENTRE_OFFSET;
    public static final int CIRCLE1_Y = SIXTH_HEIGHT;

    //green
    public static final int CIRCLE2_X = THREE_FIFTH_WIDTH + BACKGROUND_SCREEN_CENTRE_OFFSET;
    public static final int CIRCLE2_Y = SIXTH_HEIGHT;

    //blue
    public static final int CIRCLE3_X = BACKGROUND_BUTTONPLATE_CENTRE_X - (int)(CIRCLE_RADIUS + CIRCLE_MARGIN);
    public static final int CIRCLE3_Y = BACKGROUND_BUTTONPLATE_CENTRE_Y + CIRCLE_RADIUS;

    //yellow
    public static final int CIRCLE4_X = BACKGROUND_BUTTONPLATE_CENTRE_X + (int)(CIRCLE_RADIUS + CIRCLE_MARGIN);
    public static final int CIRCLE4_Y = BACKGROUND_BUTTONPLATE_CENTRE_Y + CIRCLE_RADIUS;

    //vastgezette locatie van knoppen
    public static final int START_CIRCLE_X = BACKGROUND_BUTTONPLATE_CENTRE_X;
    public static final int START_CIRCLE_Y = BACKGROUND_BUTTONPLATE_CENTRE_Y;

    public static final int MAIN_TITLE_X = BACKGROUND_SCREEN_CENTRE_X;
    public static final int MAIN_TITLE_Y = FIVE_SIXT_HEIGHT;

    public static final int START_MESSAGE_X = BACKGROUND_SCREEN_CENTRE_X;
    public static final int START_MESSAGE_Y = TWO_THIRDS_HEIGHT;

    public static final int INSTRUCTION_X = BACKGROUND_SCREEN_CENTRE_X;
    public static final int INSTRUCTION_Y = FIVE_SIXT_HEIGHT;

    public static final int TIME_LEFT_TEXT_X = BACKGROUND_SCREEN_CENTRE_X;
    public static final int TIME_LEFT_TEXT_Y = TWO_THIRDS_HEIGHT;

    //muis op wereld want de game APP sucks.
    public int mouseX = 0;
    public int mouseY = 0;

    public static int level = 0;

    //instructie kleur
    public Color instructionColor = Color.WHITE;

    //class waarmee je aangeeft hoeveel je iets moet gedrukt worden, en hoeveel de user heeft geklikt.
    final class AmoundPressed {
        public int redTimesHasToBePressed = 0;
        public int greenTimesHasToBePressed = 0;
        public int blueTimesHasToBePressed = 0;
        public int yellowTimesHasToBePressed = 0;

        //tel totaal aantal positieve getallen op voor ttotaal
        public int totalTimesHasToBePressed(){return zeroCheck(this.redTimesHasToBePressed) + zeroCheck(this.greenTimesHasToBePressed) + zeroCheck(this.blueTimesHasToBePressed) + zeroCheck(this.yellowTimesHasToBePressed);};

        //de aantallen of specificaties om level te halen
        public boolean useTotal = false;
        public boolean ignoreTotal = false;

        public static int redGotPressedAmoundOfTimes = 0;
        public static int greenGotPressedAmoundOfTimes = 0;
        public static int blueGotPressedAmoundOfTimes = 0;
        public static int yellowGotPressedAmoundOfTimes = 0;

        public static int totalPresses() {return AmoundPressed.redGotPressedAmoundOfTimes + AmoundPressed.greenGotPressedAmoundOfTimes + AmoundPressed.blueGotPressedAmoundOfTimes + AmoundPressed.yellowGotPressedAmoundOfTimes;};

        //constructor that gets the level amound — some of them use the total amound or ignore the total
        private AmoundPressed(int red, int green, int blue, int yellow) {
            this.redTimesHasToBePressed = red;
            this.greenTimesHasToBePressed = green;
            this.blueTimesHasToBePressed = blue;
            this.yellowTimesHasToBePressed = yellow;
        }
        private AmoundPressed(int red, int green, int blue, int yellow, boolean useTotal) {
            this.redTimesHasToBePressed = red;
            this.greenTimesHasToBePressed = green;
            this.blueTimesHasToBePressed = blue;
            this.yellowTimesHasToBePressed = yellow;
            this.useTotal = useTotal;
        }
        private AmoundPressed(int red, int green, int blue, int yellow, int ignoreTotal) {
            this.redTimesHasToBePressed = red;
            this.greenTimesHasToBePressed = green;
            this.blueTimesHasToBePressed = blue;
            this.yellowTimesHasToBePressed = yellow;
            this.ignoreTotal = ignoreTotal > 0;
        };
    }

    // check returnZeroWhenLowerThenZeroElseReturnGivenNumber; helper function
    public int zeroCheck(int number) {
        return number < 0 ? 0: number;
    }

    //instructie object (thomas)
    public static final class Instruction {
        public final String prompt;
        public final Color instructionColor;

        public final AmoundPressed UserAmoundOfButtonPressed;

        private Instruction(String prompt, Color instructionColor, AmoundPressed UserAmoundOfButtonPressed) {
            this.prompt = prompt;
            this.instructionColor = instructionColor;
            this.UserAmoundOfButtonPressed = UserAmoundOfButtonPressed;
            // for (int i = 0; i < buttonSteps.length; i++) {
            //     presses += anyButtonPerStep ? 1 : buttonSteps[i].length;
            // };
            // this.requiredPresses = presses;
        };
    };

    //levels object (thomas)
    Instruction[] levels = {
        // Dit is de lijst van taken die de speler kan krijgen. (elk level)
        new Instruction("Druk 4 keer", Color.WHITE, new AmoundPressed(4,0,0,0, true)), 
        // new Instruction("QUIKLY PRESS ANY BUTTON 30 TIMES!!",Color.WHITE, new AmoundPressed(30,0,0,0, true)), 
        new Instruction("Press the yellow or Green button 0o 017 times",Color.WHITE, new AmoundPressed(15,-1,-1,0, true)), 
        new Instruction("Press the red or blue button 0o 024 times",Color.WHITE, new AmoundPressed(20,-1,0,-1, true)),
        new Instruction("Press the blue button 0x 000a times",Color.WHITE, new AmoundPressed(0,0,10,0)), 
        new Instruction("Press the Green button 0x 0010 times",Color.WHITE, new AmoundPressed(0,16,0,0)),
        new Instruction("Press the Yellow button 0x 000F times",Color.WHITE, new AmoundPressed(0,0,0,15)),
        // new Instruction("always press when you see a rat.",Color.WHITE, new AmoundPressed(0,0,0,0)),
        new Instruction("Welke kleur is het licht uit de deur?.",Color.WHITE, new AmoundPressed(0,0,0,1)),
        new Instruction("press any button 4 times.",Color.WHITE, new AmoundPressed(3,0,0,1, true)),
        new Instruction("how many conners does a pentagon have?",Color.WHITE, new AmoundPressed(5,0,0,0, true)),
        new Instruction("QUIKLY PRESS ANY BUTTON 15 TIMES!! ",Color.WHITE, new AmoundPressed(15,0,0,0, true)),
        new Instruction("QUIKLY PRESS EVERYTHING!! except blue ",Color.BLUE, new AmoundPressed(1,0,-1,0, true)),
        new Instruction("Press the blue button",Color.WHITE, new AmoundPressed(-1,-1,0,-1, 1)), 
        new Instruction("Press the RED button",Color.WHITE, new AmoundPressed(0,-1,-1,-1, 1)), 
        new Instruction("Press the Yellow button",Color.WHITE, new AmoundPressed(-1,-1,-1,0, 1)),
        new Instruction("Press the Green button",Color.WHITE, new AmoundPressed(0,1,0,0)),
        new Instruction("Press blue, then green",Color.WHITE, new AmoundPressed(0,1,1,0)),
        new Instruction("Press yellow, then red",Color.WHITE, new AmoundPressed(1,0,0,1)),
        new Instruction("Press every button once",Color.WHITE, new AmoundPressed(1,1,1,1)),
        new Instruction("Do nothing",Color.WHITE, new AmoundPressed(0,0,0,0)),
        new Instruction("Press all buttons once",Color.WHITE, new AmoundPressed(1,1,1,1)),
        new Instruction("Press the red button when you see a rat",Color.WHITE, new AmoundPressed(1,0,0,0)),
        new Instruction("DON'T PRESS ANY BUTTON",Color.WHITE, new AmoundPressed(0,0,0,0)),
        new Instruction("Press the button that is the same color as the door",Color.WHITE, new AmoundPressed(0,0,0,1)),
        new Instruction("PRESS ANY BUTTON",Color.WHITE, new AmoundPressed(1,0,0,0)),
        new Instruction("Press either red or blue",Color.WHITE, new AmoundPressed(1,0,0,0)),
        new Instruction("Press any button that is not green",Color.WHITE, new AmoundPressed(1,0,0,0)),
        new Instruction("Press any button that is not yellow",Color.WHITE, new AmoundPressed(1,0,0,0)),
        new Instruction("Press any button that is not red",Color.WHITE, new AmoundPressed(0,1,0,0)),
        new Instruction("Press any button that is not blue",Color.WHITE, new AmoundPressed(1,0,0,0)),

        new Instruction( "always press when you see a RAT",Color.WHITE, new AmoundPressed(0,0,0,0, true)),
        // new Instruction("Press the yellow or Green button 0o 017 times",Color.WHITE, new AmoundPressed(-1,6,-1,0, true)),
        // new Instruction("QUIKLY PRESS ANY BUTTON 30 TIMES!!",Color.WHITE, new AmoundPressed(7,0,0,0, true)),
        // new Instruction("Klik 1 keer, niet op geel", Color.WHITE, new AmoundPressed(0, 0, 2, -1 )),
        // new Instruction("Druk 15 keer.", Color.WHITE, new AmoundPressed(7,8,0,0, true)),
        // new Instruction("Druk op paars.", Color.WHITE, new AmoundPressed(1,1,0,0)),
        // new Instruction("Druk 4 keer", Color.WHITE, new AmoundPressed(0,0,0,-1, true)),
    };

    //overige variablen
    //level time
    public final double GAME_START_LEVEL_LENGTH = 10; //t in seconde
    public double remainingTime = GAME_START_LEVEL_LENGTH;
    public double levelLength = 10;
    public double decresingAmount = 0.1;


    // gameover variabelen.
    private boolean isPlaying = false;
    private float gameOverTimer = 0;
    private int gameOverSoundId = -1;
    private static final int GAME_OVER_DURATION = 4;

    public boolean onGameOverScreen = false;
    public boolean onStartScreen = false;

    //mouse vars
    public boolean leftButtonPressed = false;
    public boolean rightButtonPressed = false;
    public boolean middleButtonPressed = false;

    public boolean leftButtonDown = false;
    public boolean rightButtonDown = false;
    public boolean middleButtonDown = false;

    //debug
    public boolean debugModes = false;
    public boolean debugDrawDeviderLines = false;
    public boolean debugDrawElementLines = false;

    public PressProtocolGameScreen() {
        super((int)SCREEN_WORLD_WIDTH, (int)SCREEN_WORLD_HEIGHT);
    }   
    //show functie, runt voordat de window laat zien
    @Override
    public void show() {
        GameApp.addFont("roboto","src/main/resources/fonts/Roboto_SemiBold.ttf", 16);
        GameApp.addFont("roboto32","src/main/resources/fonts/Roboto_SemiBold.ttf", 32);
        GameApp.addFont("roboto64","src/main/resources/fonts/Roboto_SemiBold.ttf", 64);
        GameApp.addFont("roboto128","src/main/resources/fonts/Roboto_SemiBold.ttf", 128);
        GameApp.addFont("roboto12","src/main/resources/fonts/Roboto_SemiBold.ttf", 12);
        GameApp.addTexture("blueButtonUp", "textures/BlauwKnopSpite1.png", Texture.TextureFilter.Nearest);
        GameApp.addTexture("blueButtonDown", "textures/BlauwKnopSpite2.png", Texture.TextureFilter.Nearest);
        GameApp.addTexture("yellowButtonUp", "textures/GeelKnopSpite1.png", Texture.TextureFilter.Nearest);
        GameApp.addTexture("yellowButtonDown", "textures/GeelKnopSpite2.png", Texture.TextureFilter.Nearest);
        GameApp.addTexture("greenButtonUp", "textures/GroenKnopSpite1.png", Texture.TextureFilter.Nearest);
        GameApp.addTexture("greenButtonDown", "textures/GroenKnopSpite2.png", Texture.TextureFilter.Nearest);
        GameApp.addTexture("redButtonUp", "textures/RoodKnopSprite1.png", Texture.TextureFilter.Nearest);
        GameApp.addTexture("redButtonDown", "textures/RoodKnopSprite2.png", Texture.TextureFilter.Nearest);
        GameApp.addTexture("controlRoom1", "textures/ControlRoomSpite1.png", Texture.TextureFilter.Nearest);
        GameApp.addTexture("controlRoom2", "textures/ControlRoomSpite2.png", Texture.TextureFilter.Nearest);
        GameApp.addTexture("controlRoom3", "textures/ControlRoomSpite3.png", Texture.TextureFilter.Nearest);
        GameApp.addTexture("FredGameOver", "textures/FredJumpScare.png", Texture.TextureFilter.Nearest);
        GameApp.addTexture("startScreen", "textures/FredJumpScare.png", Texture.TextureFilter.Nearest);
        GameApp.addSound("gameOverSound", "audio/GameOverSound.mp3");
        onStartScreen = true;
    }

    @Override
    public void render(float delta) { //delta is de frame duur in ms — volgensmij?
        GameApp.setResizable(true);
        super.render(delta);
        GameApp.clearScreen();
        GameApp.startShapeRenderingFilled();
        GameApp.startSpriteRendering();
        
        //update de muis in de mainloop, voor muis Y omdat wereld (0,0) links onder en muis (0,0) links boven, synct deze berekening de muis met wereld alignment
        mouseX = GameApp.getMousePositionInWindowX();
        mouseY = (int)SCREEN_WORLD_HEIGHT - GameApp.getMousePositionInWindowY();

        leftButtonPressed = GameApp.isButtonJustPressed(Input.Buttons.LEFT);
        rightButtonPressed = GameApp.isButtonJustPressed(Input.Buttons.RIGHT);
        middleButtonPressed = GameApp.isButtonJustPressed(Input.Buttons.MIDDLE);

        leftButtonDown = GameApp.isButtonPressed(Input.Buttons.LEFT);
        rightButtonDown = GameApp.isButtonPressed(Input.Buttons.RIGHT);
        middleButtonDown = GameApp.isButtonPressed(Input.Buttons.MIDDLE);

        //wanneer op gameoverscherm laat gameover scherm zien
        if (onGameOverScreen) {
            gameOverTimer -= delta;
            gameOverJumpScare();
        };
        //render startscherm wanneer op startscherm.
        if (onStartScreen) {
            renderStartScreen();
        }

        if (debugModes) {
            debug_and_debugRendering();
        }; if (GameApp.isKeyJustPressed(Input.Keys.NUM_0)) {
            debugModes = !debugModes;
        }

        //als speelt render speel veld
    if (isPlaying) {
        //reynouts code, tel af per delta (timer die afteld)
        remainingTime -= delta;
        drawBackground();
        if (remainingTime <= 0) {
            System.out.println("Time's up!");
            //wanneer timer over is check of goed aantal knoppen ingeklikt
            if(!checkUserInputAmound()) gameOver();
            levelLength -= decresingAmount;
            remainingTime = levelLength;
            if (level < levels.length-1) {
                System.out.println(level);
                level++;
                resetUserAmoundPressed();
            } else {
                win();
            };
        };
        

        //simpele functie met punt(x1,y1,x2,y2) afstand, en dan afstand muis tot elke cirkel — waarbij circel dus de placeholder/klick radius is voor de speler
        int afstandCirkel1 = (int)hypotenuse(mouseX, mouseY, CIRCLE1_X, CIRCLE1_Y);
        int afstandCirkel2 = (int)hypotenuse(mouseX, mouseY, CIRCLE2_X, CIRCLE2_Y);
        int afstandCirkel3 = (int)hypotenuse(mouseX, mouseY, CIRCLE3_X, CIRCLE3_Y);
        int afstandCirkel4 = (int)hypotenuse(mouseX, mouseY, CIRCLE4_X, CIRCLE4_Y);
    
        
        //teken de circkels (knoppen)
        //wanneer de linker muisknop naar beneden en muis op de knop staan — afstand <= radius dan knop druk, pressed runt alleen 1 keer
        if (afstandCirkel1 <= CIRCLE_RADIUS && leftButtonDown) {
            drawButtons("red");
            if(leftButtonPressed) pressButton("red");
        } else if (afstandCirkel2 <= CIRCLE_RADIUS && leftButtonDown) {
            drawButtons("green");
            if(leftButtonPressed) pressButton("green");
        } else if (afstandCirkel3 <= CIRCLE_RADIUS && leftButtonDown) {
            drawButtons("blue");
            if(leftButtonPressed) pressButton("blue");
        } else if (afstandCirkel4 <= CIRCLE_RADIUS && leftButtonDown) {
            drawButtons("yellow");
            if(leftButtonPressed) pressButton("yellow");
        } else {
            drawButtons("");
        };
        
        displayTimeLeft();

        
        showInstrution(level, INSTRUCTION_X, INSTRUCTION_Y);
    };
        GameApp.endSpriteRendering();
        GameApp.endShapeRendering();
    }
    //standaard ingebouwde functie die runt wanneer window dicht, dispose all textures hier, zodat geen memorie leaks.
    @Override
    public void hide() {
        GameApp.disposeFont("roboto32");
        GameApp.disposeFont("roboto64");
        GameApp.disposeFont("roboto128");
        GameApp.disposeFont("roboto");
        GameApp.disposeFont("roboto12");
        GameApp.disposeTexture("blueButtonUp");
        GameApp.disposeTexture("blueButtonDown");
        GameApp.disposeTexture("geeleKnop");
        GameApp.disposeTexture("geeleKnop");
        GameApp.disposeTexture("groeneKnop");
        GameApp.disposeTexture("groeneKnop");
        GameApp.disposeTexture("roodeKnop");
        GameApp.disposeTexture("roodeKnop");
        GameApp.disposeTexture("controlRoom1");
        GameApp.disposeTexture("controlRoom2");
        GameApp.disposeTexture("controlRoom3");
        GameApp.disposeTexture("FredGameOver");
        GameApp.disposeTexture("startScreen");
        GameApp.disposeSound("JumpScare");
    }


    //functie voor afstand tussen 2 punten — combinatie van punt1(x1,y1) en punt2(x2,y2).
    public double hypotenuse (double  x1, double y1, double x2 , double y2) {
        return Math.sqrt(Math.pow((x1-x2), 2) + Math.pow((y1-y2), 2));
    };

    //omdat text links onder begint met tekenen gebruiken we helper functie die de text centrum voor x en y returns..
    public double getTextCentre_X_FromtText(String font, String text, double x) {
        return x - (GameApp.getTextWidth(font, text) / 2d);
    };
    public double getTextCentre_Y_FromtText(String font, String text, double y) {
        return y - GameApp.getTextHeight(font, text) / 2d;
    };

    //code die checkt of je level hebt gehaald
    private boolean checkUserInputAmound() {
        //check eerst of we totaal keer ingedrukt gebruiken, als dat true is doen we met && meteen kijken of speler goed aantal heeft ingedrukt. geen totaal ingedrukt, dan check if aantal individuele knoppen goed is.
        AmoundPressed required = levels[level].UserAmoundOfButtonPressed;
        System.out.println(AmoundPressed.yellowGotPressedAmoundOfTimes);
        //check if the required is < 0 (so like -1) and return false if the putton is pressed (not checks are thse)
        if (required.redTimesHasToBePressed < 0 && AmoundPressed.redGotPressedAmoundOfTimes > 0)return false;
        if (required.blueTimesHasToBePressed < 0 && AmoundPressed.blueGotPressedAmoundOfTimes > 0)return false;
        if (required.greenTimesHasToBePressed < 0 && AmoundPressed.greenGotPressedAmoundOfTimes > 0)return false;
        if (required.yellowTimesHasToBePressed < 0 && AmoundPressed.yellowGotPressedAmoundOfTimes > 0)return false;
        if (required.ignoreTotal) return true;
        if (required.useTotal && required.totalTimesHasToBePressed() == AmoundPressed.totalPresses()) {
            return true;
        } else if (AmoundPressed.redGotPressedAmoundOfTimes == required.redTimesHasToBePressed && AmoundPressed.greenGotPressedAmoundOfTimes == required.greenTimesHasToBePressed && AmoundPressed.blueGotPressedAmoundOfTimes == required.blueTimesHasToBePressed && AmoundPressed.yellowGotPressedAmoundOfTimes == required.yellowTimesHasToBePressed) {
            return true;
        } 
        return false;
    };

   
    public void resetUserAmoundPressed() {
        AmoundPressed.redGotPressedAmoundOfTimes = 0;
        AmoundPressed.greenGotPressedAmoundOfTimes = 0;
        AmoundPressed.blueGotPressedAmoundOfTimes = 0;
        AmoundPressed.yellowGotPressedAmoundOfTimes = 0;
    };

    //code teld aantal keer knop ingedrukt is (voor simpelere if statements);
    public void pressButton(String button) {
        if (button.equals("red")) {
            AmoundPressed.redGotPressedAmoundOfTimes++;
        }; if (button.equals("green")) {
            AmoundPressed.greenGotPressedAmoundOfTimes++;
        }; if (button.equals("blue")) {
            AmoundPressed.blueGotPressedAmoundOfTimes++;
        }; if (button.equals("yellow")) {
            AmoundPressed.yellowGotPressedAmoundOfTimes++;
        };
    }
    public void drawButtons(String buttonDown) {
        if (!buttonDown.equals("red")) {
            GameApp.drawTextureCentered("redButtonUp", CIRCLE1_X, CIRCLE1_Y, CIRCLE_DIAMETER, CIRCLE_DIAMETER);
        } else {
            GameApp.drawTextureCentered("redButtonDown", CIRCLE1_X, CIRCLE1_Y, CIRCLE_DIAMETER, CIRCLE_DIAMETER);
        }; 
        if (!buttonDown.equals("green")) {
            GameApp.drawTextureCentered("greenButtonUp", CIRCLE2_X, CIRCLE2_Y, CIRCLE_DIAMETER, CIRCLE_DIAMETER);
        } else {
            GameApp.drawTextureCentered("greenButtonDown", CIRCLE2_X, CIRCLE2_Y, CIRCLE_DIAMETER, CIRCLE_DIAMETER);
        }; 
        if (!buttonDown.equals("blue")) {
            GameApp.drawTextureCentered("blueButtonUp", CIRCLE3_X, CIRCLE3_Y, CIRCLE_DIAMETER, CIRCLE_DIAMETER);
        } else {
            GameApp.drawTextureCentered("blueButtonDown", CIRCLE3_X, CIRCLE3_Y, CIRCLE_DIAMETER, CIRCLE_DIAMETER);
        }; 
        if (!buttonDown.equals("yellow")) {
            GameApp.drawTextureCentered("yellowButtonUp", CIRCLE4_X, CIRCLE4_Y, CIRCLE_DIAMETER, CIRCLE_DIAMETER);
        } else {
            GameApp.drawTextureCentered("yellowButtonDown", CIRCLE4_X, CIRCLE4_Y, CIRCLE_DIAMETER, CIRCLE_DIAMETER);
        };
        if (buttonDown.equals("debug")) {
            GameApp.drawCircle(CIRCLE1_X, CIRCLE1_Y, CIRCLE_RADIUS, "gray-200");
            GameApp.drawCircle(CIRCLE2_X, CIRCLE2_Y, CIRCLE_RADIUS, "gray-200");
            GameApp.drawCircle(CIRCLE3_X, CIRCLE3_Y, CIRCLE_RADIUS, "gray-200");
            GameApp.drawCircle(CIRCLE4_X, CIRCLE4_Y, CIRCLE_RADIUS, "gray-200");
        };
    };
    //teken de achtergrond.
    public void drawBackground() {
        if (remainingTime/levelLength >= 0.5) {
            GameApp.drawTexture("controlRoom1", 0, 0, SCREEN_WORLD_WIDTH, SCREEN_WORLD_HEIGHT);
        } else if (remainingTime/levelLength >= 0.25) {
            GameApp.drawTexture("controlRoom2", 0, 0, SCREEN_WORLD_WIDTH, SCREEN_WORLD_HEIGHT);
        } else if (remainingTime/levelLength >= 0) {
            GameApp.drawTexture("controlRoom3", 0, 0, SCREEN_WORLD_WIDTH, SCREEN_WORLD_HEIGHT);
        } else {
            GameApp.drawTexture("controlRoom1", 0, 0, SCREEN_WORLD_WIDTH, SCREEN_WORLD_HEIGHT);
        };
    };

    //laat de instructie zien (reynout).
    public void showInstrution(int level, int x, int y){
        GameApp.drawTextCentered(
            "roboto128",
            levels[level].prompt,
            x,
            y,
            levels[level].instructionColor
        );
    }

    //laat zien hoe veel tijd over is
    public void displayTimeLeft() {
        String timeLeft = "Time left: " + (int) Math.ceil(remainingTime); //(Math.ceil(remainingTime * 100.0) / 100.0);// 
        GameApp.drawTextCentered(
            "roboto64",
            timeLeft,
            TIME_LEFT_TEXT_X,
            TIME_LEFT_TEXT_Y,
            "white"
        );
        //voor uitbreiding hier kan iets men een tijd animatie?
    }



    //game over functie, logish
    //code van (reynout), fred jumpscare.
    private void gameOver() {
        //skip de functie als je nog niet speelt
        if (!isPlaying) return;

        //stop met spelen
        isPlaying = false;
        onGameOverScreen = true;
        //de lengte van het game over scherm; elk GameOver heef een ID met dat ID kun je GameOver stopen.
        gameOverTimer = GAME_OVER_DURATION;
        gameOverSoundId = (int)GameApp.playSound("gameOverSound");
    };
    //deze functie runt de mainLoop elke keer totdat de tijd van gameoverscreen 0 is dan gaat terug naar main screen.
    private void gameOverJumpScare() {
        GameApp.drawTexture(
            "FredGameOver",
            0,
            0,
            SCREEN_WORLD_WIDTH,
            SCREEN_WORLD_HEIGHT
        );
        if ((gameOverTimer <= 0 && gameOverSoundId != -1) || rightButtonPressed) {
            GameApp.stopSound(gameOverSoundId);
            gameOverSoundId = -1;
            remainingTime = GAME_START_LEVEL_LENGTH;
            onGameOverScreen = false;
            onStartScreen = true;
        }
    };

    //win scherm, in praktijk is het niet bedoelt om dit te halen
    public void win() {
        System.out.println("win");
    }
    //function that makes you start (reynout)
    public void start() {
        onStartScreen = false;
        isPlaying = true;
        level = 0;
        levelLength = GAME_START_LEVEL_LENGTH;
        remainingTime = GAME_START_LEVEL_LENGTH;
        resetUserAmoundPressed();
    }
    //render start screen (reynout)
    public void renderStartScreen() {
        GameApp.drawTexture("controlRoom1", 0, 0, SCREEN_WORLD_WIDTH, SCREEN_WORLD_HEIGHT);
        GameApp.drawTextureCentered("redButtonUp", START_CIRCLE_X, START_CIRCLE_Y, CIRCLE_DIAMETER, CIRCLE_DIAMETER);
        GameApp.drawTextCentered("roboto128", "PRESS PROTOCOL", MAIN_TITLE_X, MAIN_TITLE_Y, Color.WHITE);
        GameApp.drawTextCentered("roboto64", "Druk op de RODE KNOP om te starten", START_MESSAGE_X, START_MESSAGE_Y, Color.WHITE);
        if (leftButtonDown && (int)hypotenuse(mouseX, mouseY, START_CIRCLE_X, START_CIRCLE_Y) <= CIRCLE_RADIUS) {
            start();
        }
    }


    public void debug_and_debugRendering() {
        if (GameApp.isKeyJustPressed(Input.Keys.NUM_1)) {
            debugDrawDeviderLines = !debugDrawDeviderLines;
        }
        if (GameApp.isKeyJustPressed(Input.Keys.NUM_2)) {
            debugDrawElementLines = !debugDrawElementLines;
        }
        if (debugDrawDeviderLines) {
            GameApp.drawLine(SIXTH_WIDTH, 0, SIXTH_WIDTH, SCREEN_WORLD_HEIGHT);
            GameApp.drawLine(FIFTH_WIDTH, 0, FIFTH_WIDTH, SCREEN_WORLD_HEIGHT);
            GameApp.drawLine(QUARTER_WIDTH, 0, QUARTER_WIDTH, SCREEN_WORLD_HEIGHT);
            GameApp.drawLine(THIRD_WIDTH, 0, THIRD_WIDTH, SCREEN_WORLD_HEIGHT);
            GameApp.drawLine(TWO_FIFTH_WIDTH, 0, TWO_FIFTH_WIDTH, SCREEN_WORLD_HEIGHT);
            GameApp.drawLine(HALF_WIDTH, 0, HALF_WIDTH, SCREEN_WORLD_HEIGHT);
            GameApp.drawLine(THREE_FIFTH_WIDTH, 0, THREE_FIFTH_WIDTH, SCREEN_WORLD_HEIGHT);
            GameApp.drawLine(TWO_THIRDS_WIDTH, 0, TWO_THIRDS_WIDTH, SCREEN_WORLD_HEIGHT);
            GameApp.drawLine(THREE_QUARTER_WIDTH, 0, THREE_QUARTER_WIDTH, SCREEN_WORLD_HEIGHT);
            GameApp.drawLine(FOUR_FIFTH_WIDTH, 0, FOUR_FIFTH_WIDTH, SCREEN_WORLD_HEIGHT);
            GameApp.drawLine(FIVE_SIXT_WIDTH, 0, FIVE_SIXT_WIDTH, SCREEN_WORLD_HEIGHT);
            
            GameApp.drawLine(0, SIXTH_HEIGHT, SCREEN_WORLD_WIDTH, SIXTH_HEIGHT);
            GameApp.drawLine(0, FIFTH_HEIGHT, SCREEN_WORLD_WIDTH, FIFTH_HEIGHT);
            GameApp.drawLine(0, QUARTER_HEIGHT, SCREEN_WORLD_WIDTH, QUARTER_HEIGHT);
            GameApp.drawLine(0, THIRD_HEIGHT, SCREEN_WORLD_WIDTH, THIRD_HEIGHT);
            GameApp.drawLine(0, TWO_FIFTH_HEIGHT, SCREEN_WORLD_WIDTH, TWO_FIFTH_HEIGHT);
            GameApp.drawLine(0, HALF_HEIGHT, SCREEN_WORLD_WIDTH, HALF_HEIGHT);
            GameApp.drawLine(0, THREE_FIFTH_HEIGHT, SCREEN_WORLD_WIDTH, THREE_FIFTH_HEIGHT);
            GameApp.drawLine(0, TWO_THIRDS_HEIGHT, SCREEN_WORLD_WIDTH, TWO_THIRDS_HEIGHT);
            GameApp.drawLine(0, THREE_QUARTER_HEIGHT, SCREEN_WORLD_WIDTH, THREE_QUARTER_HEIGHT);
            GameApp.drawLine(0, FOUR_FIFTH_HEIGHT, SCREEN_WORLD_WIDTH, FOUR_FIFTH_HEIGHT);
            GameApp.drawLine(0, FIVE_SIXT_HEIGHT, SCREEN_WORLD_WIDTH, FIVE_SIXT_HEIGHT);
        };
        if (debugDrawElementLines) {
            GameApp.drawLine(CIRCLE1_X, 0, CIRCLE1_X, SCREEN_WORLD_HEIGHT);
            GameApp.drawLine(CIRCLE2_X, 0, CIRCLE2_X, SCREEN_WORLD_HEIGHT);
            GameApp.drawLine(CIRCLE3_X, 0, CIRCLE3_X, SCREEN_WORLD_HEIGHT);
            GameApp.drawLine(CIRCLE4_X, 0, CIRCLE4_X, SCREEN_WORLD_HEIGHT);
            GameApp.drawLine(START_CIRCLE_X, 0, START_CIRCLE_X, SCREEN_WORLD_HEIGHT);
            GameApp.drawLine(MAIN_TITLE_X, 0, MAIN_TITLE_X, SCREEN_WORLD_HEIGHT);
            GameApp.drawLine(START_MESSAGE_X, 0, START_MESSAGE_X, SCREEN_WORLD_HEIGHT);
            GameApp.drawLine(INSTRUCTION_X, 0, INSTRUCTION_X, SCREEN_WORLD_HEIGHT);

            GameApp.drawLine(0, CIRCLE1_Y, SCREEN_WORLD_WIDTH, CIRCLE1_Y);
            GameApp.drawLine(0, CIRCLE2_Y, SCREEN_WORLD_WIDTH, CIRCLE2_Y);
            GameApp.drawLine(0, CIRCLE3_Y, SCREEN_WORLD_WIDTH, CIRCLE3_Y);
            GameApp.drawLine(0, CIRCLE4_Y, SCREEN_WORLD_WIDTH, CIRCLE4_Y);
            GameApp.drawLine(0, START_CIRCLE_Y, SCREEN_WORLD_WIDTH, START_CIRCLE_Y);
            GameApp.drawLine(0, MAIN_TITLE_Y, SCREEN_WORLD_WIDTH, MAIN_TITLE_Y);
            GameApp.drawLine(0, START_MESSAGE_Y, SCREEN_WORLD_WIDTH, START_MESSAGE_Y);
            GameApp.drawLine(0, INSTRUCTION_Y, SCREEN_WORLD_WIDTH, INSTRUCTION_Y);
        }
    };

}


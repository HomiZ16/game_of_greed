import java.util.Random;

public class Typewriter {
    private static final int DEFAULT_SPEED = 25;
    private static final Random random = new Random();
    private static boolean effectsEnabled = true;
    
    public enum Speed {
        FAST(10),
        NORMAL(25),
        SLOW(50),
        DRAMATIC(100);
        
        private final int delay;
        
        Speed(int delay) {
            this.delay = delay;
        }
        
        public int getDelay() {
            return delay;
        }
    }
    
    public enum Style {
        NORMAL,
        DRAMATIC,
        TELEGRAPH,
        SMOOTH
    }
    
    // Print methods
    public static void print(String text) {
        print(text, Speed.NORMAL, Style.NORMAL);
    }
    
    public static void print(String text, Speed speed) {
        print(text, speed, Style.NORMAL);
    }
    
    public static void print(String text, Speed speed, Style style) {
        if (!effectsEnabled) {
            System.out.println(text);
            return;
        }
        
        int baseDelay = speed.getDelay();
        
        for (char c : text.toCharArray()) {
            System.out.print(c);
            
            int actualDelay = baseDelay;
            
            // Apply style effects
            switch (style) {
                case DRAMATIC:
                    if (random.nextInt(10) == 0) {
                        actualDelay = baseDelay * 3;
                    } else if (c == '.' || c == '!' || c == '?') {
                        actualDelay = baseDelay * 5;
                    }
                    break;
                    
                case TELEGRAPH:
                    if (c == ' ' || c == ',') {
                        actualDelay = baseDelay / 2;
                    } else if (c == '.' || c == '!' || c == '?') {
                        actualDelay = baseDelay * 3;
                    }
                    break;
                    
                case SMOOTH:
                    actualDelay = baseDelay;
                    break;
                    
                default:
                    actualDelay = baseDelay + random.nextInt(10) - 5;
                    if (actualDelay < 5) actualDelay = 5;
                    break;
            }
            
            sleep(actualDelay);
        }
        System.out.println();
    }
    
    // Type methods (prints without newline)
    public static void type(String text) {
        type(text, Speed.NORMAL, Style.NORMAL);
    }
    
    public static void type(String text, Speed speed) {  // ADDED THIS METHOD
        type(text, speed, Style.NORMAL);
    }
    
    public static void type(String text, Speed speed, Style style) {
        if (!effectsEnabled) {
            System.out.print(text);
            return;
        }
        
        int baseDelay = speed.getDelay();
        
        for (char c : text.toCharArray()) {
            System.out.print(c);
            
            int actualDelay = baseDelay;
            
            // Apply style effects
            switch (style) {
                case DRAMATIC:
                    if (random.nextInt(10) == 0) {
                        actualDelay = baseDelay * 3;
                    }
                    break;
                    
                case TELEGRAPH:
                    if (c == ' ' || c == ',') {
                        actualDelay = baseDelay / 2;
                    }
                    break;
                    
                default:
                    actualDelay = baseDelay + random.nextInt(10) - 5;
                    if (actualDelay < 5) actualDelay = 5;
                    break;
            }
            
            sleep(actualDelay);
        }
    }
    
    // Utility methods
    public static void pause(int milliseconds) {
        sleep(milliseconds);
    }
    
    public static void dramaticPause() {
        pause(800);
    }
    
    public static void mediumPause() {
        pause(400);
    }
    
    public static void shortPause() {
        pause(200);
    }
    
    public static void setEffectsEnabled(boolean enabled) {
        effectsEnabled = enabled;
    }
    
    public static boolean isEffectsEnabled() {
        return effectsEnabled;
    }
    
    public static void clearScreen() {
        try {
            if (System.getProperty("os.name").contains("Windows")) {
                new ProcessBuilder("cmd", "/c", "cls").inheritIO().start().waitFor();
            } else {
                System.out.print("\033[H\033[2J");
                System.out.flush();
            }
        } catch (Exception e) {
            // Fallback
            for (int i = 0; i < 50; i++) {
                System.out.println();
            }
        }
    }
    
    public static void printSeparator(String character, int length) {
        for (int i = 0; i < length; i++) {
            System.out.print(character);
            sleep(5);
        }
        System.out.println();
    }
    
    public static void loadingDots(int count, int delay) {
        for (int i = 0; i < count; i++) {
            System.out.print(".");
            pause(delay);
        }
        System.out.println();
    }
    
    private static void sleep(int milliseconds) {
        try {
            Thread.sleep(milliseconds);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
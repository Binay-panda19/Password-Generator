import java.util.Scanner;

public class Main {

    public static final Scanner keyboard = new Scanner(System.in);

    public static void main(String[] args) {
        if (args.length > 0 && args[0].equals("gui")) {
            PasswordGeneratorUI.main(args);
        } else {
            Generator generator = new Generator(keyboard);
            generator.mainLoop();
            keyboard.close();
        }
    }
}

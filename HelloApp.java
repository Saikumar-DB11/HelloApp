/**
 * @author [Saikumar R]
 * @version 1.0
 */
public class HelloApp {
    public static void main(String[] args) {
        if (args.length > 0) {
            String name = args[0]; // The first argument is at index 0
            System.out.println("Hello, " + name + "!");
        } else {
            System.out.println("No name provided as a command line argument.");
        }
    }
}

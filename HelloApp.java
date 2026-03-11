/**
 * @author [Saikumar R]
 * @version 1.0
 */
public class HelloApp {
    public static void main(String[] args) {
        StringBuilder nameBuilder = new StringBuilder();
        for (int i=0;i<args.length;i++){
            nameBuilder.append(args[i]);
            if(i<args.length-1){
                nameBuilder.append(", ");
            }
        }
        String name = nameBuilder.toString();
        else{
            name = "World";
        }
        System.out.println("Hello, " + name + "!");
    }
}
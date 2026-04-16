package HelloApp;
public class UC7{

    public static void main(String[] args) {

        String result;

        if (args.length == 0) {
            result = "World";
        } else {
            result = String.join(", ", args);
        }

        System.out.println("Hello, " + result + "!");
    }
}
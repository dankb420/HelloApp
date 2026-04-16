package HelloApp;
public class UC5 {
    public static void main(String[] args) {
        String name = "World";
        StringBuilder nameBuilder = new StringBuilder();
        if(args.length ==0){
            nameBuilder.append(name);
        }else{for (int i = 0; i < args.length; i++) {
            nameBuilder.append(args[i]+" ");}
        System.out.println("Hello, " + nameBuilder.toString() + "!");}}}
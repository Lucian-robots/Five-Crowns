import java.util.ArrayList;
public class test {
    public static void main(String[]agrs) {
        ArrayList<String> blank = new ArrayList<>();
        blank.add("Hello");
        blank.add("Greetings");
        blank.add("Welcome");
        blank.add(0, "asd");
        System.out.println(blank);
        blank.add(blank.indexOf("Hello"), "No");
        System.out.println(blank);
        blank.add(blank.indexOf("Greetings")+1, "Greetings +1");
        System.out.println(blank);
        
    }
}

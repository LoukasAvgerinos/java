import java.util.*;

public class StringUpper {
    public static void main(String[] args) {
        
        // αρχικοποίηση λίστας με πεζά
        String[] names = {"loukas", "olga", "nikos", "maria", "giannis"};
        

        String[] upperNames = new String[names.length];

        int i = 0;

        for (i = 0; i < names.length; i++) {
            
            /*String txt = names[i];
            System.out.printf("\nΝέα Λίστα με θέση: " + i + " %s", txt.toUpperCase());*/

            upperNames[i] = names[i].toUpperCase();
        }

        System.out.println(Arrays.toString(upperNames));

    }
}

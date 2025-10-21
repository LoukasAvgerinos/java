import java.util.Arrays;


// Ταξινόμηση αριθμών με βάση την bubble sort
public class SortNumber {
    public static void main(String[] args) {
        // Δοσμένος πίνακας 10 ακεραίων
        int[] anArray = {10, 54, 65, 87, 3, 22, 90, 120, 14, 99};

        System.out.println("\nΠίνακας ΠΡΙΝ την ταξινόμηση: " + Arrays.toString(anArray));

        // σε αυτόν τον βρόχο ελέγχω τις διελεύσεις n-1 του πίνακα βάση των στοιχείων του
        for (int i = 0; i < anArray.length; i++) {

            // σε αυτό το loop for κάνουμε τις συγκρίσεις των στοιχείων του πίνακα
            for (int j = 0; j < anArray.length - 1 - i; j++) {

                // Κάνουμε την σύγκριση στα στοιχεία που κάνουμε διέλευση στον πίνακα
                if (anArray[j] > anArray[j + 1]) {
                    int x = anArray[j];
                    anArray[j] = anArray[j + 1];
                    anArray[j + 1] = x;
                }

            }
        }
        System.out.println("\nΠίνακας META την ταξινόμηση: " + Arrays.toString(anArray));
    }
}

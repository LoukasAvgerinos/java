import java.util.*;

public class SeekNumber { //κλάση που ξεκινάει η συνάρτηση για την δυαδική αναζήτηση
	
	public static int binarySearch(int[] arr, int target) {
		// δείκτης για την αρχή του πίνακα
		int left = 0;

		// δείκτης για το τέλος του πίνακα με θέσεις πίνακας.lenght - 1
		int right = arr.length - 1;

		// ξεκινάμε την αναζήτηση
		while (left <= right) {

			// βρήκαμε την μεσαία θέση
			int mid = (left + right)/2; 

			//case 1: βρήκαμε τον αριθμό	
			if (arr[mid] == target) {
				return mid;
			}

			// case 2: ο αριθμός που ψάχνω είναι μικρότερος, ψάχνω στο αριστερό μισό του πίνακα
			else if (arr[mid] > target) {

				// μετακινώ το right δεξιά
				right = mid - 1;	
			}


			//case 3: ο αριθμός που ψάχνω είανι μεγαλύτερος, ψάχνω στο δεξί μισό του πίνακα
			else {

				// Μετακινώ το left δεξία
				left = mid + 1; 
			}

		} // κλείσιμο while

		return -1; // εδώ σημαίνει ότι ο αριθμός δεν βρέθηκε

	} // κλείσιμο binarySearch

	public static void main(String[] args) {
		
		// Δημιουργία του πίνακα
		int[] array = {1, 32, 77, 1029, 65, 99, 3, 53, 78 };

		// Εκτύπωση του δοσμένου πίνακα
		System.out.println("Αρχικός πίνακας: " + Arrays.toString(array));

		Scanner scanner = new Scanner(System.in);

		// Ζητάμε από τον χρήστη να δώσει ακέραιο και τον διαβάζει το πρόγραμμα
		System.out.println("Χρήστη δώσε έναν ακέραιο από τον πίνακα: ");

		int target = scanner.nextInt();

		

		// Ταξινόμηση του πίνακα
		// η δυαδική αναζήτηση συμβαίνει μόνο σε ταξινομημένο πίνακα
		Arrays.sort(array);

		// Εκτύπωση ταξινομημένου πίνακα
		System.out.println("Ταξινομημένος πίνακας: " + Arrays.toString(array));

		// Καλούμε την συνάρτηση binary search
		int result = binarySearch(array, target);

		// παίρνουμε τα αποτελέσματα
		if (result != -1) {
			System.out.println("Βρέθηκε ο " + target + " στην θέση " + result);
		}
		else {
			System.out.println("Δεν βρέθηκε ο αριθμός " + target + " στον πίνακα.");
		}

		// κλείνουμε την scanner 
		scanner.close();
	}
}

import java.util.HashSet;

public class DuplicateOptimized {
    public static void main(String[] args) {

        int arr[] = {101, 205, 301, 205, 405, 101, 501};

        HashSet<Integer> set = new HashSet<>();

        HashSet<Integer> duplicates = new HashSet<>();

        System.out.print("Duplicate IDs: ");

        for (int i = 0; i < arr.length; i++) {

            if (!set.add(arr[i])) {

                if (duplicates.add(arr[i])) {
                    System.out.print(arr[i] + " ");
                }
            }
        }
    }
}

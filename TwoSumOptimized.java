
import java.util.HashSet;

public class TwoSumOptimized {
    public static void main(String[] args) {

        int arr[] = {10, 20, 35, 40, 50, 60};

        int target = 90;

        HashSet<Integer> set = new HashSet<>();

        for (int i = 0; i < arr.length; i++) {

            int complement = target - arr[i];

            if (set.contains(complement)) {

                System.out.println(complement + " + " + arr[i] + " = " + target);
                return;
            }

            set.add(arr[i]);
        }

        System.out.println("Pair not found");
    }
}

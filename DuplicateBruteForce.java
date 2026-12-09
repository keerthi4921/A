
public class DuplicateBruteForce {
    public static void main(String[] args) {

        int arr[] = {101, 205, 301, 205, 405, 101, 501};

        System.out.print("Duplicate IDs: ");

        for (int i = 0; i < arr.length; i++) {

            boolean duplicate = false;

            for (int j = i + 1; j < arr.length; j++) {

                if (arr[i] == arr[j]) {
                    duplicate = true;
                    break;
                }
            }

            if (duplicate) {
                boolean alreadyPrinted = false;

                for (int k = 0; k < i; k++) {
                    if (arr[k] == arr[i]) {
                        alreadyPrinted = true;
                        break;
                    }
                }

                if (!alreadyPrinted) {
                    System.out.print(arr[i] + " ");
                }
            }
        }
    }
}

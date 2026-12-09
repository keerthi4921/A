
public class SecondHighestBruteForce {
    public static void main(String[] args) {

        int arr[] = {45000, 65000, 35000, 90000, 65000, 80000};

        int n = arr.length;

        for (int i = 0; i < n - 1; i++) {

            for (int j = 0; j < n - 1 - i; j++) {

                if (arr[j] > arr[j + 1]) {

                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }

        int highest = arr[n - 1];

        for (int i = n - 2; i >= 0; i--) {

            if (arr[i] != highest) {

                System.out.println("Second Highest Salary: " + arr[i]);
                return;
            }
        }

        System.out.println("Second highest salary does not exist");
    }
}

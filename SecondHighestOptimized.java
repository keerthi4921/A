
public class SecondHighestOptimized {
    public static void main(String[] args) {

        int arr[] = {45000, 65000, 35000, 90000, 65000, 80000};

        int first = Integer.MIN_VALUE;
        int second = Integer.MIN_VALUE;

        for (int i = 0; i < arr.length; i++) {

            if (arr[i] > first) {

                second = first;
                first = arr[i];

            } else if (arr[i] > second && arr[i] != first) {

                second = arr[i];
            }
        }

        if (second == Integer.MIN_VALUE) {
            System.out.println("Second highest salary does not exist");
        } else {
            System.out.println("Second Highest Salary: " + second);
        }
    }
}

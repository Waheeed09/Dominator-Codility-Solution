  import java.util.Scanner;

public class Dominator {

    // -------- Non-Recursive --------
    public static int solutionNonRecursive(int[] A) {
    int size = 0;
    int candidate = -1;

    for (int i = 0; i < A.length; i++) {
        if (size == 0) {
            candidate = A[i];
            size = 1;
        } else {
            if (A[i] == candidate)
                size++;
            else
                size--;
        }
    }

    int count = 0;
    int index = -1;

    for (int i = 0; i < A.length; i++) {
        if (A[i] == candidate) {
            count++;
            index = i;
        }
    }

    if (count > A.length / 2)
        return index;

    return -1;
}
    // -------- Recursive --------
    public static int solutionRecursive(int[] A) {
        if (A.length == 0) return -1;

        int candidate = findCandidate(A, 0, A.length - 1);

        int count = 0;
        int index = -1;

        for (int i = 0; i < A.length; i++) {
            if (A[i] == candidate) {
                count++;
                index = i;
            }
        }

        if (count > A.length / 2)
            return index;

        return -1;
    }

    private static int findCandidate(int[] A, int left, int right) {
        if (left == right)
            return A[left];

        int mid = (left + right) / 2;

        int leftCandidate = findCandidate(A, left, mid);
        int rightCandidate = findCandidate(A, mid + 1, right);

        if (leftCandidate == rightCandidate)
            return leftCandidate;

        int leftCount = count(A, leftCandidate, left, right);
        int rightCount = count(A, rightCandidate, left, right);

        return (leftCount > rightCount) ? leftCandidate : rightCandidate;
    }

    private static int count(int[] A, int val, int left, int right) {
        int c = 0;
        for (int i = left; i <= right; i++) {
            if (A[i] == val) c++;
        }
        return c;
    }

    // -------- MAIN --------
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter the size of the array: ");
        int n = input.nextInt();
        int[] A = new int[n];

        System.out.println("Enter the elements of the array:");
        for (int i = 0; i < n; i++) {
            A[i] = input.nextInt();
        }

        int result1 = solutionNonRecursive(A);
        int result2 = solutionRecursive(A);

        System.out.println("Non-Recursive Result Index: " + result1);
        System.out.println("Recursive Result Index: " + result2);

        input.close();
    }
}
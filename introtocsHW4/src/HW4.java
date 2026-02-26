// daniel rosman , 211765565

import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Random;
import java.util.Scanner;


public class HW4 {
    /**
     * Main method for testing the implemented functions.
     */
    public static void main(String[] args) {

        System.out.println("---------------Q1---------------------");
        char[] arr1 = {'z', 'm', 'Z', 'W', 'L', 'K', 'E', 'E', '1'};
        char[] arr2 = {'w', 'w', 't', 't', 'p', 'm', 'l', 'k', 'X', 'H', '@', '8', '+'};
        char c1 = 'E';
        char c2 = 'h';

        System.out.println(interpolationSearch(arr1, c1)); // Output: The amount of unsuccessful equalization's I've made is 6
        System.out.println(interpolationSearch(arr2, c2)); // Output: -1

        System.out.println("---------------Q2---------------------");
        int[] arr3 = {21, 4, 19, 7, 13, 25, 15, 10, 24};
        int[] arr4 = {24, 10, 15, 25, 13, 7, 19, 4, 21};
        int[] arr5 = {-15, -5, -2, 1, 3, 7, 15, 48, 97};
        int[] arr6 = {25, 24, 21, 19, 15, 13, 10, 7, 4};

        System.out.println(insertionSort(arr3));
        System.out.println(insertionSort(arr4));
        System.out.println(insertionSort(arr5));
        System.out.println(insertionSort(arr6));

        System.out.println("---------------Q3---------------------");
        char[] arr7 = {'u', 'd', 's', 'g', 'm', 'y', 'o', 'j', 'x'};
        char[] arr8 = {'Y', 'K', 'P', 'Z', 'N', 'H', 'T', 'E', 'V'};
        char[] arr9 = {'y', 'x', 'u', 's', 'o', 'm', 'j', 'g', 'd'};

        System.out.println(bubbleSort(arr7));
        System.out.println(bubbleSort(arr8));
        System.out.println(bubbleSort(arr9));

        System.out.println("---------------Q4---------------------");
        int[] arr10 = {21, 4, 19, 7, 13, 25, 15, 10, 24};
        int[] arr11 = {24, 10, 15, 25, 13, 7, 19, 4, 21};
        int[] arr12 = {-15, -5, -2, 1, 3, 7, 15, 48, 97};
        int[] arr13 = {25, 24, 21, 19, 15, 13, 10, 7, 4};

        System.out.println(bubbleSortReverse(arr10));
        System.out.println(bubbleSortReverse(arr11));
        System.out.println(bubbleSortReverse(arr12));
        System.out.println(bubbleSortReverse(arr13));

        System.out.println("---------------Q5---------------------");
        char[] arr14 = {'u', 'd', 's', 'g', 'm', 'y', 'o', 'j', 'x'};

        System.out.println("Before sort:");
        printArray(arr14);
        System.out.println("After sort:");
        mergeSort(arr14);

        System.out.println("---------------Q6---------------------");
        playSortingChallenge();

    }
    /**
     * This method implements the Number Sorting Challenge game with the functions mentioned below
     *
     */
    public static void playSortingChallenge() {
        System.out.println("Welcome to Number Sorting Challenge!");
        int selection = selectDifficulty();
        int[] currentArr = getNumbersForDifficulty(selection);
        System.out.print("Current array: ");
        printArray(currentArr);
        int startMoves = getMoves(currentArr);
        System.out.println("Moves Remaining: " + startMoves);
        for (int i = startMoves; i >0; i--) {
            swapGame(currentArr);
            System.out.println("Moves Remaining: " + getMoves(currentArr));
            System.out.print("Current array: ");
            printArray(currentArr);
        }
        if(isSorted(currentArr)){
            System.out.println("Congratulations! You sorted the numbers in descending order!");
        }else {
            System.out.println("Out of moves! Game over");
        }

    }
    /**
     * This method calculates the average number of moves required to sort an array using insertion sort and reverse bubble sort.
     *
     * @param arr The integer array to be sorted.
     * @return    The average number of moves required to sort the array.
     */
    public static int getMoves(int[] arr) {
        int[] copy1 = Arrays.copyOf(arr, arr.length);
        int[] copy2 = Arrays.copyOf(arr, arr.length);
        int numOfMoves1 = insertionSort(copy1);
        int numOfMoves2 = bubbleSortReverse(copy2);
        return (numOfMoves1 + numOfMoves2) / 2;
    }
    /**
     * This method allows the user to select a difficulty level.
     *
     * @return The selected difficulty level.
     */
    public static int selectDifficulty() {
        Scanner scanner = new Scanner(System.in);
        int selection = 0;
        do {
            System.out.println("Select Difficulty: ");
            System.out.println("1.Easy");
            System.out.println("2.Medium");
            System.out.println("3.Hard");
            System.out.print("Enter your choice:");
            selection = scanner.nextInt();
            if (selection < 1 || selection > 3) {
                System.out.println("Invalid selection try again!");
            }
        } while (selection < 1 || selection > 3);
        return selection;
    }
    /**
     * This method generates a random integer within the specified range.
     *
     * @param min The minimum value of the range (inclusive).
     * @param max The maximum value of the range (inclusive).
     * @return    A random integer within the specified range.
     */
    public static int generateRandomNumber(int min, int max) {
        Random random = new Random();
        return random.nextInt((max - min) + 1) + min;
    }
    /**
     * This method generates an array of random numbers based on the specified difficulty level.
     *
     * @param number The difficulty level.
     * @return       An array of random numbers.
     */
    public static int[] getNumbersForDifficulty(int number) {
        int[] arr = new int[0];
        switch (number) {
            case 1:
                arr = new int[]{generateRandomNumber(1, 10), generateRandomNumber(1, 10), generateRandomNumber(1, 10), generateRandomNumber(1, 10), generateRandomNumber(1, 10)};
                break;
            case 2:
                arr = new int[]{generateRandomNumber(1, 15), generateRandomNumber(1, 15), generateRandomNumber(1, 15), generateRandomNumber(1, 15), generateRandomNumber(1, 15), generateRandomNumber(1, 15)};
                break;
            case 3:
                arr = new int[]{generateRandomNumber(1, 20), generateRandomNumber(1, 20), generateRandomNumber(1, 20), generateRandomNumber(1, 20), generateRandomNumber(1, 20), generateRandomNumber(1, 20), generateRandomNumber(1, 20)};
        }
        return arr;
    }
    /**
     * This method checks if an integer array is sorted in non-decreasing order.
     *
     * @param arr The integer array to be checked for sortedness.
     * @return    True if the array is sorted, false otherwise.
     */
    public static boolean isSorted(int[] arr) {
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] > arr[i - 1]) {
                return false;
            }
        }
        return true;
    }
    /**
     * This method checks if a move to swap two adjacent numbers is valid.
     *
     * @param arr     The integer array.
     * @param index1  The index of the first number.
     * @param index2  The index of the second number.
     * @return        True if the move is valid, false otherwise.
     */
    public static boolean isValidMove(int[] arr, int index1, int index2) {
        int temp = index1 - index2;
        return (Math.abs(temp) == 1) && (index1 >= 0 && index1 <= arr.length) && (index2 >= 0 && index2 <= arr.length);
    }
    /**
     * This method allows the user to swap two adjacent numbers in an array.
     *
     * @param arr The integer array in which adjacent numbers can be swapped.
     */
    public static void swapGame(int[] arr) {
        Scanner scanner = new Scanner(System.in);
        int j;
        int i;
        do {
            System.out.println("Enter indexes of two adjacent numbers to swap:");
            i = scanner.nextInt();
            j = scanner.nextInt();
            if (!isValidMove(arr, i, j)) {
                System.out.println("Invalid move. Please enter valid indexes!");
            }
        } while (!isValidMove(arr, i, j));
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;

    }
    /**
     * This method performs the merge sort algorithm on a character array.
     *
     * @param arr The character array to be sorted.
     */
    public static void mergeSort(char[] arr) {
        int n = arr.length;
        for (int currentSize = 1; currentSize <= n - 1; currentSize = 2 * currentSize) {
            for (int leftStart = 0; leftStart < n - 1; leftStart += 2 * currentSize) {
                int mid = Math.min(leftStart + currentSize - 1, n - 1);
                int rightEnd = Math.min(leftStart + 2 * currentSize - 1, n - 1);
                merge(arr, leftStart, mid, rightEnd);
            }
        }
        printArray(arr);
    }
    /**
     * This method merges two subarrays of a character array into one sorted subarray.
     *
     * @param arr     The character array to be merged.
     * @param left    Index of the left subarray.
     * @param middle  Index of the middle element.
     * @param right   Index of the right subarray.
     */
    public static void merge(char[] arr, int left, int middle, int right) {
        int n1 = middle - left + 1;
        int n2 = right - middle;

        int[] L = new int[n1];
        int[] R = new int[n2];

        for (int i = 0; i < n1; ++i) {
            L[i] = arr[left + i];
        }
        for (int j = 0; j < n2; ++j) {
            R[j] = arr[middle + 1 + j];
        }

        int i = 0, j = 0;
        int k = left;
        while (i < n1 && j < n2) {
            if (L[i] >= R[j]) {
                arr[k] = (char) L[i];
                i++;
            } else {
                arr[k] = (char) R[j];
                j++;
            }
            k++;
        }

        while (i < n1) {
            arr[k] = (char) L[i];
            i++;
            k++;
        }

        while (j < n2) {
            arr[k] = (char) R[j];
            j++;
            k++;
        }
    }

    /**
     * This method performs reverse bubble sort on an integer array.
     *
     * @param arr The integer array to be sorted in reverse order.
     * @return    The number of swaps made during the sorting process.
     */
    public static int bubbleSortReverse(int[] arr) {
        int swaps = 0;
        for (int numOfBbl = 0; numOfBbl < arr.length - 1; numOfBbl++) {
            for (int bbl = 0; bbl < arr.length - 1; bbl++) {
                if (arr[bbl] < arr[bbl + 1]) {
                    swap(arr, bbl, bbl + 1);
                    swaps++;
                }
            }
        }
        return swaps;
    }

    /**
     * This method swaps two elements in an integer array.
     *
     * @param arr The integer array.
     * @param i   Index of the first element to be swapped.
     * @param j   Index of the second element to be swapped.
     */
    public static void swap(int[] arr, int i, int j) {
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }

    /**
     * This method performs bubble sort on a character array using a helper method with recursion.
     *
     * @param arr The character array to be sorted.
     * @return    The number of swaps made during the sorting process.
     */
    public static int bubbleSort(char[] arr) {
        return bubbleSortRecursion(arr, arr.length);
    }

    /**
     * This method implements the bubble sort algorithm recursively on a character array.
     *
     * @param arr The character array to be sorted.
     * @param n   The size of the array.
     * @return    The number of swaps made during the sorting process.
     */
    public static int bubbleSortRecursion(char[] arr, int n) {
        if (n == 1) {
            return 0;
        }

        int swaps = 0;
        for (int i = 0; i < n - 1; i++) {
            if (arr[i] > arr[i + 1]) {
                char temp = arr[i];
                arr[i] = arr[i + 1];
                arr[i + 1] = temp;
                swaps++;
            }
        }
        swaps += bubbleSortRecursion(arr, n - 1);
        return swaps;
    }


    /**
     * This method performs insertion sort on array of integers
     *
     * @param arr the unsorted array of integers
     * @return the number of times which moved index from one place to other in the array
     */
    public static int insertionSort(int[] arr) {
        int length = arr.length;
        int movements = 0;

        for (int i = 1; i < length; i++) {
            int val = arr[i];
            int j = i - 1;

            while (j >= 0 && arr[j] < val) {
                arr[j + 1] = arr[j];
                j = j - 1;
                movements++;
            }
            arr[j + 1] = val;
        }
        return movements;
    }

    /**
     * This method performs interpolation search to find the index of a character in a sorted array (maximum to minimum) of characters.
     *
     * @param arr    the sorted array of characters
     * @param target the character to be searched
     * @return the index of the character if found, or -1 if not found
     */
    public static int interpolationSearch(char[] arr, char target) {
        int low = 0;
        int high = arr.length - 1;

        while (low <= high && target <= arr[low] && target >= arr[high]) {
            if (low == high) {
                if (arr[low] == target)
                    return low;
                return -1;
            }

            int pos = low + (((arr[low] - arr[high]) != 0) ?
                    (high - low) * (target - arr[high]) / (arr[low] - arr[high]) :
                    (high - low) / 2);

            if (arr[pos] == target)
                return pos;

            if (arr[pos] < target)
                high = pos - 1;
            else
                low = pos + 1;
        }
        return -1;
    }

    /**
     * This method prints the elements of an integer array.
     *
     * @param arr The integer array to be printed.
     */
    public static void printArray(int[] arr) {
        for (int num : arr) {
            System.out.print(num + " ");
        }
        System.out.println();
    }

    /**
     * This method prints the elements of a character array.
     *
     * @param arr The character array to be printed.
     */
    public static void printArray(char[] arr) {
        for (char c : arr) {
            System.out.print(c + " ");
        }
        System.out.println();
    }
}

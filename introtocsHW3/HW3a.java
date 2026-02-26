// daniel rosman , 211765565
/*
 * Be sure to submit your work in a folder called introtocsHW3
 *
 * Some words about submission:
 * Code that does not compile will receive a grade of 0.
 * Code must rigorously follow style guidelines. (15 points)
 * Code must work without bugs exactly as described in the API and assignment instructions(50 points).
 *
 * We use software to detect cheating.
 * Copying from anywhere, online or otherwise, using ChatGPT or similar
 * software, or in any way collaborating with another student is cheating and
 * will earn the student a grade of 0.
 *
 * Questions regarding this assignment should be addressed in the moodle forum.
 * Questions about this assignment sent in mail would not be responded
 *
 */
package introtocsHW3;

import java.util.Arrays;

/**
 * This class includes a set of recursive functions
 * Important note: I remind you that good coding practice should avoid code redundancy, you should have nearly all methods at 5-10 lines or fewer.
 * If you need to write longer methods, you should break them up into multiple smaller methods.
 *
 * @author Yael Veksler
 */
public class HW3a {

    ///////Insert your code here. //////////////

    /**
     * Main method for testing the implemented functions.
     */

    public static void main(String[] args) {
        //---------------Q1---------------------
        int[] arr = {3, 32, 12, 4, 8};
        System.out.println("Max value in array: " + findMax(arr)); // Max value in array: 32

        //---------------Q2---------------------
        String str1 = "abba";
        String str2 = "t6r6t";
        String str3 = "hello";
        System.out.println("Is \"" + str1 + "\" a palindrome? " + isPalindrome(str1)); // Is "abba" a palindrome? true
        System.out.println("Is \"" + str2 + "\" a palindrome? " + isPalindrome(str2)); // Is "t6r6t" a palindrome? true
        System.out.println("Is \"" + str3 + "\" a palindrome? " + isPalindrome(str3)); // Is "hello" a palindrome? false

        //---------------Q3---------------------
        String text = "This is a test string";
        String word = "test";
        System.out.println("Word found: " + searchWord(text, word)); // Word found: true

        //---------------Q4---------------------
        String str = "Hello world";
        System.out.println("Even index letters: " + getEvenIndexLetters(str)); // Even index letters: Hlowrd

        //---------------Q5---------------------
        int n1 = 2, m1 = 8;
        System.out.println("Is " + m1 + " a power of " + n1 + "? " + isPower(n1, m1)); // Is 8 a power of 2? true

        int n2 = 3, m2 = 6;
        System.out.println("Is " + m2 + " a power of " + n2 + "? " + isPower(n2, m2)); // Is 6 a power of 3? false

        //---------------Q6---------------------
        int[][] matrix = {{1, 2, 3}, {4, 5, 6}, {7, 8, 9}};
        int[][] matrix2 = {{1, 0, 2, -1}, {3, 0, 0, 5}, {2, 1, 4, -3}, {1, 0, 5, 0}};

        System.out.println("Determinant of the matrix is : " + determinant(matrix2)); // Determinant of the matrix is : 30

        //---------------Q7---------------------
        int[] arr1 = {3, 8, 15, 97, 6};
        int sum1 = 9;
        System.out.println("Subset with sum " + sum1 + " exists: " + subsetSum(arr1, sum1)); // Subset with sum 9 exists: true

        int[] arr2 = {4, 5, 87, 2, 12, 3};
        int sum2 = 13;
        System.out.println("Subset with sum " + sum2 + " exists: " + subsetSum(arr2, sum2)); // Subset with sum 13 exists: false

        //---------------Q8---------------------
        int n = 10;
        System.out.println("Tribonacci element at index " + n + ": " + tribonacciElement(n)); // Tribonacci element at index 10: 81

        //---------------Q9---------------------
        int[] result = tribonacciSequence(n); //n=10
        System.out.println("Tribonacci sequence for n=" + n + ": " + Arrays.toString(result)); //Tribonacci sequence for n=10: [0, 0, 1, 1, 2, 4, 7, 13, 24, 44]

        //---------------Q10--------------------
        int num = 60;
        int count = primeFactors(num); // Prime factors of 60 are: 2, 2, 3, 5
        System.out.println("\nNumber of prime factors: " + count); // Number of prime factors: 4

    }
    /**
     * This method prints the prime factors of a given number and returns the count of distinct prime factors.
     * It calls the recursive helper method 'primeFactorsRecursive' with the input 'num' and a starting divisor of 2.
     * @param num the number for which prime factors are to be found
     * @return the count of distinct prime factors of the input number
     */
    public static int primeFactors(int num) {
        return primeFactorsRecursive(num, 2);
    }
    /**
     * This method is a recursive helper function for finding the prime factors of a given number.
     * It prints the prime factors and returns the count of distinct prime factors.
     * @param num the number for which prime factors are to be found
     * @param divisor the current divisor being used to find prime factors
     * @return the count of distinct prime factors of the input number
     */
    public static int primeFactorsRecursive(int num, int divisor) {
        if (num == 1) {
            return 0;
        }
        if (num % divisor == 0) {
            System.out.print(divisor + " ");
            return 1 + primeFactorsRecursive(num / divisor, divisor);
        } else {
            return primeFactorsRecursive(num, divisor + 1);
        }
    }

    /**
     * This method generates the Tribonacci sequence up to the nth element using recursion.
     * @param n the number of elements in the Tribonacci sequence to generate
     * @return an array containing the Tribonacci sequence up to the nth element
     */
    public static int[] tribonacciSequence(int n) {
        if (n <= 0) {
            return new int[0];
        }
        int[] sequence = new int[n];
        tribonacciRecursive(sequence, n);
        return sequence;
    }
    /**
     * This method is a recursive helper function for generating the Tribonacci sequence.
     * @param sequence an array to store the Tribonacci sequence
     * @param n the number of elements in the Tribonacci sequence to generate
     */
    public static void tribonacciRecursive(int[] sequence, int n) {
        if (n == 1) {
            sequence[0] = 0;
        } else if (n == 2 || n == 3) {
            sequence[n - 1] = 1;
        } else {
            tribonacciRecursive(sequence, n - 1);
            sequence[n - 1] = sequence[n - 2] + sequence[n - 3] + sequence[n - 4];
        }
    }

    /**
     * This method calculates the nth element of the Tribonacci sequence using recursion.
     * It calls the recursive helper method 'tribonacciElementCheck' with the input 'n'.
     * @param n the index of the Tribonacci element to be calculated
     * @return the nth element of the Tribonacci sequence
     */
    public static int tribonacciElement(int n) {
        return tribonacciElementCheck(n);
    }

    /**
     * This method is a recursive helper function for calculating the nth element of the Tribonacci sequence.
     * @param n the index of the Tribonacci element to be calculated
     * @return the nth element of the Tribonacci sequence
     */
    public static int tribonacciElementCheck(int n) {
        if (n == 0 || n == 1) {
            return 0;
        } else if (n == 2) {
            return 1;
        } else {
            return tribonacciElement(n - 1) + tribonacciElement(n - 2) + tribonacciElement(n - 3);
        }
    }

    /**
     * This method checks if there exists a subset of the given array such that the sum of its elements equals the given target sum.
     * It calls the recursive helper method 'subsetSumRecursive' with the array 'arr' and the target sum 'sum'.
     * @param arr the input array of integers
     * @param sum the target sum
     * @return true if there exists a subset whose elements sum up to the target sum, false otherwise
     */
    public static boolean subsetSum(int[] arr, int sum) {
        return subsetSumRecursive(arr, sum);
    }

    /**
     * This method is a recursive helper function for checking if there exists a subset of the given array
     * such that the sum of its elements equals the given target sum.
     * @param arr the input array of integers
     * @param sum the target sum
     * @return true if there exists a subset whose elements sum up to the target sum, false otherwise
     */

    public static boolean subsetSumRecursive(int[] arr, int sum) {
        return subsetSumHelper(arr, arr.length - 1, sum);
    }

    /**
     * This method is a private recursive helper function for checking if there exists a subset of the given array
     * such that the sum of its elements equals the given target sum.
     * @param arr          the input array of integers
     * @param currentIndex the index of the current element being considered
     * @param remainingSum the remaining sum to be achieved
     * @return true if there exists a subset whose elements sum up to the target sum, false otherwise
     */

    public static boolean subsetSumHelper(int[] arr, int currentIndex, int remainingSum) {
        if (remainingSum == 0) {
            return true;
        }
        if (currentIndex < 0 || remainingSum < 0) {
            return false; // Subset not found
        }
        boolean include = subsetSumHelper(arr, currentIndex - 1, remainingSum - arr[currentIndex]);
        boolean exclude = subsetSumHelper(arr, currentIndex - 1, remainingSum);
        return include || exclude;
    }

    /**
     * This method calculates the determinant of a square matrix using recursion.
     * It calls the recursive helper method 'determinantRecursive' with the input matrix.
     * @param matrix the square matrix for which the determinant is to be calculated
     * @return the determinant of the input matrix
     */

    public static int determinant(int[][] matrix) {
        return determinantRecursive(matrix);
    }

    /**
     * This method is a recursive helper function for calculating the determinant of a square matrix.
     * @param matrix the square matrix for which the determinant is to be calculated
     * @return the determinant of the input matrix
     */
    public static int determinantRecursive(int[][] matrix) {
        int n = matrix.length;
        if (n == 1) {
            return matrix[0][0];
        }
        if (n == 2) {
            return matrix[0][0] * matrix[1][1] - matrix[0][1] * matrix[1][0];
        }
        int determinant = 0;
        for (int j = 0; j < n; j++) {
            determinant += (int) (Math.pow(-1, j) * matrix[0][j] * determinantRecursive(getSubMatrix(matrix, 0, j)));
        }
        return determinant;
    }

    /**
     * This method returns a submatrix obtained by removing a specified row and column from the input matrix.
     * @param matrix      the input matrix from which the submatrix is to be obtained
     * @param rowToRemove the index of the row to be removed
     * @param colToRemove the index of the column to be removed
     * @return the submatrix obtained after removing the specified row and column
     */
    public static int[][] getSubMatrix(int[][] matrix, int rowToRemove, int colToRemove) {
        int n = matrix.length;
        int[][] subMatrix = new int[n - 1][n - 1];
        int newRow = 0, newCol = 0;
        for (int i = 0; i < n; i++) {
            if (i == rowToRemove) {
                continue;
            }
            for (int j = 0; j < n; j++) {
                if (j == colToRemove) {
                    continue;
                }
                subMatrix[newRow][newCol++] = matrix[i][j];
            }
            newRow++;
            newCol = 0;
        }
        return subMatrix;
    }

    /**
     * This method checks if 'n' is a power of 'm' using recursion.
     * It calls the recursive helper method 'isPowerRecursive' with 'n' and 'm'.
     * @param n the number to be checked if it's a power of 'm'
     * @param m the base number
     * @return true if 'n' is a power of 'm', false otherwise
     */
    public static boolean isPower(int n, int m) {
        return isPowerRecursive(n, m);
    }

    /**
     * This method is a recursive helper function for checking if 'n' is a power of 'm'.
     * @param n the number to be checked if it's a power of 'm'
     * @param m the base number
     * @return true if 'n' is a power of 'm', false otherwise
     */

    public static boolean isPowerRecursive(int n, int m) {
        if (m == 1) {
            return true;
        }
        if (n == 0 || n == 1) {
            return false;
        }
        if (m % n != 0) {
            return false;
        }
        return isPowerHelp(n, m / n);
    }

    // Help function for recursion
    public static boolean isPowerHelp(int n, int m) {
        if (m == 1) {
            return true;
        }
        if (m % n != 0) {
            return false;
        }
        return isPowerHelp(n, m / n);
    }

    /**
     * This method returns a string containing the characters at even indices of the input string recursively.
     * It takes a string 'str' as input.
     * If the input string is null or has a length less than or equal to 1, it returns the same string.
     * Otherwise, it returns the character at index 0 concatenated with the result of recursively calling itself
     * with a substring starting from index 2 of the input string.
     * This recursion effectively collects characters at even indices of the input string.
     * The recursion continues until the length of the string becomes 1 or less.
     * The resulting string contains characters from even indices of the original string.
     */
    public static String getEvenIndexLetters(String str) {
        return getEvenIndexLettersRecursive(str);
    }

    public static String getEvenIndexLettersRecursive(String str) {
        if (str == null || str.length() <= 1) {
            return str;
        }
        return str.charAt(0) + getEvenIndexLetters(str.substring(2));
    }

    /**
     * This method searches for a word within a text recursively.
     * It takes two strings, 'text' and 'word', as input parameters.
     * If either 'text' or 'word' is null, it returns false.
     * If the length of the 'text' is less than the length of 'word', it returns false.
     * If the 'text' starts with the 'word', it returns true, indicating that the 'word' is found in the 'text'.
     * If the 'text' does not start with the 'word', it recursively calls itself with the substring of 'text'
     * starting from the second character and the same 'word'.
     * The recursion continues until the 'word' is found in the 'text' or until the 'text' is shorter than the 'word'.
     * If the 'word' is not found in the 'text', it returns false.
     */
    public static boolean searchWord(String text, String word) {
        return searchWordRecursive(text, word);
    }

    public static boolean searchWordRecursive(String text, String word) {
        if (text == null || word == null) {
            return false;
        }
        if (text.length() < word.length()) {
            return false;
        }
        if (text.startsWith(word)) {
            return true;
        }
        return searchWord(text.substring(1), word);
    }

    /**
     * This method checks if a given string is a palindrome recursively.
     * It takes a string as input.
     * If the string is empty or has a length of 1, it is considered a palindrome, and the method returns true.
     * It compares the first and last characters of the string.
     * If they are equal, it recursively calls itself with the substring excluding the first and last characters.
     * If the first and last characters are not equal, the method returns false, indicating that the string is not a palindrome.
     * The recursion continues until either the string is empty or has a length of 1, in which case it returns true,
     * or until a mismatch is found, in which case it returns false.
     */
    public static boolean isPalindrome(String str) {
        return isPalindromeRecursive(str);
    }

    public static boolean isPalindromeRecursive(String str) {
        if (str.isEmpty() || str.length() == 1) {
            return true;
        }
        if (str.charAt(0) == str.charAt(str.length() - 1)) {
            return isPalindrome(str.substring(1, str.length() - 1));
        }
        return false;


    }

    /**
     * Finds the maximum element in an integer array using recursion.
     *
     * @param arr The integer array to search for the maximum element.
     * @return    The maximum value in the array.
     */
    public static int findMax(int[] arr) {
        int max=arr[0];
        return findMaxRecursive(arr, 0, max);
    }
    /**
     * Recursively finds the maximum element in an integer array.
     *
     * @param arr   The integer array to search for the maximum element.
     * @param index The current index being processed in the array.
     * @param max   The current maximum value found in the array.
     * @return      The maximum value in the array.
     */
    public static int findMaxRecursive(int[] arr, int index, int max) {
        if (index < arr.length) {
            return findMaxRecursive(arr,index+1,Math.max(max,arr[index]));
        }
        return max;
    }

}

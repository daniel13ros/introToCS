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
 * Copying from anywhere, online or otherwise, using chatGPT or similar
 * software, or in any way collaborating with another student is cheating and
 * will earn the student a grade of 0.
 *
 * Questions regarding this assignment should be addressed in the moodle forum.
 * Questions about this assignment sent in mail would not be responded
 *
 */
package introtocsHW3;

import java.util.*;

/**
 * This class includes a set of Search Algorithms functions
 * Important note: I remind you that good coding practice should avoid code redundancy, you should have nearly all methods at 5-10 lines or fewer.
 * If you need to write longer methods, you should break them up into multiple smaller methods.
 *
 * @author Yael Veksler
 */
public class HW3b {

    ///////Insert your code here. //////////////

    /**
     * Main method for testing the implemented functions.
     */
    public static void main(String[] args) {

        System.out.println("---------------Q1---------------------");
        // Sample car numbers and owners data
        int[] carNumbers = {12345, 65432, 21897, 90876, 76408};
        String[] owners = {"adar", "Erez", "Omer", "sapir", "tamar"};

        // Test the findCarOwner function
        int carNumber = findCarOwner(carNumbers, owners);

        // Display the result
        if (carNumber != -1) {
            System.out.println("Car number of the first owner with a valid name: " + carNumber);
        } else {
            System.out.println("No valid owner name found.");
        } //Output: 21897


        System.out.println("---------------Q2---------------------");
        System.out.println(findSubstring("125637891")); // Output: 789
        System.out.println(findSubstring("123567890127891")); // Output: 56789012
        System.out.println(findSubstring("34512348901234")); // Output: 8901234

        System.out.println("---------------Q3---------------------");
        int[] arr1 = {-15, -5, -2, 1, 3, 7, 15, 48, 97};
        int[] arr2 = {-15, -5, 3, 7, 15, 97, 100};
        int k1 = 15, k2 = 12;
        int stepSize = 3;

        System.out.println("Amount of elements smaller than 15: " + jumpSearch(arr1, k1, stepSize)); // Output: 6
        System.out.println("Amount of elements smaller than 12: " + jumpSearch(arr2, k2, stepSize)); // Output: 4

        System.out.println("---------------Q4---------------------");
        int[] arr3 = {-15, -5, -2, 1, 3, 7, 15, 48, 97};
        int[] arr4 = {-15, -5, 3, 7, 15, 97};
        int num1 = 15;
        int num2 = 12;

        System.out.println(ternarySearch(arr3, num1)); // Output: 6
        System.out.println(ternarySearch(arr4, num2)); // Output: -1

        System.out.println("---------------Q5---------------------");
        char[] arr5 = {'z', 'm', 'Z', 'W', 'L', 'K', 'E','E', '1'};
        char[] arr6 = {'w', 'w', 't', 't', 'p', 'm', 'l', 'k', 'X', 'H', '@', '8', '+'};
        char c1 = 'E';
        char c2 = 'h';

        System.out.println(interpolationSearch(arr5, c1)); // Output: The amount of unsuccessful equalization's I've made is 6
        System.out.println(interpolationSearch(arr6, c2)); // Output: -1




    }
    /**
     * This method performs interpolation search to find the index of a character in a sorted array (maximum to minimum) of characters.
     * @param arr the sorted array of characters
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

            // Estimate the position of target
            int pos = low + (((arr[low] - arr[high]) != 0) ?
                    (high - low) * (target - arr[high]) / (arr[low] - arr[high]) :
                    (high - low) / 2);

            // If target is found
            if (arr[pos] == target)
                return pos;

            // If target is smaller, move to the right half
            if (arr[pos] < target)
                high = pos - 1;
                // If target is larger, move to the left half
            else
                low = pos + 1;
        }
        return -1;
    }

    /**
     * This method performs ternary search to find the index of a given number in a sorted array.
     * @param arr the sorted input array
     * @param num the number to be searched
     * @return the index of the number if found, or -1 if not found
     */
    public static int ternarySearch(int[] arr, int num) {
        int left = 0;
        int right = arr.length - 1;
        while (left <= right) {
            int mid1 = left + (right - left) / 3;
            int mid2 = right - (right - left) / 3;
            if (arr[mid1] == num) {
                return mid1;
            }
            if (arr[mid2] == num) {
                return mid2;
            }
            if (num < arr[mid1]) {
                right = mid1 - 1;
            } else if (num > arr[mid2]) {
                left = mid2 + 1;
            } else {
                left = mid1 + 1;
                right = mid2 - 1;
            }
        }
        return -1;
    }
    /**
     * This method performs jump search to find the number of jumps required to reach or exceed a given value in an array.
     * It calls the recursive helper method 'jumpSearchRecursive' with the array, starting index, target value, and step size.
     * @param arr1 the input array
     * @param k1 the target value
     * @param stepSize the size of each jump
     * @return the number of jumps required to reach or exceed the target value
     */
    public static int jumpSearch(int[] arr1, int k1, int stepSize) {
        return jumpSearchRecursive(arr1, 0, k1, stepSize);
    }
    /**
     * This method is a recursive helper function for performing jump search.
     * It calculates the number of jumps required to reach or exceed the target value.
     * @param arr1 the input array
     * @param index the current index being considered
     * @param k1 the target value
     * @param stepSize the size of each jump
     * @return the number of jumps required to reach or exceed the target value
     */
    public static int jumpSearchRecursive(int[] arr1, int index, int k1, int stepSize) {
        if (arr1[index] + stepSize < k1) {
            return 1 + jumpSearchRecursive(arr1, index + 1, k1, stepSize);
        }
        return 0;
    }
    /**
     * This method finds the longest substring in the input string where consecutive characters have consecutive ASCII values (wraparound is considered).
     * It iterates through the string and calculates the length of the current consecutive substring.
     * If the difference between consecutive characters is 1 or 9 (due to wraparound), it increments the current length.
     * If the current length exceeds the maximum length found so far, it updates the maximum length and the end position of the substring.
     * When the consecutive sequence breaks, it resets the current length.
     * Finally, it returns the longest substring found.
     * @param s the input string
     * @return the longest substring where consecutive characters have consecutive ASCII values
     */
    public static String findSubstring(String s) {
        int maxLength = 0;
        int currentLength = 1;
        int endPosition = 0;
        for (int i = 1; i < s.length(); i++) {
            if (s.charAt(i) - s.charAt(i - 1) == 1 || s.charAt(i - 1) - s.charAt(i) == 9) {
                currentLength++;
                if (currentLength > maxLength) {
                    maxLength = currentLength;
                    endPosition = i;
                }
            } else {
                currentLength = 1;
            }
        }
        int startPosition = endPosition - maxLength + 1;
        return s.substring(startPosition, endPosition + 1);
    }
    /**
     * This method finds the car owner associated with the first car number whose owner's name does not contain any character occurring twice.
     * It iterates through the array of car owners' names and checks if each name satisfies the condition using the 'hasTwiceLetter' method.
     * If a name does not contain any character occurring twice, it returns the corresponding car number.
     * If none of the owners' names satisfy the condition, it returns -1.
     * @param carNumbers an array of car numbers
     * @param owners an array of car owners' names
     * @return the car number associated with the first owner's name that does not contain any character occurring twice, or -1 if none found
     */
    public static int findCarOwner(int[] carNumbers, String[] owners) {
        for (int i = 0; i < owners.length; i++) {
            if (!hasTwiceLetter(owners[i])) {
                return carNumbers[i];
            }
        }
        return -1;
    }
    /**
     * This method checks if a given string has at least one character occurring twice (case-insensitive).
     * It uses a HashSet to keep track of characters encountered while iterating through the string.
     * If a character is already present in the set (after converting it to lowercase), it indicates the character has occurred twice.
     * @param str the input string to be checked
     * @return true if the string has at least one character occurring twice, false otherwise
     */
    public static boolean hasTwiceLetter(String str) {
        Set<Character> set = new HashSet<>();
        for (char ch : str.toCharArray()) {
            if (!set.add(Character.toLowerCase(ch))) {
                return true;
            }
        }
        return false;
    }

}

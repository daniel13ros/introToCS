/*
 * Be sure to submit your work in a folder called introtocsHW2
 *
 * Some words about submission:
 * Code that does not compile will receive a grade of 0.
 * Code must rigorously follow style guidelines. (15 points)
 * Code must work without bugs exactly as described in the API and assignment instructions(50 points).
 *
 * We use software to detect cheating.
 * Copying from anywhere, online or otherwise, using chat GPT or similar
 * software, or in any way collaborating with another student is cheating and
 * will earn the student a grade of 0.
 *
 * Questions regarding this assignment should be addressed in the moodle forum.
 * Questions about this assignment sent in mail would not be responded
 *
 */
package introtocsHW2;


import java.util.Arrays;

/**
 * This class includes a set of functions building on strings, arrays, and 2D arrays
 * Important note: I remind you that good coding practice should avoid code redundancy, you should have nearly all methods at 5 lines or fewer.
 * If you need to write longer methods, you should break them up into multiple smaller methods.
 *
 * @author Alon Kaya
 */

public class HW2b {
    //YOU SHOULD WRITE YOUR CODE BELOW THIS LINE!

    public static String arrayToString(double[] arr) {
        StringBuilder arrString = new StringBuilder();
        for (double v : arr) {
            arrString.append((int) v);
        }
        return arrString.toString();
    }

    public static double[][] multiplyMatrices(double[][] matrix1, double[][] matrix2) {
        int col = matrix1.length;
        int row1 = matrix1[0].length;
        int row2 = matrix2[0].length;

        double[][] matrixMulti = new double[col][row1];
        for (int i = 0; i < col; i++) {
            for (int j = 0; j < row1; j++) {
                for (int k = 0; k < row2; k++) {
                    matrixMulti[i][j] += matrix1[i][k] * matrix2[k][j];
                }
            }
        }
        return matrixMulti;
    }



    public static double vectorMagnitude(double[] vector) {

        double sum = 0;
        for (int i = 0; i < vector.length; i++) {
            sum += vector[i] * vector[i];
        }
        return Math.sqrt(sum);
    }

    public static boolean isVectorsOrthogonal(double[] vector1, double[] vector2) {
        double multi = HW2a.dotProduct(vector1, vector2);
        if (multi == 0) {
            return true;
        } else {
            return false;
        }
    }

    public static boolean checkIfEven(double[] arr) {
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] % 2 != 0) {
                return false;
            }
        }
        return true;
    }

    public static int countRowsWithEvenElements(double[][] arr) {
        int rows = arr.length;
        int col = arr[0].length;
        int sum = 0;
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < col; j++) {
                if (arr[i][j] % 2 != 0) {
                    break;
                }
            }
            sum++;
        }
        return sum;
    }

    public static double[][] addNumberToMatrix(double[][] matrix, double number) {
        double[][] res = new double[matrix.length][matrix[0].length];
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[0].length; j++) {
                res[i][j] = matrix[i][j] + number;
            }
        }
        return res;
    }

    public static String idBikoret(String id) {
        int[] idArray = new int[id.length()];
        int sum = 0, res = 0;
        for (int i = 0; i < id.length(); i++) {
            idArray[i] = Character.getNumericValue(id.charAt(i));
        }
        for (int i = 0; i < idArray.length; i += 2) {
            sum += idArray[i];
        }
        for (int i = 1; i <= idArray.length; i += 2) {
            if (idArray[i] * 2 > 10) {
                res = ((idArray[i] * 2) % 10) + ((idArray[i] * 2) / 10);
                sum += res;
            } else {
                sum += idArray[i] * 2;
            }
        }
        if (sum % 10 != 0) {
            res = (((sum / 10) + 1) * 10) - sum;
        }
        return id + "-" + res;
    }

    public static int[] countCharacters(String id) {
        int[]arr=new int[4];
        int sumNum=0,sumLowerCase=0,sumUpperCase=0,sumOther=0;
        String[]idArr=new String[id.length()];
        for (int i = 0; i < id.length(); i++) {
            idArr[i] = String.valueOf(id.charAt(i));
        }
        for (int i = 0; i < idArr.length; i++) {
            char c=id.charAt(i);
            if(Character.isDigit(c)){
                sumNum++;
            }
            if(Character.isLowerCase(c)){
                sumLowerCase++;
            }
            if(Character.isUpperCase(c)){
                sumUpperCase++;
            }if(!Character.isDigit(c)&&!Character.isLowerCase(c)&&!Character.isUpperCase(c)) {
                sumOther++;
            }
        }
        arr[0]=sumNum;
        arr[1]=sumLowerCase;
        arr[2]=sumUpperCase;
        arr[3]=sumOther;
        return arr;
    }

    public static int[]findString(char[][]charMat, String word){

        int rows=charMat.length;
        int cols=charMat[0].length;

        for (int i = 0; i < rows; i++) {
            StringBuilder rowStr=new StringBuilder();
            for (int j = 0; j < cols; j++) {
                rowStr.append(charMat[i][j]);
            }
            String row=rowStr.toString();
            if(row.contains(word)){
                int rowIndex=i;
                int colIndex=row.indexOf(word);
                return new int[]{0,rowIndex,colIndex};
            }
        }

        for (int j = 0; j < cols; j++) {
            StringBuilder colStr=new StringBuilder();
            for (int i = 0; i < rows; i++) {
                colStr.append(charMat[i][j]);
            }
            String col=colStr.toString();
            if(col.contains(word)){
                int colIndex=j;
                int rowIndex=col.indexOf(word);
                return new int[]{1,rowIndex,colIndex};
            }
        }
        return new int[]{-1,0,0};
    }

    //YOU SHOULD WRITE YOUR CODE ABOVE THIS LINE!

    public static void printMatrix(double[][] matrix) {
        String output = "";
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[0].length; j++) {
                output = output + matrix[i][j] + " ";
            }
        }
        System.out.println(output);
    }

    public static boolean EqualMatrices(double[][] matrix1, double[][] matrix2) {
        // Check if the dimensions of both matrices are the same
        if (matrix1.length != matrix2.length || matrix1[0].length != matrix2[0].length) {
            return false;
        }

        // Iterate through each element and compare
        for (int i = 0; i < matrix1.length; i++) {
            for (int j = 0; j < matrix1[i].length; j++) {
                if (Math.abs(matrix1[i][j] - matrix2[i][j]) > 0.000001) {
                    return false; // Found a pair of elements that are not equal
                }
            }
        }
        return true;
    }

    /**
     * Main method for testing the implemented functions.
     */
    public static void main(String[] args) {

        // Test arrayToString
        double[] arrToString = {1, 2, 3};
        System.out.println(arrayToString(arrToString).equals("123"));

        double[][] matrix1 = {{1, 2}, {3, 4}};
        double[][] matrix2 = {{5, 6}, {7, 8}};
        double[][] expected = {{19, 22}, {43, 50}};
        System.out.println(EqualMatrices(multiplyMatrices(matrix1, matrix2), expected));

        // Test vectorMagnitude
        double[] vectorMag = {3, 4};
        System.out.println(Math.abs(vectorMagnitude(vectorMag) - 5.0) < 0.000001);

        // Test isVectorOrthogonalToMatrix
        double[] orthogonalVector = {1, 2};
        double[] orthogonalMatrix = {2, -1};
        System.out.println(isVectorsOrthogonal(orthogonalVector, orthogonalMatrix));

        // Test countRowsWithEvenElements
        double[] arr = {2, 4, 6};
        System.out.println(checkIfEven(arr));

        // Test countRowsWithEvenElements
        double[][] evenElementMatrix = {{2, 4, 6}, {8, 10, 12}, {14, 16, 18}};
        System.out.println(Math.abs(countRowsWithEvenElements(evenElementMatrix) - 3) < 0.000001);


        // Test addNumberToMatrix
        double[][] matrixToAdd = {{1.0, 2.0, 3.0}, {4.0, 5.0, 6.0}};
        double numberToAddToMatrix = 2.0;
        double[][] resultMatrixAdd = addNumberToMatrix(matrixToAdd, numberToAddToMatrix);
        double[][] expected2 = {{3.0, 4.0, 5.0}, {6.0, 7.0, 8.0}};
        System.out.println(EqualMatrices(resultMatrixAdd, expected2));

        String id = "54370042";
        System.out.println(idBikoret(id).equals("54370042-1"));

        String id2 = "ABC12#777#xyD?EHz!555";
        int[] expected3 = {8, 3, 6, 4};
        System.out.println(Arrays.equals(countCharacters(id2), expected3));

        char[][] charMat = {{'a', 'b', 'c', 'd'}, {'e', 'f', 'g', 'h'}, {'w', 'x', 'y', 'z'}};
        String word = "efg";
        int[] expected4 = {0, 1, 0};
        System.out.println(Arrays.equals(findString(charMat, word), expected4));
    }
}



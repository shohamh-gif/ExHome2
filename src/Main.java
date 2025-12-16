import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
    }

    // תרגיל 1
    public static boolean isNumBiggest(int[] arr, int num) {
        boolean isNumBiggest = false;
        int max = 0;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] > num) {
                isNumBiggest = true;
                break;
            }
        }
        return isNumBiggest;
    }

    // תרגיל 2
    public static int[] twoArrays(int[] arr1, int[] arr2) {
        int[] newArr = new int[arr1.length + arr2.length];
        for (int i = 0; i < arr1.length; i++) {
            newArr[i] = arr1[i];
        }
        int currentIndex = arr1.length;
        for (int i = 0; i < arr2.length; i++) {
            newArr[currentIndex] = arr2[i];
            currentIndex++;
        }
        return newArr;
    }

    // תרגיל 3
    public static int[] arrWithoutDuplication(int[] arr) {
        int count = 0;
        for (int i = 0; i < arr.length; i++) {
            for (int j = i + 1; j < arr.length; j++) {
                if (arr[i] == arr[j]) {
                    count++;
                    break;
                }
            }
        }
        int[] newArr = new int[arr.length - count];
        int countIndex = 1;
        newArr[0] = arr[0];
        for (int i = 1; i < arr.length; i++) {
            for (int j = 0; j < i; j++) {
                if (arr[i] == arr[j] && i != j) {
                    break;
                } else if (arr[i] != arr[j]) {
                    if (j != i - 1) {
                        continue;
                    } else {
                        newArr[countIndex] = arr[i];
                        countIndex++;
                        break;
                    }
                }

            }
        }
        return newArr;
    }

    // תרגיל 4
    public static boolean[] intToBoolean(int[] arr) {
        boolean[] arr1 = new boolean[arr.length];
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] % 2 == 0) {
                arr1[i] = true;
            } else {
                arr1[i] = false;
            }
        }
        return arr1;
    }

    // תרגיל 5
    public static int isArrUpDown(int[] arr) {
        boolean isUpSeries = false;
        int max = arr[0];
        int indexMax = 0;
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] > max) {
                max = arr[i];
                indexMax = i;
            }
        }
        int count1 = 0;
        for (int i = 0; i < indexMax; i++) {
            if (arr[i] < arr[i + 1]) {
                count1++;
            }
        }
        if (count1 == indexMax) {
            isUpSeries = true;
        }
        int count2 = 0;
        for (int i = indexMax; i < arr.length - 1; i++) {
            if (arr[i] > arr[i + 1]) {
                count2++;
            }
        }
        if ((count2 == arr.length - 1 - indexMax) && (isUpSeries == true)) {
            isUpSeries = true;
        } else {
            isUpSeries = false;
        }
        if (isUpSeries == false) {
            indexMax = -1;
        }
        return indexMax;
    }

    // תרגיל 6
    public static int countOfNum(int[] arr, int num) {
        int count = 0;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == num) {
                count++;
            }
        }
        return count;
    }

    // תרגיל 7
    public static void multiplierIndex(int[] arr) {
        int[] newArr = new int[arr.length];
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] % 2 == 0) {
                arr[i] *= 3;
            }
            System.out.println(arr[i]);
        }
    }

    // תרגיל 8
    public static int indexOf(int[] array, int number) {
        int index = -1;
        int sum = 0;
        for (int i = 0; i < array.length; i++) {
            sum += array[i];
            if (sum > number) {
                index = i;
                break;
            }
        }
        return index;
    }

    // תרגיל 9
    public static int[] newArr(int[] arr, int num) {
        int[] newArr = new int[3];
        int index0 = 0;
        int index1 = 0;
        int index2 = 0;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] < num) {
                index0++;
            } else if (arr[i] == num) {
                index1++;
            } else {
                index2++;
            }
        }
        newArr[0] = index0;
        newArr[1] = index1;
        newArr[2] = index2;
        return newArr;
    }

    // תרגיל 10
    public static boolean isTheSameStartAndEnd(String str1, String str2) {
        boolean isTheSameStart = false;
        if ((str1.charAt(0) == str2.charAt(0)) &&
                str1.charAt(str1.length() - 1) == str2.charAt(str2.length() - 1)) {
            isTheSameStart = true;
        }
        return isTheSameStart;
    }

    // תרגיל 11
    public static int countOfChar(String[] arr, char ch) {
        int count = 0;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i].contains(ch + "")) {
                for (int j = 0; j < arr[i].length(); j++) {
                    if ((arr[i].charAt(j)) == ch) {
                        count++;
                    }
                }
            }
        }
        return count;
    }

    // תרגיל 12
    public static int countOfContain(String[] arr, String target) {
        int count = 0;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i].contains(target)) {
                count++;
            }
        }
        return count;
    }

    // תרגיל 13
    public static String reverseString(String str) {
        String newStr = "";
        for (int i = str.length() - 1; i >= 0; i--) {
            newStr += str.charAt(i);
        }
        return newStr;
    }

    // תרגיל 14
    public static String combinationStrings(String str1, String str2) {
        String combination = "";
        int maxLength = str1.length();
        if (str2.length() > str1.length()) {
            maxLength = str2.length();
        }
        for (int i = 0; i < maxLength; i++) {
            if (i < str1.length()) {
                combination += str1.charAt(i);
            }
            if (i < str2.length()) {
                combination += str2.charAt(i);
            }
        }
        return combination;
    }

    // תרגיל 15
    public static void printNumbersBiggerThanAvg() {
        Scanner scanner = new Scanner(System.in);
        int[] arr = new int[10];
        int sum = 0;
        for (int i = 0; i < 10; i++) {
            int num = scanner.nextInt();
            arr[i] = num;
            sum += num;
        }
        double avg = sum / 10;
        for (int i = 0; i < 10; i++) {
            if (arr[i] > avg) {
                System.out.println(arr[i]);
            }
        }
    }

    // תרגיל 16
    public static char twoChar(String str) {
        for (int i = 1; i < str.length(); i++) {
            for (int j = 0; j < i; j++) {
                if ((str.charAt(j) == str.charAt(i))) {
                    return str.charAt(i);
                }
            }
        }
        return '-';
    }

    // תרגיל 17
    public static String[] replaceAToC(String[] arr) {
        String[] newArr = new String[arr.length];
        for (int i = 0; i < arr.length; i++) {
            newArr[i] = arr[i].replace('a', 'c');
        }
        return newArr;
    }

    // תרגיל 18
    public static int theShortestStr(String[] arr) {
        int indexMin = arr[0].length();
        int min = 0;
        for (int i = 1; i < arr.length; i++) {
            if (arr[i].length() < indexMin) {
                min = i;
            }
        }
        return min;
    }

    // תרגיל 19
    public static String stringWithALotOfThisChar(String str1, String str2, char ch) {
        int count1 = 0;
        int count2 = 0;
        for (int i = 0; i < str1.length(); i++) {
            if (str1.charAt(i) == ch) {
                count1++;
            }
        }
        for (int i = 0; i < str2.length(); i++) {
            if (str2.charAt(i) == ch) {
                count2++;
            }
        }
        if (count1 > count2) {
            return str1;
        } else if (count2 > count1) {
            return str2;
        } else {
            return str1 + str2;
        }

    }

    // תרגיל 20
    public static char theCharThatAppearsTheLeast(String str) {
        char minChar = str.charAt(0);
        int minCount = str.length();
        for (int i = 0; i < str.length(); i++) {
            int count = 0;
            for (int j = 0; j < str.length(); j++) {
                if (str.charAt(i) == str.charAt(j)) {
                    count++;
                }
            }
            if (count < minCount) {
                minCount = count;
                minChar = str.charAt(i);
            }
        }
        return minChar;
    }

    // תרגיל 21
    public static boolean isStrongPassword(String str) {
        String numberString = "1234567890";
        String specialChars = "&!$%";
        int specialCount = 0;
        int numberCount = 0;
        if (str.length() < 9) {
            return false;
        }
        for (int i = 0; i < str.length(); i++) {
            for (int j = 0; j < specialChars.length(); j++) {
                if (str.charAt(i) == specialChars.charAt(j)) {
                    specialCount++;
                    break;
                }
            }
        }
        if (specialCount != 1) {
            return false;
        }
        for (int i = 0; i < str.length(); i++) {
            for (int j = 0; j < numberString.length(); j++) {
                if (str.charAt(i) == numberString.charAt(j)) {
                    numberCount++;
                    break;
                }
            }
        }
        if (numberCount != 2) {
            return false;
        }
        return true;
    }
}
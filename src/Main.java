import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Scanner;

public class Main {
    //    Bai 1:   Xóa Nguyên Âm Trong Chuỗi
//    Mô tả: Viết một hàm để xóa tất cả các nguyên âm (a, e, i, o, u) trong một chuỗi ký tự. Hàm sẽ nhận
//    vào một chuỗi và trả về chuỗi đó sau khi đã xóa tất cả các nguyên âm.
//    Yêu cầu:
//    Hàm sẽ nhận vào một chuỗi và trả về chuỗi đó sau khi đã xóa tất cả các nguyên âm.
//    Không sử dụng các hàm có sẵn để xóa ký tự.
    public static void removeVowels() {
        java.util.Scanner scanner = new java.util.Scanner(System.in);

        System.out.println("Exercise 1: removeVowels ");
        System.out.println("Enter a string: ");
        String input = scanner.nextLine();

        String vowels = "aeiouAEIOU";
        String[] array_input = input.split("");
        String result= "";

        for (String s : array_input) {
            if (!vowels.contains(s)) result = result.concat(s);
        }

        System.out.println("Final string: " + result);
    }

    //    Bai 2: Tìm Giá Trị Lớn Thứ Hai Trong Mảng
//    Mô tả: Viết một hàm để tìm giá trị lớn thứ hai trong một mảng số nguyên. Hàm sẽ nhận vào một
//    mảng số nguyên và trả về giá trị lớn thứ hai trong mảng.
//    Yêu cầu:
//    Hàm sẽ nhận vào một mảng số nguyên và trả về giá trị lớn thứ hai trong mảng.
//    Nếu mảng có ít hơn hai phần tử, trả về một giá trị đặc biệt (ví dụ: Integer.MIN_VALUE).
    public static void findSecondLargest() {
        System.out.println("Exercise 2: findSecondLargest");
        java.util.Scanner scanner = new java.util.Scanner(System.in);

        System.out.print("Enter the number of elements in the array:");
        int n = scanner.nextInt();
        System.out.println("Enter elements of the array:");
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = scanner.nextInt();
        }
        int max= arr[0];
        int secondMax = 0;

        for (int i = 0; i < arr.length; i++) {
            if(max < arr[i]){
                secondMax = max;
                max = arr[i];
            }else if (arr[i] > secondMax && arr[i] != max) {
                secondMax = arr[i];
            }
        }

        System.out.println("The Second Largest Number Is: " + secondMax);

    }

    //    Bai 3:   Tính Tổng Các Số Chẵn
//    Mô tả: Viết một hàm tính tổng các số chẵn từ 0 đến một số nguyên dương n cho trước.
//    Yêu cầu:
//    Hàm nhận vào một số nguyên dương n.
//    Trả về tổng của tất cả các số chẵn từ 0 đến n.
    public static void sumEvenNumbers() {
        System.out.print("Exercise 3: sumEvenNumbers");
        java.util.Scanner scanner = new java.util.Scanner(System.in);

        System.out.print("Enter the number of elements in the array:");
        int n = scanner.nextInt();
        System.out.println("Enter elements of the array:");
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = scanner.nextInt();
        }
        int sum= 0;

        for (int i = 0; i < arr.length; i++) {
            if(arr[i] % 2 == 0){
                sum = sum + arr[i];
            }
        }

        System.out.println("Sum Even Numbers Is: " + sum);
    }

    //    Bai 4: Đếm số từ trong một chuỗi
//    Mô tả: Viết một hàm đếm số từ trong một chuỗi.
//    Yêu cầu:
//    Hàm nhận vào một chuỗi.
//    Trả về số từ trong chuỗi.
    public static void countNumberOfWords() {
        System.out.println("Exercise 4: countNumberOfWords ");
        java.util.Scanner scanner = new java.util.Scanner(System.in);

        System.out.println("Enter a string: ");
        String input = scanner.nextLine();
        String[] array_input = input.split("");
        var count = 0;
        for (String s : array_input) {
            count++;
        }

        System.out.println("Number of characters: " + count);
    }

    //    Bai 5: In Chữ Cái Đầu Của Mỗi Từ
//    Mô tả: Viết một hàm in ra chữ cái đầu tiên của mỗi từ trong một chuỗi.
//    Yêu cầu:
//    Hàm nhận vào một chuỗi.
//    Trả về chuỗi chứa các chữ cái đầu của mỗi từ
    public static void printFirstLetter() {
        System.out.println("Exercise 5: printFirstLetter ");
        java.util.Scanner scanner = new java.util.Scanner(System.in);

        System.out.println("Enter a string: ");
        String input = scanner.nextLine();
        String[] array_input = input.split("");
        System.out.println("First letter of characters is: " + array_input[0]);

    }

    //    Bai 6: Viết một chương trình Java tính thuế thu nhập cá nhân dựa trên mức thu nhập hàng năm của
//    một người. Chương trình sẽ yêu cầu người dùng nhập thu nhập hàng năm và sau đó tính thuế dựa
//    trên các mức thuế sau:
//            1.Thu nhập từ 0 đến 5 triệu đồng: 5%
//            2.Thu nhập từ 5 triệu đến 10 triệu đồng: 10%
//            3.Thu nhập từ 10 triệu đến 18 triệu đồng: 15%
//            4.Thu nhập từ 18 triệu đến 32 triệu đồng: 20%
//            5.Thu nhập từ 32 triệu đến 52 triệu đồng: 25%
//            6.Thu nhập từ 52 triệu đến 80 triệu đồng: 30%
//            7.Thu nhập trên 80 triệu đồng: 35%
    public static void calculatePersonalIncomeTax() {
        System.out.println("Exercise 6: calculatePersonalIncomeTax ");
        java.util.Scanner scanner = new java.util.Scanner(System.in);

        System.out.println("Enter your income: ");
        double input = scanner.nextDouble();
        if(input < 0) {
            System.out.println("Invalid Input");
        }

        double[] thresholds = {5, 10, 18, 32, 52, 80};
        double[] taxRates = {5, 10, 15, 20, 25, 30, 35};
        double taxRate = 0;
        int index = 0;
        while (index < thresholds.length && input > thresholds[index]) {
            index++;
        }
        taxRate = taxRates[index];
        double tax = input * (taxRate/100);

        System.out.println("Tax is: "+ tax);
    }

    //    Bai 7: Kiểm Tra Chuỗi Đối Xứng
//    Mô tả: Viết một hàm kiểm tra xem một chuỗi có phải là chuỗi đối xứng (palindrome) không.
//    Yêu cầu:
//    Hàm nhận vào một chuỗi.
//    Trả về true nếu chuỗi là đối xứng, false nếu không.
    public static boolean checkPalindrome(String input) {
//        System.out.println("Exercise 7: checkPalindrome ");
//        java.util.Scanner scanner = new java.util.Scanner(System.in);
//
//        System.out.print("Enter a string: ");
//        String input = scanner.nextLine();

        int left = 0;
        int right = input.length() - 1;
        boolean isPalindrome = true;

        while (left < right) {
            if (input.charAt(left) != input.charAt(right)) {
                isPalindrome = false;
                break;
            }
            left++;
            right--;
        }

        System.out.println("Is Palindrome: " + isPalindrome);
        return isPalindrome;
    }

    //    Bai 8: Xóa Ký Tự Lặp Lại Trong Chuỗi
//    Mô tả: Viết một hàm xóa các ký tự lặp lại trong chuỗi, chỉ giữ lại ký tự xuất hiện đầu tiên của mỗi
//    loại.
//    Yêu cầu:
//    Hàm nhận vào một chuỗi và trả về chuỗi mới không chứa ký tự lặp lại.
    public static void deleteRepeatCharacters() {
        System.out.println("Exercise 8: deleteRepeatCharacters ");
        java.util.Scanner scanner = new java.util.Scanner(System.in);

        System.out.println("Enter a string: ");
        String input = scanner.nextLine();
        String[] array_input = input.split("");
        String result = "";
        for (int i = 0; i < array_input.length; i++) {
            if(!result.contains(array_input[i])){
                result = result.concat(array_input[i]);
            }
        }
        System.out.println("The deleted repeat characters string is: " + result);
    }

    //    Bai 9: Two Sum II - Input Array Is Sorted
//    Mô tả: Cho một mảng đã được sắp xếp tăng dần và một số nguyên target, hãy tìm hai số trong
//    mảng có tổng bằng target và trả về chỉ số (index) của chúng (bắt đầu từ 1).
//    Ví dụ:
//    Input: numbers = [2,7,11,15], target = 9
//    Output: [1,2]
    public static void twoSumSorted() {
        java.util.Scanner scanner = new java.util.Scanner(System.in);

        System.out.print("Enter the number of elements in the array:");
        int n = scanner.nextInt();

        int[] numbers = new int[n];
        System.out.println("Enter sorted array elements:");
        for (int i = 0; i < n; i++) {
            numbers[i] = scanner.nextInt();
        }

        System.out.print("Enter target: ");
        int target = scanner.nextInt();

        int left = 0;
        int right = n - 1;

        while (left < right) {
            int sum = numbers[left] + numbers[right];

            if (sum == target) {
                System.out.println("Result: " + (left + 1) + "," + (right + 1));
                return;
            } else if (sum < target) {
                left++;
            } else {
                right--;
            }
            System.out.println("Could not find the numbers");
        }
    }


    //    Bai 10: Longest Palindromic Substring
//    Mô tả: Tìm chuỗi con đối xứng (palindromic substring) dài nhất trong một chuỗi cho trước.
//    Ví dụ:
//    Input: "babad"
//    Output: "bab" (hoặc "aba"
//            , vì cả hai đều là chuỗi con đối xứng dài nhất)
    public static void findLongestPalindromicSubstring() {
        System.out.println("Exercise 7: checkPalindrome ");
        java.util.Scanner scanner = new java.util.Scanner(System.in);

        System.out.print("Enter a string: ");
        String input = scanner.nextLine();

        if (input.length() == 0) {
            System.out.println("No Palindromic Substring");
            return;
        }

        int start = 0;
        int maxLen = 1;

        int n = input.length();

        for (int i = 0; i < n; i++) {
            int left = i;
            int right = i;
            while (left >= 0 && right < n && input.charAt(left) == input.charAt(right)) {
                int currentLen = right - left + 1;
                if (currentLen > maxLen) {
                    maxLen = currentLen;
                    start = left;
                }
                left--;
                right++;
            }

            left = i;
            right = i + 1;
            while (left >= 0 && right < n && input.charAt(left) == input.charAt(right)) {
                int currentLen = right - left + 1;
                if (currentLen > maxLen) {
                    maxLen = currentLen;
                    start = left;
                }
                left--;
                right++;
            }
        }

        String longest = input.substring(start, start + maxLen);
        System.out.println("Palindromic Substring:  " + longest);
    }

    //    Bai 11: Minimum Window Substring
//    Mô tả: Cho hai chuỗi s và t, tìm chuỗi con nhỏ nhất của s chứa tất cả các ký tự trong t.
//    Ví dụ:
//    Input: s =
//            "ADOBECODEBANC"
//            , t =
//            "ABC"
//    Output: "BANC"
    public static void findMinimumWindowSubstring() {

    }

    public static void main(String[] args) {
//        Bai 1
//        removeVowels();

//        Bai 2
//        findSecondLargest();

//        Bai 3
//        sumEvenNumbers();

//        Bai 4
//        countNumberOfWords();

//        Bai 5
//        printFirstLetter();

//        Bai 6
//        calculatePersonalIncomeTax();

//        Bai 7

//        checkPalindrome();

//        Bai 8
//         deleteRepeatCharacters();

//        Bai 9
//           twoSumSorted();

//        Bai 10
        findLongestPalindromicSubstring();

//        Bai 11
//        findMinimumWindowSubstring();
    }


}
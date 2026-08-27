// ==========================================================
// 1. FRQ_AR-5 (Letter Case Permutation)
// ==========================================================
import java.util.ArrayList;
import java.util.List;

class LetterCasePermutationSolution {
    public List<String> letterCasePermutation(String s) {
        List<String> result = new ArrayList<>();
        backtrack(s.toCharArray(), 0, result);
        return result;
    }
    
    private void backtrack(char[] chars, int index, List<String> result) {
        if (index == chars.length) {
            result.add(new String(chars));
            return;
        }
        if (Character.isLetter(chars[index])) {
            chars[index] = Character.toLowerCase(chars[index]);
            backtrack(chars, index + 1, result);
            chars[index] = Character.toUpperCase(chars[index]);
            backtrack(chars, index + 1, result);
        } else {
            backtrack(chars, index + 1, result);
        }
    }
}

// ==========================================================
// 2. FRQ_AR-4 (Unique Elements in ArrayList)
// ==========================================================
class ArrayUtilsFRQ4 {
    public static ArrayList<String> findUniqueElements(ArrayList<String> input) {
        ArrayList<String> uniqueList = new ArrayList<>();
        for (String item : input) {
            if (!uniqueList.contains(item)) {
                uniqueList.add(item);
            }
        }
        return uniqueList;
    }
}

// ==========================================================
// 3. FRQ_AR-3 (Second Largest Element)
// ==========================================================
class ArrayUtilsFRQ3 {
    public static int findSecondLargest(int[] arr) {
        if (arr == null || arr.length < 2) {
            return -1;
        }
        int largest = Integer.MIN_VALUE;
        int secondLargest = Integer.MIN_VALUE;
        for (int num : arr) {
            if (num > largest) {
                secondLargest = largest;
                largest = num;
            } else if (num > secondLargest && num != largest) {
                secondLargest = num;
            }
        }
        return (secondLargest == Integer.MIN_VALUE) ? -1 : secondLargest;
    }
}

// ==========================================================
// 4. FRQ_AR-2 (Median of an Array)
// ==========================================================
import java.util.Arrays;

class ArrayUtilsFRQ2 {
    public static double findMedian(int[] arr) {
        if (arr == null || arr.length == 0) {
            return 0.0;
        }
        int[] copy = arr.clone();
        Arrays.sort(copy);
        int n = copy.length;
        if (n % 2 != 0) {
            return copy[n / 2];
        } else {
            return (double) (copy[(n / 2) - 1] + copy[n / 2]) / 2.0;
        }
    }
}

// ==========================================================
// 5. FRQ_AR-1 (Column with Minimum Zeros)
// ==========================================================
class ArrayUtilsFRQ1 {
    public static int findColumnWithMinZeros(int[][] matrix) {
        if (matrix == null || matrix.length == 0 || matrix[0].length == 0) {
            return -1;
        }
        int rows = matrix.length;
        int cols = matrix[0].length;
        int minZeros = Integer.MAX_VALUE;
        int targetCol = 0;
        for (int c = 0; c < cols; c++) {
            int currentZeros = 0;
            for (int r = 0; r < rows; r++) {
                if (matrix[r][c] == 0) {
                    currentZeros++;
                }
            }
            if (currentZeros < minZeros) {
                minZeros = currentZeros;
                targetCol = c;
            }
        }
        return targetCol;
    }
}

// ==========================================================
// 6. Palindrome Partitioning
// ==========================================================
class PalindromePartitioningSolution {
    public List<List<String>> partition(String s) {
        List<List<String>> result = new ArrayList<>();
        backtrack(s, 0, new ArrayList<>(), result);
        return result;
    }

    private void backtrack(String s, int start, List<String> current, List<List<String>> result) {
        if (start == s.length()) {
            result.add(new ArrayList<>(current));
            return;
        }
        for (int i = start; i < s.length(); i++) {
            if (isPalindrome(s, start, i)) {
                current.add(s.substring(start, i + 1));
                backtrack(s, i + 1, current, result);
                current.remove(current.size() - 1);
            }
        }
    }

    private boolean isPalindrome(String s, int low, int high) {
        while (low < high) {
            if (s.charAt(low++) != s.charAt(high--)) return false;
        }
        return true;
    }
}

// ==========================================================
// 7. FIND PATTERN
// ==========================================================
class StringAlgoFindPattern {
    public static int countOccurrences(String p, String t) {
        if (p == null || t == null || p.length() > t.length()) {
            return 0;
        }
        int count = 0;
        int pLen = p.length();
        for (int i = 0; i <= t.length() - pLen; i++) {
            if (t.substring(i, i + pLen).equals(p)) {
                count++;
            }
        }
        return count;
    }
}

// ==========================================================
// 8. FRQ_STR-1 (Substring Frequency Map)
// ==========================================================
import java.util.HashMap;
import java.util.Map;

class StringUtilsFRQ1 {
    public static Map<String, Integer> countSubstrings(String s, int length) {
        Map<String, Integer> freqMap = new HashMap<>();
        if (s == null || length <= 0 || length > s.length()) {
            return freqMap;
        }
        for (int i = 0; i <= s.length() - length; i++) {
            String sub = s.substring(i, i + length);
            freqMap.put(sub, freqMap.getOrDefault(sub, 0) + 1);
        }
        return freqMap;
    }
}

// ==========================================================
// 9. COUNT FREQUENCY (Email Special/Numeric Characters)
// ==========================================================
class EmailAnalyzer {
    public static void countSpecialAndNumeric(String email) {
        Map<Character, Integer> freqMap = new HashMap<>();
        for (char c : email.toCharArray()) {
            if (!Character.isLetter(c)) {
                freqMap.put(c, freqMap.getOrDefault(c, 0) + 1);
            }
        }
        for (Map.Entry<Character, Integer> entry : freqMap.entrySet()) {
            System.out.println(entry.getKey() + " —> " + entry.getValue());
        }
    }
}

// ==========================================================
// 10. Max Of An Array (Recursion)
// ==========================================================
class RecursionArrayMax {
    public static int findMax(int[] arr, int n) {
        if (n == 1) {
            return arr[0];
        }
        return Math.max(arr[n - 1], findMax(arr, n - 1));
    }
}

// ==========================================================
// 11. Print Zig-Zag (Recursion)
// ==========================================================
class RecursionZigZag {
    public static void pzz(int n) {
        if (n == 0) {
            return;
        }
        System.out.print(n + " ");
        pzz(n - 1);
        System.out.print(n + " ");
        pzz(n - 1);
        System.out.print(n + " ");
    }
}

// ==========================================================
// 12. SWAP FIRST-LAST (ArrayList)
// ==========================================================
class ArrayListUtilsSwap {
    public static void swapFirstAndLast(ArrayList<String> list) {
        if (list != null && list.size() > 1) {
            String temp = list.get(0);
            list.set(0, list.get(list.size() - 1));
            list.set(list.size() - 1, temp);
        }
    }
}

// ==========================================================
// 13. ArraListAcP
// ==========================================================
class ArrayListDemoAcP {
    public static ArrayList<Integer> createAndPopulate() {
        ArrayList<Integer> list = new ArrayList<>();
        for (int i = 1; i <= 5; i++) {
            list.add(i);
        }
        return list;
    }
}

// ==========================================================
// 14. Saddle Price
// ==========================================================
class MatrixUtilsSaddle {
    public static void findSaddlePoint(int[][] matrix) {
        for (int i = 0; i < matrix.length; i++) {
            int minCol = 0;
            for (int j = 1; j < matrix[i].length; j++) {
                if (matrix[i][j] < matrix[i][minCol]) {
                    minCol = j;
                }
            }
            boolean isSaddle = true;
            for (int k = 0; k < matrix.length; k++) {
                if (matrix[k][minCol] > matrix[i][minCol]) {
                    isSaddle = false;
                    break;
                }
            }
            if (isSaddle) {
                System.out.println("Saddle point: " + matrix[i][minCol]);
                return;
            }
        }
        System.out.println("No saddle point found");
    }
}

// ==========================================================
// 15. K-Time Concatenate
// ==========================================================
class KadaneExtensionKTime {
    public static long maxSubarraySumK(int[] arr, int k) {
        long currentSum = 0, maxSum = Long.MIN_VALUE;
        long totalSum = 0;
        for (int num : arr) totalSum += num;
        
        int n = arr.length;
        for (int i = 0; i < Math.min(2, k) * n; i++) {
            currentSum = Math.max(arr[i % n], currentSum + arr[i % n]);
            maxSum = Math.max(maxSum, currentSum);
        }
        if (k > 2 && totalSum > 0) {
            maxSum += (long) (k - 2) * totalSum;
        }
        return maxSum;
    }
}

// ==========================================================
// 16. Inverse Of An Array
// ==========================================================
class ArrayUtilsInverse {
    public static int[] inverseArray(int[] arr) {
        int[] inv = new int[arr.length];
        for (int i = 0; i < arr.length; i++) {
            inv[arr[i]] = i;
        }
        return inv;
    }
}

// ==========================================================
// 17. APCS_A 2021 FRQ 3 (WordMatch)
// ==========================================================
class WordMatch {
    private String secret;

    public WordMatch(String word) {
        secret = word;
    }

    public int scoreGuess(String guess) {
        int count = 0;
        int idx = secret.indexOf(guess);
        while (idx != -1) {
            count++;
            idx = secret.indexOf(guess, idx + 1);
        }
        return count * guess.length() * guess.length();
    }

    public String findBestGuess(String[] guesses) {
        String best = guesses[0];
        int maxScore = scoreGuess(best);
        for (int i = 1; i < guesses.length; i++) {
            int score = scoreGuess(guesses[i]);
            if (score > maxScore || (score == maxScore && guesses[i].compareTo(best) > 0)) {
                best = guesses[i];
                maxScore = score;
            }
        }
        return best;
    }
}
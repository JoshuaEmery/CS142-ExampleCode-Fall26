import java.util.Arrays;

public class FinalExamReviewSolutions {
    public static void main(String[] args) {

    }

    // Problem 1: Expressions
    // What value does each expression produce? Include .0 for doubles.
    // Remember: int / int is integer division, and once a double shows up
    // everything evaluated after it (left to right) becomes a double.
    public static void problem1() {
        System.out.println(3 - 7 / 2 + 5 * -1);
        System.out.println(2 / 5 + 3.0 / 4);
        System.out.println(9 / 4 * 1.0 / 2 + 4 / 7);
        System.out.println(4 % 9 * 2 + -3 * 3);
        System.out.println(17 % 5 * 3.0 / 4);
        System.out.println(-2.0 + 23 % 6);
        System.out.println(10 - 3 * 4 % 5);
        System.out.println(1.5 * 4 / 3 + 11 % 4);
        System.out.println(6 + 8 / 3 * 2.0);
        System.out.println(25 % 7 / 2 + 0.5);
        System.out.println(1 / 4 * 8.0 + 8.0 * 1 / 4);
        System.out.println(5 / 2.0 * 2 - 5 / 2);
    }

    // Problem 2: Boolean Expressions
    // What does each expression evaluate to (true or false)?
    // Remember the order: arithmetic, then relational (< > <= >=),
    // then == and !=, then &&, then ||
    public static void problem2() {
        System.out.println(4 == 6 || 7 / 2 <= 3);
        System.out.println((2 > 1 == 4 > 3) && (6 < 5 == 9 < 8));
        System.out.println(15 % 4 == 23 % 4 && 15 % 5 == 23 % 5);
        System.out.println(!(3 < 1 || 6 <= 4 || 2 != 2));
        System.out.println(3 > 8 && 2 > 1 || 10 % 4 == 2);
        System.out.println((5 <= 5) == (5 < 5) || (2 >= 3) == (4 >= 5));
        System.out.println(!(10 / 4 == 2) || 10 % 4 > 2);
        System.out.println(7 % 2 == 1 && !(7 % 3 == 1));
        System.out.println(1 > 0 == 0 > 1);
        System.out.println(!(4 > 2) == !(2 > 4));
    }

    // Problem 3: Parameter Mystery
    // Write the exact output produced when problem3() runs.
    // Careful: the variable NAMES do not match the values they hold,
    // and the parameter names do not match the arguments being passed in.
    public static void problem3() {
        String rain = "snow";
        String snow = "hail";
        String hail = "rain";
        String sleet = "sun";
        String forecast = sleet + "ny";

        weather(rain, hail, snow);
        weather(hail, snow, rain);
        weather(forecast, sleet, "sleet");
        weather(snow, rain + " " + hail, hail);
        weather(sleet + " " + rain, "rain", forecast);
    }

    public static void weather(String snow, String hail, String rain) {
        System.out.println("Today brings " + hail + " then " + rain + ", never " + snow);
    }

    // Problem 4: if/else Mystery
    // Write the exact output produced by each call.
    // Careful: the second if statement is NOT part of the first if/else chain,
    // so it always gets checked using the UPDATED values of x and y.
    public static void problem4() {
        ifElseMystery(4, 4);
        ifElseMystery(3, 8);
        ifElseMystery(10, 2);
        ifElseMystery(7, 9);
        ifElseMystery(15, 30);
        ifElseMystery(12, 12);
    }

    public static void ifElseMystery(int x, int y) {
        if (x > y) {
            y += x;
            x--;
        } else if (y % 2 == 0) {
            x = y / 2;
        }

        if (x == y || y > 20) {
            y -= 5;
        } else {
            x++;
        }
        System.out.println(x + " " + y);
    }

    // Problem 5: while Loop Mystery
    // Write the exact output produced by each call.
    // Tip: make a table with a column for a, b, and the loop test (b < n)
    public static void problem5() {
        whileMystery(0);
        whileMystery(1);
        whileMystery(4);
        whileMystery(5);
        whileMystery(26);
        whileMystery(60);
    }

    public static void whileMystery(int n) {
        int a = 1;
        int b = 0;
        while (b < n) {
            b = a + b * 2;
            a++;
        }
        System.out.println(a + " " + b);
    }

    // Problem 6: Array Mystery
    // For each array below, write the array's contents after arrayMystery runs on it.
    //   a) {2, 5}
    //   b) {1, 4, 2}
    //   c) {6, 3, 8, 1}
    //   d) {0, 0, 5, -2, 7}
    //   e) {3, -1, 4, 1, -5, 9}
    // Careful: the loop starts at index 1 and stops BEFORE the last index,
    // and some values are changed before they get compared.
    public static void problem6() {
        int[] a = {2, 5};
        int[] b = {1, 4, 2};
        int[] c = {6, 3, 8, 1};
        int[] d = {0, 0, 5, -2, 7};
        int[] e = {3, -1, 4, 1, -5, 9};

        arrayMystery(a);
        arrayMystery(b);
        arrayMystery(c);
        arrayMystery(d);
        arrayMystery(e);
    }

    public static void arrayMystery(int[] list) {
        for (int i = 1; i < list.length - 1; i++) {
            if (list[i] > list[i - 1]) {
                list[i + 1] = list[i + 1] + list[i];
            } else {
                list[i] = list[i - 1] - list[i];
            }
        }
        System.out.println(Arrays.toString(list));
    }

    // Problem 7: Reference Semantics Mystery
    // Uses the Score class at the bottom of this file.
    // Write the exact output produced when problem7() runs (6 lines).
    // If we did:
    //   Score s = new Score(4, 2);
    // then s.toString() would give us the String "4-2"
    // Careful: ints are passed by VALUE, objects are passed by REFERENCE,
    // and pointing a parameter at a NEW object does not change the caller's variable.
    public static void problem7() {
        int home = 3;
        int away = 5;
        Score s = new Score(away, home);

        referenceMystery(away, home, s);
        System.out.println(home + " vs " + away + ": " + s);

        home = home * 2;
        away--;

        referenceMystery(home, s.away, s);
        System.out.println(home + " vs " + away + ": " + s);

        away = away + 2;
        referenceMystery(s.home, away, s);
        System.out.println(home + " vs " + away + ": " + s);
    }

    public static void referenceMystery(int home, int away, Score s) {
        away = away + home;
        s.home = s.home + 1;
        if (s.home > 7) {
            s = new Score(home, away);
        }
        s.away = s.away * 2;
        System.out.println(home + " vs " + away + ": " + s);
    }

    // Problem 8: Write the Code
    // Write each method below, then call problem8() from main to test it.
    public static void problem8() {
        int[] test = {5, 12, 7, 3, 12, 9};

        System.out.println(countInRange(test, 5, 10));   // should print 3
        System.out.println(digitCount(40517));           // should print 5
        System.out.println(digitCount(8));               // should print 1
        System.out.println(isSorted(test));              // should print false
        System.out.println(isSorted(new int[] {1, 3, 3, 8})); // should print true
        shiftLeft(test);
        System.out.println(Arrays.toString(test));       // [12, 7, 3, 12, 9, 5]
        System.out.println(lastIndexOf(test, 12));       // should print 3
        System.out.println(lastIndexOf(test, 100));      // should print -1
    }

    // a) Return how many values in the array are between low and high (inclusive).
    public static int countInRange(int[] arr, int low, int high) {
        int count = 0;
        for (int i = 0; i < arr.length; i++) {
            // both conditions have to be true, so we use &&
            if (arr[i] >= low && arr[i] <= high) {
                count++;
            }
        }
        return count;
    }

    // b) Return how many digits are in the number n. Use a while loop.
    //    (Assume n is positive.) Hint: what happens when you keep dividing by 10?
    public static int digitCount(int n) {
        int count = 0;
        // every time we divide by 10 we chop off the last digit
        // when n hits 0 there are no digits left
        while (n > 0) {
            n = n / 10;
            count++;
        }
        return count;
    }

    // c) Return true if the values in the array are in non-decreasing order
    //    (each value is less than or equal to the one after it), false otherwise.
    public static boolean isSorted(int[] arr) {
        // stop at length - 1 so arr[i + 1] never goes out of bounds
        for (int i = 0; i < arr.length - 1; i++) {
            if (arr[i] > arr[i + 1]) {
                return false;
            }
        }
        // if we make it down here, nothing was out of order
        return true;
    }

    // d) Move every value in the array one spot to the left. The first value
    //    should wrap around to the end. This method should return nothing (void).
    public static void shiftLeft(int[] arr) {
        // save the first value before it gets overwritten
        int first = arr[0];
        for (int i = 0; i < arr.length - 1; i++) {
            arr[i] = arr[i + 1];
        }
        arr[arr.length - 1] = first;
    }

    // e) Return the index of the LAST time target appears in the array.
    //    Return -1 if target is not in the array.
    public static int lastIndexOf(int[] arr, int target) {
        // walk the array backwards so the first match we find is the last one
        for (int i = arr.length - 1; i >= 0; i--) {
            if (arr[i] == target) {
                return i;
            }
        }
        return -1;
    }
}

// Used by Problem 7. Do not change this class.
class Score {
    public int home;
    public int away;

    public Score(int home, int away) {
        this.home = home;
        this.away = away;
    }

    public String toString() {
        return home + "-" + away;
    }
}

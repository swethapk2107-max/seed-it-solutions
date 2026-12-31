/**
 * Problem: Q0.321 - Valid Anagram
 * Category: General
 * Difficulty: Easy
 * Level: Level 1
 * Platform: SEED-IT Platform (https://seedit.site)
 * Date Solved: 2026-12-31
 * Language: java
 */

import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s=sc.next();
          String t=sc. next();
      char[]a=s.toCharArray();
      char[]b=t.toCharArray();
      Arrays.sort(a);
        Arrays.sort(b);
      System.out.println(Arrays.equals(a,b));
    }
}

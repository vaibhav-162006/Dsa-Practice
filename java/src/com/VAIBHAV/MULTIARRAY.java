package com.VAIBHAV;

import java.util.Arrays;

public class MULTIARRAY {
    public static void main(String[] args) {
        int[][] arr = {
                {23, 4, 1},
                {18, 12 , 3, 9},
                {78, 99, 34, 56},
                {18, 12},

        };
       int target = 34;
        //int[] ans = search(arr, target);
        System.out.println(max(arr));
    }
    static int max(int[][] arr) {
        int max = Integer.MAX_VALUE;
        for (int[] ints : arr) {
            for (int element : ints) {
                if (element > max) {
                    max = element;

                }
            }
        }
        return max;
    }
}

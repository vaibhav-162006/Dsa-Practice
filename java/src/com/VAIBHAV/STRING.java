package com.VAIBHAV;

public class STRING {
    public static void main(String[] args) {
        String name = "VAIBHAV";
        char target = 'A';
        System.out.println(search(name, target));


    }

    static boolean search(String str, char target) {
        if (str.length() == 0) {
            return false;
        }
        for (int i = 0; i < str.length(); i++) {
            if (str.charAt(i) == target) {
                return true;
            }
        }


 return false;
         }
}

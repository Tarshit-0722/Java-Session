package com.Tarshit_0722.Day40$12_09_25;

public class InvertedPatterns {
    public static void main(String args [])
    {
        for (int i = 5; i >= 1; i--) {
            for (int j = 1; j <= i; j++) {
                System.out.print("* ");
            }
            System.out.println();
        }
    }
}

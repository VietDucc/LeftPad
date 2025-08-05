package com.vietduc.utils;

public class LeftPad {
    public static String pad(String str, int length, char ch) {
        if (str == null) str = "";
        StringBuilder sb = new StringBuilder();
        while (sb.length() + str.length() < length) {
            sb.append(ch);
        }
        sb.append(str);
        return sb.toString();
    }
}

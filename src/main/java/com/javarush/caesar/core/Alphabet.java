package com.javarush.caesar.core;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

public class Alphabet {


    private static final String RUS = "абвгдеёжзийклмнопрстуфхцчшщъыьэюя";
    private static final String NUMBERS = "0123456789";
    private static final String SYMBOLS = "« ».,\"(){}[]%@#$^*=+/\\><:-–—!?'\n\r\t…";

    public static final char[] ALPHABET = (RUS.toLowerCase() + NUMBERS + SYMBOLS).toCharArray();

    public static Map<Character, Integer> alphabetIndex = new HashMap<>();

    // Этот код выполняется при загрузке
    static {
        for (int i = 0; i < ALPHABET.length; i++) {
            alphabetIndex.put(ALPHABET[i], i);
        }
    }

    private Alphabet() {
    }
}

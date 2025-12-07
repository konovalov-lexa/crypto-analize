package com.javarush.caesar.core;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

public class Alphabet {

    public static final Map<Character, String> TEXT_TO_CAESAR;
    public static final Map<String, Character> CAESAR_TO_TEXT;

    // Этот код выполняется при загрузке
    static {
        // todo: инициализировать алфавит Морзе
        // - создать временные HashMap
        Map<Character, String> textToCaesar = new HashMap<>();
        Map<String, Character> caesarToText = new HashMap<>();

        // - заполнить русские буквы
        textToCaesar.put('А', ".-");
        textToCaesar.put('Б', "-...");
        textToCaesar.put('В', ".--");
        textToCaesar.put('Г', "--.");
        textToCaesar.put('Д', "-..");
        textToCaesar.put('Е', ".");
        textToCaesar.put('Ё', ".");
        textToCaesar.put('Ж', "...-");
        textToCaesar.put('З', "--..");
        textToCaesar.put('И', "..");
        textToCaesar.put('Й', ".---");
        textToCaesar.put('К', "-.-");
        textToCaesar.put('Л', ".-..");
        textToCaesar.put('М', "--");
        textToCaesar.put('Н', "-.");
        textToCaesar.put('О', "---");
        textToCaesar.put('П', ".--");
        textToCaesar.put('Р', ".-.");
        textToCaesar.put('С', "...");
        textToCaesar.put('Т', "-");
        textToCaesar.put('У', "..-");
        textToCaesar.put('Ф', "..-.");
        textToCaesar.put('Х', "....");
        textToCaesar.put('Ц', "-.-.");
        textToCaesar.put('Ч', "---.");
        textToCaesar.put('Ш', "----");
        textToCaesar.put('Щ', "--.-");
        textToCaesar.put('Ъ', "--.--");
        textToCaesar.put('Ы', "-.--");
        textToCaesar.put('Ь', "-..-");
        textToCaesar.put('Э', "..-..");
        textToCaesar.put('Ю', "..--");
        textToCaesar.put('Я', ".-.-");

        // - заполнить цифры (*)
        textToCaesar.put('1', ".----");
        textToCaesar.put('2', "..---");
        textToCaesar.put('3', "...--");
        textToCaesar.put('4', "....-");
        textToCaesar.put('5', ".....");
        textToCaesar.put('6', "-....");
        textToCaesar.put('7', "--...");
        textToCaesar.put('8', "---..");
        textToCaesar.put('9', "----.");
        textToCaesar.put('0', "-----");

        // - заполнить пунктуацию (*)
        textToCaesar.put('.', ".-.-.-"); // Точка
        textToCaesar.put(',', "--..--"); // Запятая
        textToCaesar.put('?', "..--.."); // Вопросительный знак
        textToCaesar.put('!', "-.-.--"); // Восклицательный знак
        textToCaesar.put(':', "---..."); // Двоеточие
        textToCaesar.put(';', "-.-.-."); // Точка с запятой
        textToCaesar.put('(', "-.--."); // Открывающая скобка
        textToCaesar.put(')', "-.--.-"); // Закрывающая скобка
        textToCaesar.put('"', ".-..-."); // Кавычки
        textToCaesar.put('\'', ".----."); // Апостроф
        textToCaesar.put('-', "-....-"); // Дефис / Минус
        textToCaesar.put('/', "-..-."); // Косая черта
        textToCaesar.put('=', "-...-"); // Знак равенства (также используется как разделитель)
        textToCaesar.put('+', ".-.-."); // Знак плюс
        textToCaesar.put('@', ".--.-."); // Символ @ (коммерческое at)
        textToCaesar.put(' ', "/");


        // - создать обратное отображение
        for (Map.Entry<Character, String> entry : textToCaesar.entrySet()) {
            caesarToText.put(entry.getValue(), entry.getKey());
        }

        // - сделать коллекции неизменяемыми
        TEXT_TO_CAESAR = Collections.unmodifiableMap(textToCaesar);
        CAESAR_TO_TEXT = Collections.unmodifiableMap(caesarToText);
    }

    private Alphabet() {}
}

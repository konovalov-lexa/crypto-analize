package com.javarush.caesar.service;

import com.javarush.caesar.core.Alphabet;
import com.javarush.caesar.exception.CaesarException;

public class ValidationService {

    public void validateTextForEncoding(String text) throws CaesarException {
        // todo: валидация текста для кодирования

        // 1) проверить на null и пустоту
        if (text == null || text.trim().isEmpty()) {
            throw new CaesarException("Текст для кодирования не может быть пустым");
        }

        // 2) пройти по всем символам 3) проверить наличие в алфавите 4) выбросить исключение с инфо о позиции ошибки
        String upperText = text.toUpperCase();
        for (int i = 0; i < upperText.length(); i++) {
            char c = upperText.charAt(i);
            if (!Alphabet.TEXT_TO_CAESAR.containsKey(c)) {
                throw new CaesarException(String.format("Неподдерживаемый символ '%c' в позиции %d. Выберите \"3. Справка по алфавиту Морзе\" и проверьте содержимое словаря!", c, (i + 1)));
            }
        }
    }

    public void validateCaesarCode(String caesarCode)  throws CaesarException {
        // todo: валидация кода Морзе
        // 1) проверить на null и пустоту
        if (caesarCode == null || caesarCode.trim().isEmpty()) {
            throw new CaesarException("Код Морзе не может быть пустым!");
        }
        // 2) разбить на отдельные коды [.-] [.--] [--] - результат split
        String[] symbols = caesarCode.trim().split(" ");
        // 3) Проверить каждый код (кроме разделителя слов) 4) Выбросить исключение с инфо о позиции ошибки
        for (int i = 0; i < symbols.length; i++) {
            String symbol = symbols[i];
            // см textToMorse.put(' ', "/");
            if (!symbol.equals("/") && !Alphabet.CAESAR_TO_TEXT.containsKey(symbol)) {
                throw new CaesarException(
                        String.format("Некорректный код Морзе '%s' в позиции %d", symbol, (i + 1)));
            }
        }
    }

}

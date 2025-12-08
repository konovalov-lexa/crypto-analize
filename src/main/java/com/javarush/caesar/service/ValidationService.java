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
        String lowerText = text.toLowerCase();

        for (int i = 0; i < lowerText.length(); i++) {

            char c = lowerText.charAt(i);
            if (!Alphabet.alphabetIndex.containsKey(c)) {
                throw new CaesarException(String.format("Неподдерживаемый символ '%c' в позиции %d. Выберите \"3. Справка по алфавиту Цезаря\" и проверьте содержимое словаря!", c, (i + 1)));
            }

        }
    }

    public void validateCaesarCode(String caesarCode) throws CaesarException {

        // 1) проверить на null и пустоту
        if (caesarCode == null || caesarCode.trim().isEmpty()) {
            throw new CaesarException("Текст для кодирования не может быть пустым");
        }

        // 2) пройти по всем символам 3) проверить наличие в алфавите 4) выбросить исключение с инфо о позиции ошибки
        String lowerText = caesarCode.toLowerCase();
        for (int i = 0; i < lowerText.length(); i++) {

            char c = lowerText.charAt(i);
            if (!Alphabet.alphabetIndex.containsKey(c)) {
                throw new CaesarException(String.format("Неподдерживаемый символ '%c' в позиции %d. Выберите \"3. Справка по алфавиту Цезаря\" и проверьте содержимое словаря!", c, (i + 1)));
            }

        }
    }

}

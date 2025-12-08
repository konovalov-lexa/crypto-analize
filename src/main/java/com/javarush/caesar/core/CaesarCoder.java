package com.javarush.caesar.core;

import com.javarush.caesar.exception.CaesarException;
import com.javarush.caesar.model.ProcessingResult;
import com.javarush.caesar.service.ValidationService;

public class CaesarCoder {

    private final ValidationService validationService;
    public int shift;

    public CaesarCoder() {
        this.validationService = new ValidationService();
    }

    public ProcessingResult encodeText(String text) throws CaesarException {
        // todo: кодирование текста в Цезарь

        // 1) валидировать входной текст
        validationService.validateTextForEncoding(text);

        // 2) привести к нижнему регистру
        String lowerText = text.toLowerCase();
        StringBuilder result = new StringBuilder();

        // 3) пройти по всем символам 4) сравнить символ с алфавитом 5) Собрать результат со сдвигом shift
        for (int i = 0; i < lowerText.length(); i++) {
            for (int j = 0; j < Alphabet.ALPHABET.length; j++) {
                char currentChar = lowerText.charAt(i);
                if (currentChar == Alphabet.ALPHABET[j]) {
                    result.append(Alphabet.ALPHABET[(j + shift) % Alphabet.ALPHABET.length]);
                }
//                if (i < lowerText.length() - 1) {
//                    result.append(" ");
//                }
            }
        }

        String encoded = result.toString();
        // 6) вернуть ProcessingResult
        return new ProcessingResult(true, "Текст успешно закодирован",
                getPreview(text), getPreview(encoded));
    }

    public ProcessingResult decodeText(String caesarCode) throws CaesarException {
        // 1) валидировать код Цезаря
        validationService.validateCaesarCode(caesarCode);

        String lowerText = caesarCode.toLowerCase();
        StringBuilder result = new StringBuilder();

        for (int i = 0; i < lowerText.length(); i++) {
            for (int j = 0; j < Alphabet.ALPHABET.length; j++) {
                char currentChar = lowerText.charAt(i);
                if (currentChar == Alphabet.ALPHABET[j]) {
                    result.append(Alphabet.ALPHABET[(j + Alphabet.ALPHABET.length - shift) % Alphabet.ALPHABET.length]);
                }
            }
        }

        // 6) вернуть ProcessingResult
        String decoded = result.toString();
        return new ProcessingResult(true, "Код успешно декодирован",
                getPreview(caesarCode), getPreview(decoded));
    }

    public String getPreview(String text) {
        // 1) если текст короткий - вернуть как есть 2) если длинный - обрезать и добавить "..."
        if (text.length() <= 1000000) {
            return text;
        }
        return text.substring(0, 999997) + "...";
    }

}

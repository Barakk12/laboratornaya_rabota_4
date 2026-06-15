package com.example._4lab5variant.console;

import com.example._4lab5variant.core.DataProcessor;
import com.example._4lab5variant.core.FileUtils;
import com.example._4lab5variant.models.InputArgs;
import java.io.IOException;

public class ConsoleApp {
    public static void main(String[] args) {
        InputArgs inputArgs = new InputArgs(args);
        if (!inputArgs.isValid()) {
            System.out.println("Использование: java -jar app.jar -i <input.txt> [-o <output.txt>]");
            return;
        }

        try {
            String[] rawData = FileUtils.readLinesFromFile(inputArgs.getInputFilePath());
            String[] result = DataProcessor.processPipeline(rawData);

            System.out.println("--- Результаты обработки ---");
            for (String line : result) {
                System.out.println(line);
            }

            if (inputArgs.getOutputFilePath() != null) {
                FileUtils.writeLinesToFile(inputArgs.getOutputFilePath(), result);
                System.out.println("Результаты успешно сохранены в файл: " + inputArgs.getOutputFilePath());
            }
        } catch (IOException e) {
            System.out.println("Ошибка при работе с файлами: " + e.getMessage());
        }
    }
}

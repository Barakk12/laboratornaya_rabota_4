package com.example._4lab5variant.core;

import java.util.ArrayList;
import java.util.List;

public class DataProcessor {

    public static List<Double> processData(List<Double> input) {
        List<Double> result = new ArrayList<>();
        int n = 2;
        for (int i = 0; i < input.size(); i++) {
            Double current = input.get(i);
            if (result.contains(current)) {
                continue;
            }
            int count = 0;
            for (Double val : input) {
                if (val.equals(current)) {
                    count++;
                }
            }
            if (count >= n) {
                result.add(current);
            }
        }
        return result;
    }

    public static String[] processPipeline(String[] inputStrings) {
        List<Double> numbers = new ArrayList<>();
        for (String str : inputStrings) {
            if (str == null || str.trim().isEmpty()) {
                continue;
            }
            try {
                numbers.add(Double.parseDouble(str.trim()));
            } catch (NumberFormatException ignored) {}
        }

        List<Double> processedNumbers = processData(numbers);

        String[] resultStrings = new String[processedNumbers.size()];
        for (int i = 0; i < processedNumbers.size(); i++) {
            resultStrings[i] = String.valueOf(processedNumbers.get(i));
        }
        return resultStrings;
    }
}

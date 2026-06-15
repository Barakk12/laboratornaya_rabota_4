package com.example._4lab5variant.models;

public class InputArgs {
    private String inputFilePath;
    private String outputFilePath;

    public InputArgs(String[] args) {
        for (int i = 0; i < args.length; i++) {
            if ("-i".equals(args[i]) && i + 1 < args.length) {
                this.inputFilePath = args[i + 1];
            } else if ("-o".equals(args[i]) && i + 1 < args.length) {
                this.outputFilePath = args[i + 1];
            }
        }
    }

    public String getInputFilePath() { return inputFilePath; }
    public String getOutputFilePath() { return outputFilePath; }
    public boolean isValid() { return inputFilePath != null; }
}

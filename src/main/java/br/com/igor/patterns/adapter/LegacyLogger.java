package br.com.igor.patterns.adapter;

public class LegacyLogger {
    public void log(String level, String text) {
        System.out.println("[" + level + "] " + text);
    }
}

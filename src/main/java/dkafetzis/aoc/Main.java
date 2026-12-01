package dkafetzis.aoc;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.stream.Stream;

import dkafetzis.aoc.helpers.Helper;

/**
 * Entry point for the Advent of Code solutions.
 * Point {@code main} at the day you want to run.
 */
public final class Main {


    private static void Day1_1() {
        TreeMap<String, Integer> numbersMap = new TreeMap<>();
        try (Stream<String> fileStream = Helper.inputLines("Input Day 1.txt")) {
            fileStream.forEach(string -> {
                if (numbersMap.containsKey(string)) {
                    numbersMap.put(string, numbersMap.get(string) + 1);
                } else {
                    numbersMap.put(string, 1);
                }
            });
            List<String> biggest = new ArrayList<>();
            for (int i = 0; i < 3; i++) {
                String biggestKey = Collections.max(numbersMap.entrySet(), Map.Entry.comparingByValue()).getKey();
                numbersMap.remove(biggestKey);
                biggest.add(biggestKey);
            }
            Integer finalnumber = biggest.stream()
                    .map(Integer::parseInt)
                    .reduce(1, (a, b) -> a * b);
            System.out.println("Day 1_1 answer: " + finalnumber);
        }
    }

    private static void Day1_2() {
        TreeMap<String, Integer> numbersMap = new TreeMap<>();
        try (Stream<String> fileStream = Helper.inputLines("Input Day 1.txt")) {
            fileStream.forEach(string -> {
                if (numbersMap.containsKey(string)) {
                    numbersMap.put(string, numbersMap.get(string) + 1);
                } else {
                    numbersMap.put(string, 1);
                }
            });
            List<String> biggest = new ArrayList<>();
            for (int i = 0; i < 3; i++) {
                String biggestKey = Collections.min(numbersMap.entrySet(), Map.Entry.comparingByValue()).getKey();
                numbersMap.remove(biggestKey);
                biggest.add(biggestKey);
            }
            Integer finalnumber = biggest.stream()
                    .map(Integer::parseInt)
                    .reduce(1, (a, b) -> a * b);
            System.out.println("Day 1_2 answer: " + finalnumber);
        }
    }

    static void main() {
        Day1_1();
        Day1_2();
    }
}

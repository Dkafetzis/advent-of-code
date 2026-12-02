package dkafetzis.aoc;

import java.util.*;
import java.util.stream.Stream;

import dkafetzis.aoc.helpers.CircularLinkedList;
import dkafetzis.aoc.helpers.Helper;

import static java.lang.System.in;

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

    private static void Day2_1() {
        var ref = new Object() {
            int steps = 0;
        };
        CircularLinkedList<String> steplist = new CircularLinkedList<>(List.of("r", "o", "y", "g", "b", "v"));

        try (Stream<String> input = Helper.inputCharacters("Input Day 2.txt")) {
            input.forEach(string -> {
                if (steplist.getFirst().equals(string)) {
                    ref.steps+=6;
                }
                while (!steplist.getFirst().equals(string)) {
                    ref.steps++;
                    steplist.rotate(1);
                }
            });
        }
        System.out.println("Day 2_1 answer: " + ref.steps);
    }

    private static void Day2_2() {
        var ref = new Object() {
            int steps = 0;
        };
        CircularLinkedList<String> stepList = new CircularLinkedList<>(List.of("r", "o", "y", "g", "b", "v"));
        HashMap<String, Integer> rearranged = new HashMap<>(Map.of("r", 0, "o", 0, "y", 0, "g", 0, "b", 0, "v", 0));

        try (Stream<String> input = Helper.inputCharacters("Input Day 2.txt")) {

            input.forEach(string -> {
                rearranged.put(string, rearranged.get(string)+1);
            });

            String newString = "r".repeat(rearranged.get("r")) +
                    "v".repeat(rearranged.get("v")) +
                    "b".repeat(rearranged.get("b")) +
                    "g".repeat(rearranged.get("g")) +
                    "y".repeat(rearranged.get("y")) +
                    "o".repeat(rearranged.get("o"));

            Arrays.stream(newString.split("")).forEach(string -> {
                if (stepList.getFirst().equals(string)) {
                    ref.steps+=6;
                }
                while (!stepList.getFirst().equals(string)) {
                    ref.steps++;
                    stepList.rotate(1);
                }
            });
        }
        System.out.println("Day 2_2 answer: " + ref.steps);
    }

    static void main() {
        Day1_1();
        Day1_2();
        Day2_1();
        Day2_2();
    }
}

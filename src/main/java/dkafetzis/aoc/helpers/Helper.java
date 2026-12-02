package dkafetzis.aoc.helpers;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.Objects;
import java.util.stream.Stream;

public final class Helper {

    private Helper() {
    }

    /**
     * Opens a classpath resource for line-by-line reading.
     * Closing the returned stream also closes the underlying reader and stream.
     */
    public static Stream<String> inputLines(String resourceName) {
        Objects.requireNonNull(
                Helper.class.getClassLoader().getResource(resourceName),
                "Input resource not found on classpath: " + resourceName);
        InputStream resourceAsStream = Helper.class.getClassLoader().getResourceAsStream(resourceName);
        assert resourceAsStream != null;
        return new BufferedReader(new InputStreamReader(
                resourceAsStream,
                StandardCharsets.UTF_8)).lines();
    }

    public static Stream<String> inputCharacters(String resourceName) {
        Objects.requireNonNull(
                Helper.class.getClassLoader().getResource(resourceName),
                "Input resource not found on classpath: " + resourceName);
        InputStream resourceAsStream = Helper.class.getClassLoader().getResourceAsStream(resourceName);
        assert resourceAsStream != null;
        return new BufferedReader(new InputStreamReader(
                resourceAsStream,
                StandardCharsets.UTF_8)).lines().flatMap(line -> line.chars().mapToObj(c -> String.valueOf((char) c)));
    }
}

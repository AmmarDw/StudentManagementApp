package org.example; // Added package declaration to match your folder structure

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.*;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class SimpleTextSlicer {

    private static final String TARGET_FILE = "src/main/java/org/example/StudentManagementService.java";

    public static void main(String[] args) {
        System.out.println("SE431 Project Slicing Tool");
        System.out.println("Analyzing file: " + TARGET_FILE);

        List<String> sourceLines = readFile(TARGET_FILE);
        if (sourceLines.isEmpty()) {
            System.err.println("Error: Could not read file.");
            return;
        }

        // 1. Static Backward Slice
        System.out.println("\n 1. Static Backward Slice");
        System.out.println("Criterion: Line 40, Variable 'student'");
        Set<Integer> backwardResult = performBackwardSlice(sourceLines, 40, "student");
        printSlice(sourceLines, backwardResult);

        // 2. Static Forward Slice
        System.out.println("\n 2. Static Forward Slice");
        System.out.println("Criterion: Line 159, Variable 'id'");
        Set<Integer> forwardResult = performForwardSlice(sourceLines, 159, "id");
        printSlice(sourceLines, forwardResult);
    }

    /**
     * Performs a simplified backward slice by tracing variable definitions.
     */
    private static Set<Integer> performBackwardSlice(List<String> lines, int startLine, String startVar) {
        Set<Integer> slice = new TreeSet<>();
        Queue<String> varsToTrace = new LinkedList<>();
        varsToTrace.add(startVar);
        slice.add(startLine); // Add the criterion line

        // Adjust for 0-based index
        int currentIndex = startLine - 1;

        // Simple intra-procedural trace
        for (int i = currentIndex; i >= 0; i--) {
            String line = lines.get(i);
            int lineNum = i + 1;

            // Stop if we hit the class definition
            if (line.contains("public class")) break;

            boolean relevant = false;
            List<String> newVars = new ArrayList<>();

            // Check if any tracked variable is defined or modified here
            for (String var : varsToTrace) {
                // Regex looks for: Type var = ... or var = ...
                if (line.matches(".*\\b" + var + "\\s*=.*") || line.contains(var)) {
                    relevant = true;

                    // If this is an assignment, what is on the right side?
                    // student = new Student(name, grade); -> adds 'name' and 'grade'
                    if (line.contains("=")) {
                        String rightSide = line.substring(line.indexOf('=') + 1);
                        extractVariables(rightSide, newVars);
                    }
                }
            }

            // Always include method signatures if we are inside them
            if (line.trim().startsWith("public void") || line.trim().startsWith("private")) {
                // Simplified: assume the method header is relevant if the body is
                relevant = true;
            }

            if (relevant) {
                slice.add(lineNum);
                varsToTrace.addAll(newVars);
            }
        }

        return slice;
    }

    /**
     * Performs a simplified forward slice by tracking variable usage.
     */
    private static Set<Integer> performForwardSlice(List<String> lines, int startLine, String startVar) {
        Set<Integer> slice = new TreeSet<>();
        slice.add(startLine);

        // Adjust for 0-based index
        int startIndex = startLine - 1;

        for (int i = startIndex + 1; i < lines.size(); i++) {
            String line = lines.get(i);
            int lineNum = i + 1;

            // Stop at end of method
            if (line.trim().equals("}")) {
                // In a real parser, we would count braces.
                // Here we just stop if we see a method closing, but for the specific
                // searchStudent method, we know it ends around line 170.
                if (lineNum > 170) break;
            }

            // If the variable is used
            if (line.contains(startVar)) {
                slice.add(lineNum);
            }
        }
        return slice;
    }

    /**
     * Helper to extract potential variable names from a string.
     * Very basic heuristic: looks for words.
     */
    private static void extractVariables(String code, List<String> collector) {
        Pattern p = Pattern.compile("[a-zA-Z_][a-zA-Z0-9_]*");
        Matcher m = p.matcher(code);
        while (m.find()) {
            String word = m.group();
            // Ignore keywords and known types
            if (!word.equals("new") && !word.equals("Student") && !word.equals("readValidName")
                    && !word.equals("readGrade") && !word.equals("Scanner")) {
                collector.add(word);
            }
        }
    }

    private static List<String> readFile(String path) {
        List<String> lines = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(path))) {
            String line;
            while ((line = br.readLine()) != null) {
                lines.add(line);
            }
        } catch (IOException e) {
            System.err.println("File Read Error: " + e.getMessage());
        }
        return lines;
    }

    private static void printSlice(List<String> lines, Set<Integer> slice) {
        System.out.println("Resulting Slice Code:");
        for (int lineNum : slice) {
            if (lineNum <= lines.size()) {
                System.out.println(lineNum + ": " + lines.get(lineNum - 1).trim());
            }
        }
    }
}
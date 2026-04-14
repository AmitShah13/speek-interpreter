package project.interpreter;

import java.nio.file.Files;
import java.nio.file.Path;

public class Main {
    public static void main(String[] args) {
        if (args.length < 1) {
            System.out.println("File is missing!");
            System.exit(1);
        }

        String filepath = args[0];

        try {
            String sourceCode = Files.readString(Path.of(filepath));
            Interpreter interpreter = new Interpreter();
            interpreter.run(sourceCode);
        } catch (Exception e) {
            System.out.println("File reading failed!");
        }
    }
}

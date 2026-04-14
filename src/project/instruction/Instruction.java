package project.instruction;
import project.interpreter.Environment;

public interface Instruction {
    void execute(Environment env);
}

package project.instruction;
import project.parser.Expression;
import project.interpreter.Environment;

public class PrintInstruction implements Instruction {
    private final Expression expression;

    public PrintInstruction(Expression expression) {
        this.expression = expression;
    }

    @Override
    public void execute(Environment env) {
        Object value = expression.evaluate(env);
        // Print without .0 for whole numbers
        if (value instanceof Double) {
            double d = (Double) value;
            if (d == Math.floor(d) && !Double.isInfinite(d)) {
                System.out.println((long) d);
                return;
            }
        }
        System.out.println(value);
    }
}

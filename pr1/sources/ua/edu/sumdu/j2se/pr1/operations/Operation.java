package ua.edu.sumdu.j2se.pr1.operations;

/**
 * Operation on two arguments.
 */
public class Operation {
	
    private int x;
    private int y;
	
    /**
     * Create new operation using two numbers.
	 * 
	 * @param x first operand
	 * @param y second operand
     */
    public Operation(int x, int y) {
        this.x = x;
        this.y = y;
    }

    /**
     * Return the result of the operation
	 *
	 * @return multiplication result
     */
    public int getResult() {
        return x * y;
    }
}
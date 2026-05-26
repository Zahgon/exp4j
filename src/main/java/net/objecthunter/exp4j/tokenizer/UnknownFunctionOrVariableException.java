package net.objecthunter.exp4j.tokenizer;

/**
 * This exception is being thrown whenever {@link Tokenizer} finds unknown function or variable.
 *
 * @author Bartosz Firyn (sarxos)
 */
class UnknownFunctionOrVariableException extends IllegalArgumentException {

    /**
     * Serial version UID.
     */
    private static final long serialVersionUID = 1L;

    private final String message;

    private final String expression;

    private final String token;

    private final int position;

    public UnknownFunctionOrVariableException(String expression, int position, int length) {
        this.expression = expression;
        this.token = token(expression, position, length);
        this.position = position;
        this.message = "Unknown function or variable '" + token + "' at pos " + position + " in expression '" + expression + "'";
    }

    private static String token(String expression, int position, int length) {
        int len = expression.length();
        int end = position + length - 1;
        if (len < end) {
            end = len;
        }
        return expression.substring(position, end);
    }

    @Override
    public String getMessage() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @return Expression which contains unknown function or variable
     */
    public String getExpression() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @return The name of unknown function or variable
     */
    public String getToken() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @return The position of unknown function or variable
     */
    public int getPosition() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}

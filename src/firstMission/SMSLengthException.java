package firstMission;

/**
 * Custom unchecked exception thrown when an SMS message exceeds the maximum allowed character limit (160).
 */
public class SMSLengthException extends RuntimeException {
    public SMSLengthException(String message) {
        super(message);
    }
}

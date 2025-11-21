package firstMission;

import java.util.Date;

public class SMSMessage extends Message implements IDigital { 

 private final String recipientPhoneNumber; 
 private int remainingChars; 
 private static final int MAX_CHARS = 160; 
 
 // Custom unchecked exception (SMSLengthException) is in its own file now.

 // Helper method for phone number validation
 private void validatePhoneNumber(String phoneNumber) throws IllegalArgumentException {
     if (phoneNumber == null || !phoneNumber.matches("^\\+?[0-9\\s]{10,15}$")) {
         throw new IllegalArgumentException("Invalid recipient phone number format.");
     }
 }
 
 // *** NEW: Static helper method for content length validation (to be called inside super() parameters) ***
 private static String validateContentLength(String content) throws SMSLengthException {
     if (content != null && content.length() > MAX_CHARS) {
         throw new SMSLengthException("SMS content exceeds the " + MAX_CHARS + " character limit. Length: " + content.length());
     }
     return content; // Return content if validation passes
 }

 // Full constructor
 public SMSMessage(String sender, String content, Date sendDate, String recipientPhoneNumber) throws IllegalArgumentException, SMSLengthException {
     
     // 1. Call super constructor. We call validateContentLength inside the parameters
     //    to ensure validation happens before the Message class fields are set.
     //    If validation fails, the constructor throws the exception before super() returns.
     super(sender, validateContentLength(content), sendDate); 
     
     // 2. Validate and set recipientPhoneNumber
     validatePhoneNumber(recipientPhoneNumber);
     this.recipientPhoneNumber = recipientPhoneNumber;
     this.remainingChars = MAX_CHARS - this.content.length();
 }

 // Constructor without date
 public SMSMessage(String sender, String content, String recipientPhoneNumber) throws IllegalArgumentException, SMSLengthException {
     this(sender, content, new Date(), recipientPhoneNumber);
 }
 
 // Getters
 public String getRecipientPhoneNumber() {
     return recipientPhoneNumber;
 }
 
 public int getRemainingChars() {
     return remainingChars;
 }
 
 // Overridden setContent (The validation here remains clean as it's not a constructor)
 @Override
 public void setContent(String content) throws IllegalArgumentException {
     if (content != null && content.length() > MAX_CHARS) {
         throw new SMSLengthException("SMS content exceeds the " + MAX_CHARS + " character limit. Length: " + content.length());
     }
     super.setContent(content); 
     this.remainingChars = MAX_CHARS - this.content.length();
 }

 // Overridden toString method
 @Override
 public String toString() {
     return super.toString() +
            "\n  Type: SMS Message" +
            "\n  Recipient Phone: " + recipientPhoneNumber +
            "\n  Remaining Characters: " + remainingChars; 
 }

 // Implementation of the abstract generatePreview method
 @Override
 public String generatePreview() {
     String previewContent = this.content;
     if (previewContent.length() > 50) {
         previewContent = previewContent.substring(0, 50) + "...";
     }
     return "[SMS] To: " + recipientPhoneNumber + " | Content: " + previewContent;
 }

 // Implementation of the IDigital interface method
 @Override
 public String printCommunicationMethod() {
     return "Sent via Mobile Network";
 }
}
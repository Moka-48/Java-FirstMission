package firstMission;

import java.util.ArrayList;
import java.util.Date; 

public abstract class Message { // Abstract base class for all messages
    
    // Fields common to all messages (protected allows access to subclasses)
    protected String sender;
    protected String content;
    protected Date sendDate;
    
    // Additional shared field: Message ID (final because it should be set only once)
    protected final String messageId; 
    
    // static field for generating unique IDs
    private static int nextId = 1;

    // Private helper method to increment and format the ID
    private static String generateNextId() {
        return String.format("MSG-%04d", nextId++);
    }

    // Helper method for common data validation (sender and content cannot be empty)
    private void validateFields(String sender, String content) throws IllegalArgumentException {
        if (sender == null || sender.trim().isEmpty()) {
            throw new IllegalArgumentException("Sender name cannot be empty.");
        }
        if (content == null || content.trim().isEmpty()) {
            throw new IllegalArgumentException("Message content cannot be empty.");
        }
    }

    // Full constructor
    public Message(String sender, String content, Date sendDate) throws IllegalArgumentException {
        validateFields(sender, content); 
        
        this.sender = sender;
        this.content = content;
        this.sendDate = sendDate;
        this.messageId = generateNextId(); // Set the ID once
    }

    // Constructor without date (sets to current date)
    public Message(String sender, String content) throws IllegalArgumentException {
        this(sender, content, new Date()); 
    }
    
    // Getters and Setters

    public String getSender() {
        return sender;
    }

    public void setSender(String sender) throws IllegalArgumentException {
        if (sender == null || sender.trim().isEmpty()) {
            throw new IllegalArgumentException("Sender name cannot be empty.");
        }
        this.sender = sender;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) throws IllegalArgumentException {
        if (content == null || content.trim().isEmpty()) {
            throw new IllegalArgumentException("Message content cannot be empty.");
        }
        this.content = content;
    }

    public Date getSendDate() {
        return (Date) sendDate.clone(); // Defensive copy to prevent external modification
    }
    
    public String getMessageId() {
        return messageId; // No setter for final MessageId
    }

    // Overridden toString method
    @Override
    public String toString() {
        return "Message ID: " + messageId +
               "\n  Sender: " + sender + 
               "\n  Content: " + content +
               "\n  Date: " + getSendDate(); // Use the getter with defensive copy
    }
    
    // find method: searches for any of the words in the content
    public boolean find(ArrayList<String> searchWords) {
        if (searchWords == null || searchWords.isEmpty()) {
            return false;
        }
        String lowerCaseContent = this.content.toLowerCase();
        for (String word : searchWords) {
            // Check if the word (after converting to lowercase) exists in the message content
            if (lowerCaseContent.contains(word.toLowerCase())) { 
                return true;
            }
        }
        return false;
    }
    
    // Additional custom method: checks if the message is old (older than 30 days)
    public boolean isOld() {
        long thirtyDaysInMillis = 30L * 24 * 60 * 60 * 1000;
        return (new Date().getTime() - this.sendDate.getTime()) > thirtyDaysInMillis;
    }

    // Abstract method: must be implemented by subclasses to generate a short preview
    public abstract String generatePreview();
}
package firstMission;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class EmailMessage extends Message implements IDigital { // Implement IDigital
    
    private String subject; 
    private ArrayList<File> attachments; 

    // Helper method for subject validation
    private void validateEmailFields(String subject) throws IllegalArgumentException {
        if (subject == null || subject.trim().isEmpty()) {
            throw new IllegalArgumentException("Subject cannot be empty.");
        }
    }

    // Full constructor
    public EmailMessage(String sender, String content, Date sendDate, String subject, ArrayList<File> attachments) throws IllegalArgumentException {
        super(sender, content, sendDate); // Call superclass constructor
        validateEmailFields(subject);
        this.subject = subject;
        // Initializes attachments with a copy of the list or a new empty list
        this.attachments = (attachments != null) ? new ArrayList<>(attachments) : new ArrayList<>();
    }

    // Constructor without date (sets to current date and empty attachments)
    public EmailMessage(String sender, String content, String subject) throws IllegalArgumentException {
        this(sender, content, new Date(), subject, new ArrayList<>());
    }
    
    // Getters and Setters
    public String getSubject() {
        return subject;
    }

    public void setSubject(String subject) throws IllegalArgumentException {
        validateEmailFields(subject);
        this.subject = subject;
    }

    public List<File> getAttachments() {
        return new ArrayList<>(attachments); // Return a defensive copy of the list
    }

    // Method to add an attachment
    public void addAttachment(File attachment) {
        if (attachment != null) {
            this.attachments.add(attachment);
        }
    }

    // Method to remove ALL occurrences of an attachment
    public void removeAttachment(File fileToRemove) throws AttachmentException {
        boolean removed = false;
        // Loop backward or adjust index after removal
        for (int i = 0; i < this.attachments.size(); i++) {
            if (this.attachments.get(i).equals(fileToRemove)) {
                this.attachments.remove(i);
                i--; // Adjust index after removal
                removed = true;
            }
        }
        
        if (!removed) {
            throw new AttachmentException("File " + fileToRemove.getFileName() + " not found in attachments.");
        }
    }

    // Overridden toString method
    @Override
    public String toString() {
        StringBuilder attachmentList = new StringBuilder();
        if (attachments.isEmpty()) {
            attachmentList.append("None");
        } else {
            for (File f : attachments) {
                attachmentList.append("\n    - ").append(f.toString());
            }
        }
        
        return super.toString() +
               "\n  Type: Email Message" +
               "\n  Subject: " + subject +
               "\n  Attachments: " + attachmentList.toString();
    }

    // Implementation of the abstract generatePreview method
    @Override
    public String generatePreview() {
        return "[Email] Subject: " + this.subject + " | From: " + this.sender;
    }

    // Implementation of the IDigital interface method
    @Override
    public String printCommunicationMethod() {
        return "Sent via Email Server";
    }
}
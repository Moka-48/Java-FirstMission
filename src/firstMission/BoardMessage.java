package firstMission;

import java.util.Date;

public class BoardMessage extends Message {
    private PriorityType priority; 
    private String boardName;

    // Helper method for board name validation
    private void validateBoardFields(String boardName) throws IllegalArgumentException {
        if (boardName == null || boardName.trim().isEmpty()) {
            throw new IllegalArgumentException("Board Name cannot be empty.");
        }
    }

    // Full constructor
    public BoardMessage(String sender, String content, Date sendDate, PriorityType priority, String boardName) throws IllegalArgumentException {
        super(sender, content, sendDate); 
        validateBoardFields(boardName);
        this.priority = priority;
        this.boardName = boardName;
    }

    // Constructor with default priority (REGULAR) and current date
    public BoardMessage(String sender, String content, String boardName) throws IllegalArgumentException {
        // Calls the full constructor and sets default values (REGULAR priority and current Date)
        this(sender, content, new Date(), PriorityType.REGULAR, boardName); 
    }
    
    // Getters and Setters
    public PriorityType getPriority() {
        return priority;
    }

    public void setPriority(PriorityType priority) {
        this.priority = priority;
    }
    
    public String getBoardName() {
        return boardName;
    }

    public void setBoardName(String boardName) throws IllegalArgumentException {
        validateBoardFields(boardName);
        this.boardName = boardName;
    }

    // Overridden toString method for full message details
    @Override
    public String toString() {
        return super.toString() +
               "\n  Type: Board Message" +
               "\n  Board Name: " + boardName +
               "\n  Priority: " + priority;
    }
    
    // Implementation of the abstract method to generate a short preview
    @Override
    public String generatePreview() {
        String previewContent = this.content;
        if (previewContent.length() > 15) {
            previewContent = previewContent.substring(0, 15) + "...";
        }
        return "[Board] " + this.sender + ": " + previewContent;
    }
    
    // Additional custom method: checks if the message is high priority
    public boolean isHighPriority() {
        return this.priority == PriorityType.URGENT || this.priority == PriorityType.CRITICAL;
    }
}

package firstMission;

import java.util.ArrayList;
import java.util.Date;
import java.util.InputMismatchException;
import java.util.List;
import java.util.Scanner;

public class Main {
    private List<Message> messageArchive; // Dynamic array to store all messages
    private Scanner scanner;

    public Main() {
        this.messageArchive = new ArrayList<>();
        this.scanner = new Scanner(System.in);
        initializeArchive(); 
    }
    
    // Method to initialize the message archive with sample data
    private void initializeArchive() {
        try {
            messageArchive.add(new BoardMessage("Dana", "Important update regarding the project timeline and milestones. Please read carefully.", new Date(), PriorityType.URGENT, "Project Board"));
            messageArchive.add(new BoardMessage("Noam", "Meeting cancelled for today, will be rescheduled next week.", "HR Board"));
            
            ArrayList<File> files1 = new ArrayList<>();
            files1.add(new File("Report.pdf", "PDF"));
            files1.add(new File("Image1.jpg", "JPG"));
            messageArchive.add(new EmailMessage("Avi", "Attached are the final project documents for review.", new Date(), "Final Project Documents", files1));
            messageArchive.add(new EmailMessage("Shira", "Quick question about the new policy.", "Policy Inquiry"));

            messageArchive.add(new SMSMessage("Service", "Your account balance is low. Please recharge soon.", "+972501234567"));
            messageArchive.add(new SMSMessage("BankAlert", "Transaction of 500 NIS approved.", new Date(), "+972509876543"));
            
        } catch (IllegalArgumentException | SMSLengthException e) {
            System.err.println("Error during initialization: " + e.getMessage());
        }
    }
        
    public void start() {
        int choice = -1;
        do {
            printMenu();
            try {
                System.out.print("Enter your choice: ");
                choice = scanner.nextInt();
                scanner.nextLine(); // Consume the newline
                
                switch (choice) {
                    case 1: addMessage(); break; 
                    case 2: deleteMessage(); break; 
                    case 3: printAllMessages(); break; 
                    case 4: countMessagesWithWords(); break; 
                    case 5: printDigitalMessages(); break; 
                    case 6: printOldMessages(); break; 
                    case 0: System.out.println("Exiting system. Goodbye!"); break;
                    default: System.out.println("Invalid choice. Try again.");
                }
            } catch (InputMismatchException e) {
                System.out.println("Invalid input. Please enter a number.");
                scanner.nextLine(); // Consume the invalid input
                choice = -1;
            } catch (Exception e) {
                System.err.println("An unexpected error occurred: " + e.getMessage());
            }
        } while (choice != 0);
    }
    
    private void printMenu() {
        System.out.println("\n--- Messaging System Menu ---");
        System.out.println("1. Add a new message");
        System.out.println("2. Delete a message");
        System.out.println("3. Print all messages");
        System.out.println("4. Count messages containing specific words in content");
        System.out.println("5. Print only digital messages");
        System.out.println("6. Print old messages (over 30 days old)");
        System.out.println("0. Exit");
        System.out.println("-----------------------------");
    }

    // Method 3: Print all messages
    private void printAllMessages() {
        if (messageArchive.isEmpty()) {
            System.out.println("The archive is empty.");
            return;
        }
        System.out.println("\n--- All Messages in Archive ---");
        for (Message msg : messageArchive) {
            // Use generatePreview for a short display
            System.out.println(msg.getMessageId() + " - " + msg.generatePreview()); 
            System.out.println(msg.toString()); // Use toString for the full display
            System.out.println("---");
        }
    }
    
    // Method 4: Count messages containing words
    private void countMessagesWithWords() {
        System.out.print("Enter words to search for (separated by comma): ");
        String wordsInput = scanner.nextLine();
        String[] wordsArray = wordsInput.split(",");
        
        ArrayList<String> searchList = new ArrayList<>();
        for (String word : wordsArray) {
            searchList.add(word.trim());
        }
        
        int count = 0;
        for (Message msg : messageArchive) {
            if (msg.find(searchList)) { // Use find method from Message class
                count++;
            }
        }
        
        System.out.println("Found " + count + " message(s) containing at least one of the words.");
    }

    // Method 5: Print digital messages
    private void printDigitalMessages() {
        System.out.println("\n--- Digital Messages ---");
        boolean found = false;
        for (Message msg : messageArchive) {
            if (msg instanceof IDigital) { // Check for IDigital interface implementation
                IDigital digitalMsg = (IDigital) msg;
                System.out.println(msg.getMessageId() + " - " + msg.generatePreview());
                // Use the interface method
                System.out.println("  Communication Method: " + digitalMsg.printCommunicationMethod()); 
                System.out.println("---");
                found = true;
            }
        }
        if (!found) {
            System.out.println("No digital messages found.");
        }
    }
    
    // Method 2: Delete message
    private void deleteMessage() {
        System.out.print("Enter Message ID to delete (e.g., MSG-0001): ");
        String idToDelete = scanner.nextLine().trim();

        // Loop to find and delete the message
        for (int i = 0; i < messageArchive.size(); i++) {
            if (messageArchive.get(i).getMessageId().equalsIgnoreCase(idToDelete)) {
                System.out.println("Message deleted successfully: " + messageArchive.get(i).generatePreview());
                messageArchive.remove(i);
                return;
            }
        }
        System.out.println("Error: Message with ID " + idToDelete + " not found.");
    }
    
    // Method 1: Add message
    private void addMessage() {
        System.out.println("\n--- Add New Message ---");
        System.out.println("1. Board Message");
        System.out.println("2. Email Message");
        System.out.println("3. SMS Message");
        System.out.print("Select message type: ");
        int typeChoice = scanner.nextInt();
        scanner.nextLine();
        
        System.out.print("Enter Sender Name: ");
        String sender = scanner.nextLine();
        System.out.print("Enter Message Content: ");
        String content = scanner.nextLine();

        try {
            Message newMessage = null;
            switch (typeChoice) {
                case 1:
                    System.out.print("Enter Board Name: ");
                    String boardName = scanner.nextLine();
                    newMessage = new BoardMessage(sender, content, boardName);
                    break;
                case 2:
                    System.out.print("Enter Email Subject: ");
                    String subject = scanner.nextLine();
                    // For simplicity, a message without attachments is added
                    newMessage = new EmailMessage(sender, content, subject);
                    break;
                case 3:
                    System.out.print("Enter Recipient Phone Number: ");
                    String phone = scanner.nextLine();
                    newMessage = new SMSMessage(sender, content, phone);
                    break;
                default:
                    System.out.println("Invalid message type.");
                    return;
            }
            
            if (newMessage != null) {
                messageArchive.add(newMessage);
                System.out.println("Message added successfully! ID: " + newMessage.getMessageId());
            }

        } catch (IllegalArgumentException | SMSLengthException e) {
            System.err.println("Failed to add message due to validation error: " + e.getMessage());
        }
    }

    // Method 6: Print old messages (over 30 days old)
    private void printOldMessages() {
        System.out.println("\n--- Old Messages (Over 30 Days) ---");
        boolean found = false;
        for (Message msg : messageArchive) {
            if (msg.isOld()) { // Use the isOld() method from Message class
                System.out.println(msg.getMessageId() + " - " + msg.generatePreview());
                System.out.println("  Sent Date: " + msg.getSendDate());
                System.out.println("---");
                found = true;
            }
        }
        if (!found) {
            System.out.println("No old messages found.");
        }
    }

    public static void main(String[] args) {
        new Main().start();
    }
}
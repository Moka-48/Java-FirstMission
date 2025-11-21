package firstMission;

import java.util.Objects; 

public class File {
    private String fileName; 
    private String fileType; 
    
    // Constructor accepting all fields
    public File(String fileName, String fileType) throws IllegalArgumentException {
        // Validation check before assignment
        if (fileName == null || fileName.trim().isEmpty()) {
            throw new IllegalArgumentException("File name cannot be empty.");
        }
        if (fileType == null || fileType.trim().isEmpty()) {
            throw new IllegalArgumentException("File type cannot be empty.");
        }
        
        this.fileName = fileName;
        this.fileType = fileType;
    }
    
    // Getters
    public String getFileName() {
        return fileName;
    }

    // Setter for fileName with validation
    public void setFileName(String fileName) throws IllegalArgumentException {
        if (fileName == null || fileName.trim().isEmpty()) {
            throw new IllegalArgumentException("File name cannot be empty.");
        }
        this.fileName = fileName;
    }

    public String getFileType() {
        return fileType;
    }

    // Overridden toString method
    @Override
    public String toString() {
        return "File [Name: " + fileName + ", Type: " + fileType + "]";
    }
    
    // Overridden equals for correct comparison based on content
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        File file = (File) o;
        return Objects.equals(fileName, file.fileName) &&
               Objects.equals(fileType, file.fileType);
    }

    @Override
    public int hashCode() {
        return Objects.hash(fileName, fileType);
    }
}
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class User {
    private String userId;
    private String name;
    private String email;
    private List<BorrowRecord> borrowingHistory;
    private List<String> currentlyBorrowed;
    
    public User(String userId, String name, String email) {
        this.userId = userId;
        this.name = name;
        this.email = email;
        this.borrowingHistory = new ArrayList<>();
        this.currentlyBorrowed = new ArrayList<>();
    }
    
    public String getUserId() {
        return userId;
    }
    
    public String getName() {
        return name;
    }
    
    public String getEmail() {
        return email;
    }
    
    public List<BorrowRecord> getBorrowingHistory() {
        return borrowingHistory;
    }
    
    public List<String> getCurrentlyBorrowed() {
        return currentlyBorrowed;
    }
    
    public void addBorrowRecord(BorrowRecord record) {
        borrowingHistory.add(record);
        currentlyBorrowed.add(record.getIsbn());
    }
    
    public void returnBook(String isbn) {
        currentlyBorrowed.remove(isbn);
    }
    
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        User user = (User) o;
        return Objects.equals(userId, user.userId);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(userId);
    }
    
    @Override
    public String toString() {
        return String.format("User ID: %s | Name: %s | Email: %s | Books Borrowed: %d", 
                           userId, name, email, currentlyBorrowed.size());
    }
}

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class BorrowRecord {
    private String userId;
    private String isbn;
    private LocalDateTime borrowDate;
    private LocalDateTime returnDate;
    
    public BorrowRecord(String userId, String isbn) {
        this.userId = userId;
        this.isbn = isbn;
        this.borrowDate = LocalDateTime.now();
        this.returnDate = null;
    }
    
    public String getUserId() {
        return userId;
    }
    
    public String getIsbn() {
        return isbn;
    }
    
    public LocalDateTime getBorrowDate() {
        return borrowDate;
    }
    
    public LocalDateTime getReturnDate() {
        return returnDate;
    }
    
    public void setReturnDate(LocalDateTime returnDate) {
        this.returnDate = returnDate;
    }
    
    public boolean isReturned() {
        return returnDate != null;
    }
    
    @Override
    public String toString() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
        String borrowed = borrowDate.format(formatter);
        String returned = returnDate != null ? returnDate.format(formatter) : "Not yet returned";
        return String.format("ISBN: %s | Borrowed: %s | Returned: %s", 
                           isbn, borrowed, returned);
    }
}

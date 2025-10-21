import java.util.*;
import java.util.stream.Collectors;
import java.time.LocalDateTime;

public class LibraryManager {
    private Map<String, Book> books;
    private Map<String, User> users;
    private List<BorrowRecord> allRecords;
    
    public LibraryManager() {
        this.books = new HashMap<>();
        this.users = new HashMap<>();
        this.allRecords = new ArrayList<>();
    }
    
    public boolean addBook(String isbn, String title, String author, String genre) {
        if (books.containsKey(isbn)) {
            return false;
        }
        books.put(isbn, new Book(isbn, title, author, genre));
        return true;
    }
    
    public boolean registerUser(String userId, String name, String email) {
        if (users.containsKey(userId)) {
            return false;
        }
        users.put(userId, new User(userId, name, email));
        return true;
    }
    
    public List<Book> searchBooksByTitle(String keyword) {
        return books.values().stream()
                .filter(book -> book.getTitle().toLowerCase().contains(keyword.toLowerCase()))
                .collect(Collectors.toList());
    }
    
    public List<Book> searchBooksByAuthor(String keyword) {
        return books.values().stream()
                .filter(book -> book.getAuthor().toLowerCase().contains(keyword.toLowerCase()))
                .collect(Collectors.toList());
    }
    
    public Book getBookByIsbn(String isbn) {
        return books.get(isbn);
    }
    
    public User getUserById(String userId) {
        return users.get(userId);
    }
    
    public List<Book> getAllBooks() {
        return new ArrayList<>(books.values());
    }
    
    public List<Book> getAvailableBooks() {
        return books.values().stream()
                .filter(Book::isAvailable)
                .collect(Collectors.toList());
    }
    
    public List<User> getAllUsers() {
        return new ArrayList<>(users.values());
    }
    
    public boolean issueBook(String userId, String isbn) {
        User user = users.get(userId);
        Book book = books.get(isbn);
        
        if (user == null) {
            System.out.println("Error: User not found.");
            return false;
        }
        
        if (book == null) {
            System.out.println("Error: Book not found.");
            return false;
        }
        
        if (!book.isAvailable()) {
            System.out.println("Error: Book is currently borrowed.");
            return false;
        }
        
        BorrowRecord record = new BorrowRecord(userId, isbn);
        user.addBorrowRecord(record);
        allRecords.add(record);
        book.setAvailable(false);
        
        System.out.println("Book issued successfully!");
        System.out.println("User: " + user.getName());
        System.out.println("Book: " + book.getTitle());
        return true;
    }
    
    public boolean returnBook(String userId, String isbn) {
        User user = users.get(userId);
        Book book = books.get(isbn);
        
        if (user == null) {
            System.out.println("Error: User not found.");
            return false;
        }
        
        if (book == null) {
            System.out.println("Error: Book not found.");
            return false;
        }
        
        if (!user.getCurrentlyBorrowed().contains(isbn)) {
            System.out.println("Error: This user has not borrowed this book.");
            return false;
        }
        
        for (BorrowRecord record : user.getBorrowingHistory()) {
            if (record.getIsbn().equals(isbn) && !record.isReturned()) {
                record.setReturnDate(LocalDateTime.now());
                break;
            }
        }
        
        user.returnBook(isbn);
        book.setAvailable(true);
        
        System.out.println("Book returned successfully!");
        System.out.println("User: " + user.getName());
        System.out.println("Book: " + book.getTitle());
        return true;
    }
    
    public void displayUserBorrowingHistory(String userId) {
        User user = users.get(userId);
        
        if (user == null) {
            System.out.println("Error: User not found.");
            return;
        }
        
        System.out.println("\n=== Borrowing History for " + user.getName() + " ===");
        
        if (user.getBorrowingHistory().isEmpty()) {
            System.out.println("No borrowing history.");
            return;
        }
        
        for (BorrowRecord record : user.getBorrowingHistory()) {
            Book book = books.get(record.getIsbn());
            System.out.println(book.getTitle() + " - " + record);
        }
    }
    
    public List<Book> getRecommendations(String userId) {
        User user = users.get(userId);
        
        if (user == null || user.getBorrowingHistory().isEmpty()) {
            return getAvailableBooks().stream().limit(5).collect(Collectors.toList());
        }
        
        Map<String, Integer> genreFrequency = new HashMap<>();
        Map<String, Integer> authorFrequency = new HashMap<>();
        
        for (BorrowRecord record : user.getBorrowingHistory()) {
            Book book = books.get(record.getIsbn());
            genreFrequency.put(book.getGenre(), genreFrequency.getOrDefault(book.getGenre(), 0) + 1);
            authorFrequency.put(book.getAuthor(), authorFrequency.getOrDefault(book.getAuthor(), 0) + 1);
        }
        
        List<Book> recommendations = new ArrayList<>();
        
        for (Book book : books.values()) {
            if (book.isAvailable() && !user.getCurrentlyBorrowed().contains(book.getIsbn())) {
                boolean alreadyRead = user.getBorrowingHistory().stream()
                        .anyMatch(record -> record.getIsbn().equals(book.getIsbn()));
                
                if (!alreadyRead) {
                    recommendations.add(book);
                }
            }
        }
        
        recommendations.sort((b1, b2) -> {
            int score1 = genreFrequency.getOrDefault(b1.getGenre(), 0) * 2 + 
                        authorFrequency.getOrDefault(b1.getAuthor(), 0);
            int score2 = genreFrequency.getOrDefault(b2.getGenre(), 0) * 2 + 
                        authorFrequency.getOrDefault(b2.getAuthor(), 0);
            return Integer.compare(score2, score1);
        });
        
        return recommendations.stream().limit(5).collect(Collectors.toList());
    }
}

import java.util.List;
import java.util.Scanner;

public class LibraryBot {
    private LibraryManager library;
    private Scanner scanner;
    
    public LibraryBot() {
        this.library = new LibraryManager();
        this.scanner = new Scanner(System.in);
        initializeSampleData();
    }
    
    private void initializeSampleData() {
        library.addBook("978-0-13-468599-1", "Clean Code", "Robert C. Martin", "Programming");
        library.addBook("978-0-201-63361-0", "Design Patterns", "Gang of Four", "Programming");
        library.addBook("978-0-13-235088-4", "Clean Architecture", "Robert C. Martin", "Programming");
        library.addBook("978-0-321-12742-6", "Domain-Driven Design", "Eric Evans", "Programming");
        library.addBook("978-0-13-110362-7", "The Pragmatic Programmer", "Andrew Hunt", "Programming");
        library.addBook("978-0-06-112008-4", "To Kill a Mockingbird", "Harper Lee", "Fiction");
        library.addBook("978-0-7432-7356-5", "1984", "George Orwell", "Fiction");
        library.addBook("978-0-14-017739-8", "Of Mice and Men", "John Steinbeck", "Fiction");
        library.addBook("978-0-679-73402-8", "The Catcher in the Rye", "J.D. Salinger", "Fiction");
        library.addBook("978-0-14-303943-3", "The Grapes of Wrath", "John Steinbeck", "Fiction");
        
        library.registerUser("U001", "Alice Johnson", "alice@email.com");
        library.registerUser("U002", "Bob Smith", "bob@email.com");
        library.registerUser("U003", "Carol Williams", "carol@email.com");
    }
    
    public void start() {
        System.out.println("\n╔════════════════════════════════════════╗");
        System.out.println("║   Welcome to Smart Library Bot!       ║");
        System.out.println("╚════════════════════════════════════════╝");
        
        while (true) {
            displayMenu();
            String choice = scanner.nextLine().trim();
            
            if (choice.equals("0")) {
                System.out.println("\nThank you for using Smart Library Bot. Goodbye!");
                break;
            }
            
            handleMenuChoice(choice);
        }
        
        scanner.close();
    }
    
    private void displayMenu() {
        System.out.println("\n════════════════════════════════════════");
        System.out.println("            MAIN MENU");
        System.out.println("════════════════════════════════════════");
        System.out.println("1. Add Book");
        System.out.println("2. View All Books");
        System.out.println("3. View Available Books");
        System.out.println("4. Search Books by Title");
        System.out.println("5. Search Books by Author");
        System.out.println("6. Register User");
        System.out.println("7. View All Users");
        System.out.println("8. Issue Book");
        System.out.println("9. Return Book");
        System.out.println("10. View Borrowing History");
        System.out.println("11. Get Book Recommendations");
        System.out.println("0. Exit");
        System.out.println("════════════════════════════════════════");
        System.out.print("Enter your choice: ");
    }
    
    private void handleMenuChoice(String choice) {
        System.out.println();
        
        switch (choice) {
            case "1":
                addBook();
                break;
            case "2":
                viewAllBooks();
                break;
            case "3":
                viewAvailableBooks();
                break;
            case "4":
                searchBooksByTitle();
                break;
            case "5":
                searchBooksByAuthor();
                break;
            case "6":
                registerUser();
                break;
            case "7":
                viewAllUsers();
                break;
            case "8":
                issueBook();
                break;
            case "9":
                returnBook();
                break;
            case "10":
                viewBorrowingHistory();
                break;
            case "11":
                getRecommendations();
                break;
            default:
                System.out.println("Invalid choice. Please try again.");
        }
    }
    
    private void addBook() {
        System.out.println("--- Add New Book ---");
        System.out.print("Enter ISBN: ");
        String isbn = scanner.nextLine().trim();
        System.out.print("Enter Title: ");
        String title = scanner.nextLine().trim();
        System.out.print("Enter Author: ");
        String author = scanner.nextLine().trim();
        System.out.print("Enter Genre: ");
        String genre = scanner.nextLine().trim();
        
        if (library.addBook(isbn, title, author, genre)) {
            System.out.println("✓ Book added successfully!");
        } else {
            System.out.println("✗ Book with this ISBN already exists.");
        }
    }
    
    private void viewAllBooks() {
        List<Book> books = library.getAllBooks();
        
        System.out.println("--- All Books in Library ---");
        if (books.isEmpty()) {
            System.out.println("No books in the library.");
            return;
        }
        
        System.out.println("Total Books: " + books.size());
        System.out.println();
        for (Book book : books) {
            System.out.println(book);
        }
    }
    
    private void viewAvailableBooks() {
        List<Book> books = library.getAvailableBooks();
        
        System.out.println("--- Available Books ---");
        if (books.isEmpty()) {
            System.out.println("No books available.");
            return;
        }
        
        System.out.println("Available Books: " + books.size());
        System.out.println();
        for (Book book : books) {
            System.out.println(book);
        }
    }
    
    private void searchBooksByTitle() {
        System.out.print("Enter title keyword: ");
        String keyword = scanner.nextLine().trim();
        
        List<Book> books = library.searchBooksByTitle(keyword);
        
        System.out.println("\n--- Search Results ---");
        if (books.isEmpty()) {
            System.out.println("No books found matching '" + keyword + "'");
            return;
        }
        
        System.out.println("Found " + books.size() + " book(s):");
        System.out.println();
        for (Book book : books) {
            System.out.println(book);
        }
    }
    
    private void searchBooksByAuthor() {
        System.out.print("Enter author keyword: ");
        String keyword = scanner.nextLine().trim();
        
        List<Book> books = library.searchBooksByAuthor(keyword);
        
        System.out.println("\n--- Search Results ---");
        if (books.isEmpty()) {
            System.out.println("No books found by author matching '" + keyword + "'");
            return;
        }
        
        System.out.println("Found " + books.size() + " book(s):");
        System.out.println();
        for (Book book : books) {
            System.out.println(book);
        }
    }
    
    private void registerUser() {
        System.out.println("--- Register New User ---");
        System.out.print("Enter User ID: ");
        String userId = scanner.nextLine().trim();
        System.out.print("Enter Name: ");
        String name = scanner.nextLine().trim();
        System.out.print("Enter Email: ");
        String email = scanner.nextLine().trim();
        
        if (library.registerUser(userId, name, email)) {
            System.out.println("✓ User registered successfully!");
        } else {
            System.out.println("✗ User with this ID already exists.");
        }
    }
    
    private void viewAllUsers() {
        List<User> users = library.getAllUsers();
        
        System.out.println("--- All Registered Users ---");
        if (users.isEmpty()) {
            System.out.println("No users registered.");
            return;
        }
        
        System.out.println("Total Users: " + users.size());
        System.out.println();
        for (User user : users) {
            System.out.println(user);
        }
    }
    
    private void issueBook() {
        System.out.println("--- Issue Book ---");
        System.out.print("Enter User ID: ");
        String userId = scanner.nextLine().trim();
        System.out.print("Enter Book ISBN: ");
        String isbn = scanner.nextLine().trim();
        
        library.issueBook(userId, isbn);
    }
    
    private void returnBook() {
        System.out.println("--- Return Book ---");
        System.out.print("Enter User ID: ");
        String userId = scanner.nextLine().trim();
        System.out.print("Enter Book ISBN: ");
        String isbn = scanner.nextLine().trim();
        
        library.returnBook(userId, isbn);
    }
    
    private void viewBorrowingHistory() {
        System.out.print("Enter User ID: ");
        String userId = scanner.nextLine().trim();
        
        library.displayUserBorrowingHistory(userId);
    }
    
    private void getRecommendations() {
        System.out.print("Enter User ID: ");
        String userId = scanner.nextLine().trim();
        
        List<Book> recommendations = library.getRecommendations(userId);
        
        System.out.println("\n--- Recommended Books ---");
        if (recommendations.isEmpty()) {
            System.out.println("No recommendations available.");
            return;
        }
        
        System.out.println("Based on your borrowing history, we recommend:");
        System.out.println();
        for (int i = 0; i < recommendations.size(); i++) {
            System.out.println((i + 1) + ". " + recommendations.get(i));
        }
    }
    
    public static void main(String[] args) {
        LibraryBot bot = new LibraryBot();
        bot.start();
    }
}

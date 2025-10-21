# Smart Library Bot

**Last Updated:** October 21, 2025

## Overview
A comprehensive library management system built in Java that manages books, users, and borrowing activities efficiently. The system provides a command-line interface for library operations including book management, user registration, borrowing/returning books, and personalized book recommendations based on user history.

## Project Purpose
This Smart Library Bot enables efficient library management with:
- Book inventory management and search capabilities
- User registration and tracking
- Borrowing and return workflow with availability tracking
- Borrowing history for all users
- AI-powered book recommendations based on user preferences and history

## Features

### Core Features
1. **Book Management**
   - Add new books with ISBN, title, author, and genre
   - View all books in the library
   - View only available books
   - Search books by title (case-insensitive)
   - Search books by author (case-insensitive)
   - Real-time availability tracking

2. **User Management**
   - Register new users with unique IDs
   - View all registered users
   - Track books currently borrowed by each user
   - Maintain complete borrowing history

3. **Borrowing System**
   - Issue books to registered users
   - Automatic availability updates
   - Return books with timestamp tracking
   - Prevent borrowing unavailable books
   - Validate user and book existence

4. **Borrowing History**
   - Track all borrowing activities
   - Record borrow and return timestamps
   - View complete user history

5. **Recommendation Engine**
   - Smart recommendations based on user's borrowing history
   - Genre-based preference analysis (weighted 2x)
   - Author-based preference analysis
   - Filters out already-read books
   - Returns top 5 recommendations

## Project Architecture

### Structure
```
smart-library-bot/
├── src/
│   ├── Book.java             # Book model with ISBN, title, author, genre, availability
│   ├── User.java             # User model with ID, name, email, borrowing records
│   ├── BorrowRecord.java     # Record model for tracking borrows/returns
│   ├── LibraryManager.java   # Core business logic and operations
│   └── LibraryBot.java       # CLI interface and main application
├── .gitignore               # Java-specific gitignore
└── replit.md               # This documentation file
```

### Class Design

**Book**
- Properties: ISBN (unique identifier), title, author, genre, availability status
- Methods: Getters, setters, equals/hashCode, toString

**User**
- Properties: User ID (unique), name, email, borrowing history, currently borrowed books
- Methods: Add borrow record, return book, getters

**BorrowRecord**
- Properties: User ID, book ISBN, borrow date, return date
- Methods: Track borrowing timestamps, return status

**LibraryManager**
- Manages all library operations
- In-memory storage using HashMaps and Lists
- Methods: CRUD operations for books and users, search, issue/return, recommendations

**LibraryBot**
- CLI interface
- Menu-driven interaction
- Pre-loaded sample data for testing

## Sample Data
The system initializes with 10 sample books:
- 5 Programming books (Clean Code, Design Patterns, Clean Architecture, Domain-Driven Design, The Pragmatic Programmer)
- 5 Fiction books (To Kill a Mockingbird, 1984, Of Mice and Men, The Catcher in the Rye, The Grapes of Wrath)

And 3 sample users:
- Alice Johnson (U001)
- Bob Smith (U002)
- Carol Williams (U003)

## Usage

### Running the Application
The application runs automatically via the workflow. Use the interactive menu to:
1. Add books to the library
2. View and search the catalog
3. Register new users
4. Issue books to users
5. Return borrowed books
6. View borrowing history
7. Get personalized recommendations

### Example Workflow
1. Register a new user (or use sample users)
2. View available books
3. Issue a book to the user
4. View the user's borrowing history
5. Return the book
6. Get recommendations based on borrowing patterns

## Technical Details

### Technology Stack
- **Language:** Java (GraalVM 22.3)
- **Storage:** In-memory (HashMap, ArrayList)
- **Interface:** Command-line (Scanner)
- **Date/Time:** Java 8+ LocalDateTime API

### Key Design Decisions
- **In-memory storage:** Fast operations, suitable for MVP without external dependencies
- **HashMap for books/users:** O(1) lookup by ISBN/User ID
- **Immutable timestamps:** Using LocalDateTime for accurate tracking
- **Recommendation algorithm:** Weighted scoring (genre 2x, author 1x) for better personalization

### Compilation & Execution
```bash
# Compile all Java files
cd src && javac *.java

# Run the application
java LibraryBot
```

## Future Enhancements
1. **Persistent Storage**
   - File-based serialization
   - Database integration (PostgreSQL)

2. **Advanced Features**
   - Due date tracking and overdue notifications
   - Fine calculation for late returns
   - Book reservation system
   - User borrowing limits
   - Multiple book copies support

3. **Enhanced Recommendations**
   - Collaborative filtering (users with similar tastes)
   - Popular books section
   - New arrivals highlighting

4. **User Interface**
   - GUI (JavaFX/Swing)
   - Web interface
   - REST API

## Recent Changes
- **October 21, 2025:** Initial implementation with all core features
  - Created Book, User, and BorrowRecord models
  - Implemented LibraryManager with full CRUD operations
  - Built recommendation engine with genre/author weighting
  - Created interactive CLI interface
  - Added sample data for testing
  - Configured workflow for easy execution

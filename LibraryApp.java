
import java.util.*;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

// ---------------- BOOK CLASS ----------------
class Book {
    private int id;
    private String title;
    private String author;
    private String category;
    private boolean available;

    public Book(int id, String title, String author, String category) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.category = category;
        this.available = true;
    }

    public int getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public String getCategory() {
        return category;
    }

    public boolean isAvailable() {
        return available;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }

    public void display() {
        System.out.printf("%-6d %-22s %-20s %-15s %-12s%n",
                id, title, author, category,
                available ? "Available" : "Issued");
    }
}

// ---------------- MEMBER CLASS ----------------
class Member {
    private int id;
    private String name;
    private String email;

    public Member(int id, String name, String email) {
        this.id = id;
        this.name = name;
        this.email = email;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void display() {
        System.out.printf("%-8d %-25s %-30s%n",
                id, name, email);
    }
}

// ---------------- LOAN CLASS ----------------
class Loan {
    private int loanId;
    private int bookId;
    private int memberId;
    private LocalDate issueDate;
    private LocalDate dueDate;
    private LocalDate returnDate;

    public Loan(int loanId, int bookId, int memberId) {
        this.loanId = loanId;
        this.bookId = bookId;
        this.memberId = memberId;
        this.issueDate = LocalDate.now();
        this.dueDate = issueDate.plusDays(14);
        this.returnDate = null;
    }

    public int getLoanId() {
        return loanId;
    }

    public int getBookId() {
        return bookId;
    }

    public int getMemberId() {
        return memberId;
    }

    public LocalDate getDueDate() {
        return dueDate;
    }

    public boolean isActive() {
        return returnDate == null;
    }

    public double returnBook() {
        returnDate = LocalDate.now();

        long overdueDays = Math.max(
                0, ChronoUnit.DAYS.between(dueDate, returnDate)
        );

        return overdueDays * 5.0;
    }

    public void display() {
        System.out.printf(
            "Loan ID: %d | Book ID: %d | Member ID: %d | Issue: %s | Due: %s | Status: %s%n",
            loanId, bookId, memberId, issueDate, dueDate,
            isActive() ? "Active" : "Returned"
        );
    }
}

// ---------------- LIBRARY APPLICATION ----------------
public class LibraryApp {

    private Map<Integer, Book> books = new HashMap<>();
    private Map<Integer, Member> members = new HashMap<>();
    private Map<Integer, Loan> loans = new HashMap<>();

    private int nextBookId = 101;
    private int nextMemberId = 1;
    private int nextLoanId = 1;

    private static final int MAX_BOOKS_PER_MEMBER = 3;
    private static final double FINE_PER_DAY = 5.0;

    private Scanner sc = new Scanner(System.in);

    // Add a new book
    public void addBook() {
        System.out.print("Enter book title: ");
        String title = sc.nextLine().trim();

        System.out.print("Enter author name: ");
        String author = sc.nextLine().trim();

        System.out.print("Enter category: ");
        String category = sc.nextLine().trim();

        if (title.isEmpty() || author.isEmpty() || category.isEmpty()) {
            System.out.println("All fields are required.");
            return;
        }

        Book book = new Book(nextBookId++, title, author, category);
        books.put(book.getId(), book);

        System.out.println("Book added successfully!");
        System.out.println("Assigned Book ID: " + book.getId());
    }

    // Register a member
    public void registerMember() {
        System.out.print("Enter member name: ");
        String name = sc.nextLine().trim();

        System.out.print("Enter email: ");
        String email = sc.nextLine().trim();

        if (name.isEmpty() || email.isEmpty()) {
            System.out.println("Name and email are required.");
            return;
        }

        Member member = new Member(nextMemberId++, name, email);
        members.put(member.getId(), member);

        System.out.println("Member registered successfully!");
        System.out.println("Member ID: " + member.getId());
    }

    // Display all books
    public void displayBooks() {
        if (books.isEmpty()) {
            System.out.println("No books available.");
            return;
        }

        System.out.printf("%-6s %-22s %-20s %-15s %-12s%n",
                "ID", "TITLE", "AUTHOR", "CATEGORY", "STATUS");

        System.out.println("--------------------------------------------------------------------------");

        for (Book book : books.values()) {
            book.display();
        }
    }

    // Display all members
    public void displayMembers() {
        if (members.isEmpty()) {
            System.out.println("No registered members.");
            return;
        }

        System.out.printf("%-8s %-25s %-30s%n",
                "ID", "NAME", "EMAIL");

        for (Member member : members.values()) {
            member.display();
        }
    }

    // Count active loans of a member
    private int countActiveLoans(int memberId) {
        int count = 0;

        for (Loan loan : loans.values()) {
            if (loan.getMemberId() == memberId && loan.isActive()) {
                count++;
            }
        }

        return count;
    }

    // Borrow a book
    public void borrowBook() {
        System.out.print("Enter Book ID: ");
        int bookId = readInt();

        System.out.print("Enter Member ID: ");
        int memberId = readInt();

        Book book = books.get(bookId);
        Member member = members.get(memberId);

        if (book == null) {
            System.out.println("Book not found.");
            return;
        }

        if (member == null) {
            System.out.println("Member not found.");
            return;
        }

        if (!book.isAvailable()) {
            System.out.println("Book is currently unavailable.");
            return;
        }

        if (countActiveLoans(memberId) >= MAX_BOOKS_PER_MEMBER) {
            System.out.println("Borrowing limit reached! Maximum 3 books.");
            return;
        }

        Loan loan = new Loan(nextLoanId++, bookId, memberId);

        loans.put(loan.getLoanId(), loan);
        book.setAvailable(false);

        System.out.println("Book borrowed successfully!");
        System.out.println("Loan ID: " + loan.getLoanId());
        System.out.println("Issue Date: " + LocalDate.now());
        System.out.println("Due Date: " + loan.getDueDate());
    }

    // Return a book
    public void returnBook() {
        System.out.print("Enter Book ID: ");
        int bookId = readInt();

        System.out.print("Enter Member ID: ");
        int memberId = readInt();

        Book book = books.get(bookId);

        if (book == null || !members.containsKey(memberId)) {
            System.out.println("Invalid book or member ID.");
            return;
        }

        for (Loan loan : loans.values()) {
            if (loan.getBookId() == bookId &&
                loan.getMemberId() == memberId &&
                loan.isActive()) {

                double fine = loan.returnBook();
                book.setAvailable(true);

                System.out.println("Book returned successfully!");
                System.out.printf("Late return fine: Rs. %.2f%n", fine);
                return;
            }
        }

        System.out.println("No active borrowing record found.");
    }

    // Search books
    public void searchBook() {
        System.out.print("Enter title or author to search: ");
        String keyword = sc.nextLine().trim().toLowerCase();

        boolean found = false;

        for (Book book : books.values()) {
            if (book.getTitle().toLowerCase().contains(keyword) ||
                book.getAuthor().toLowerCase().contains(keyword)) {

                if (!found) {
                    System.out.println("\nMatching books:");
                    found = true;
                }

                book.display();
            }
        }

        if (!found) {
            System.out.println("No matching books found.");
        }
    }

    // Display active borrowing records
    public void displayActiveLoans() {
        boolean found = false;

        System.out.println("\nACTIVE LOAN RECORDS");

        for (Loan loan : loans.values()) {
            if (loan.isActive()) {
                loan.display();
                found = true;
            }
        }

        if (!found) {
            System.out.println("No active loans.");
        }
    }

    // Read valid integer input
    private int readInt() {
        while (true) {
            try {
                int value = Integer.parseInt(sc.nextLine().trim());
                return value;
            } catch (NumberFormatException e) {
                System.out.print("Invalid input. Enter a number: ");
            }
        }
    }

    // Main menu
    public void menu() {
        while (true) {
            System.out.println("\n========== LIBRARY MANAGEMENT SYSTEM ==========");
            System.out.println("1. Add Book");
            System.out.println("2. Display All Books");
            System.out.println("3. Register Member");
            System.out.println("4. Display Members");
            System.out.println("5. Borrow Book");
            System.out.println("6. Return Book");
            System.out.println("7. Search Book");
            System.out.println("8. Display Active Loans");
            System.out.println("9. Exit");
            System.out.print("Enter your choice: ");

            int choice = readInt();

            switch (choice) {
                case 1:
                    addBook();
                    break;

                case 2:
                    displayBooks();
                    break;

                case 3:
                    registerMember();
                    break;

                case 4:
                    displayMembers();
                    break;

                case 5:
                    borrowBook();
                    break;

                case 6:
                    returnBook();
                    break;

                case 7:
                    searchBook();
                    break;

                case 8:
                    displayActiveLoans();
                    break;

                case 9:
                    System.out.println("Thank you for using Library Management System!");
                    return;

                default:
                    System.out.println("Invalid choice. Try again.");
            }
        }
    }

    public static void main(String[] args) {
        LibraryApp library = new LibraryApp();
        library.menu();
    }
}

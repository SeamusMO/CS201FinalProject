import java.util.Scanner;

// Provides the command-line interface for the book application.
public class Main
{
    private static Scanner scanner = new Scanner(System.in);
    private static BookManager manager = new BookManager();
    private static FileHandler fileHandler = new FileHandler();

    // Starts the menu and continues until the user chooses to exit.
    public static void main(String[] args)
    {
        System.out.println("=== CS 201 Book Application System ===");

        int choice = -1;
        while (choice != 0)
        {
            displayMenu();
            choice = readInteger("Enter choice: ");

            if (choice == 1)
            {
                addBook();
            }
            else if (choice == 2)
            {
                if (!manager.getBookList().isEmpty())
                {
                    manager.getBookList().get(0).displayAllBooks(manager.getBookList());
                }
                else
                {
                    System.out.println("No books found.");
                }
                System.out.printf("Total Cost: $%.2f%n", manager.getTotalCost());
            }
            else if (choice == 3)
            {
                searchBooks();
            }
            else if (choice == 4)
            {
                sortBooks();
            }
            else if (choice == 5)
            {
                displayStatistics();
            }
            else if (choice == 6)
            {
                saveBooks();
            }
            else if (choice == 7)
            {
                loadBooks();
            }
            else if (choice == 0)
            {
                System.out.println("Goodbye!");
            }
            else
            {
                System.out.println("Invalid menu choice.");
            }
        }

        scanner.close();
    }

    // Prints the choices available to the user.
    private static void displayMenu()
    {
        System.out.println();
        System.out.println("1. Add a Book");
        System.out.println("2. Display All Books & Total Cost");
        System.out.println("3. Search Books");
        System.out.println("4. Sort Books");
        System.out.println("5. Display Statistics & Last-N Books");
        System.out.println("6. Save Books to File");
        System.out.println("7. Load Books from File");
        System.out.println("0. Exit");
    }

    // Keeps asking until the user enters a whole number.
    private static int readInteger(String prompt)
    {
        while (true)
        {
            System.out.print(prompt);
            String input = scanner.nextLine();
            try
            {
                return Integer.parseInt(input.trim());
            }
            catch (NumberFormatException e)
            {
                System.out.println("Invalid input. Enter a whole number.");
            }
        }
    }

    // Collects common and type-specific details, then adds the book.
    private static void addBook()
    {
        int type = readInteger("Enter 1 for PrintedBook or 2 for AudioBook: ");

        if (type != 1 && type != 2)
        {
            System.out.println("Invalid book type.");
            return;
        }

        System.out.print("Enter title: ");
        String title = scanner.nextLine().trim();
        System.out.print("Enter author: ");
        String author = scanner.nextLine().trim();
        System.out.print("Enter genre: ");
        String genre = scanner.nextLine().trim();

        if (title.length() == 0 || author.length() == 0 || genre.length() == 0)
        {
            System.out.println("Title, author, and genre cannot be empty.");
            return;
        }

        if (type == 1)
        {
            int pages = readNonNegativeInteger("Enter number of pages (0 or more): ");
            manager.addBook(new PrintedBook(title, author, genre, pages));
            System.out.println("Printed book added.");
        }
        else
        {
            int duration = readNonNegativeInteger("Enter duration in minutes (0 or more): ");
            manager.addBook(new AudioBook(title, author, genre, duration));
            System.out.println("Audiobook added.");
        }
    }

    // Rejects negative values for pages and audiobook duration.
    private static int readNonNegativeInteger(String prompt)
    {
        while (true)
        {
            int value = readInteger(prompt);
            if (value >= 0)
            {
                return value;
            }
            System.out.println("Value cannot be negative.");
        }
    }

    // Sends the user's search choice to the matching BookManager method.
    private static void searchBooks()
    {
        int choice = readInteger("Search by 1: Title, 2: Author, 3: Genre, 4: Book Type: ");

        if (choice == 1)
        {
            System.out.print("Enter title text: ");
            manager.searchByTitle(scanner.nextLine());
        }
        else if (choice == 2)
        {
            System.out.print("Enter author: ");
            manager.searchByAuthor(scanner.nextLine());
        }
        else if (choice == 3)
        {
            System.out.print("Enter genre: ");
            manager.searchByGenre(scanner.nextLine());
        }
        else if (choice == 4)
        {
            int typeChoice = readInteger("Enter 1 for PrintedBook or 2 for AudioBook: ");
            if (typeChoice == 1 || typeChoice == 2)
            {
                manager.searchByBookType(typeChoice);
            }
            else
            {
                System.out.println("Invalid book type.");
            }
        }
        else
        {
            System.out.println("Invalid search choice.");
        }
    }

    // Applies one of the available selection-sort operations.
    private static void sortBooks()
    {
        int choice = readInteger("Sort by 1: Title, 2: Author, 3: Genre, 4: Computed Cost: ");

        if (choice == 1)
        {
            manager.sortByTitle();
            System.out.println("Books sorted by title.");
        }
        else if (choice == 2)
        {
            manager.sortByAuthor();
            System.out.println("Books sorted by author.");
        }
        else if (choice == 3)
        {
            manager.sortByGenre();
            System.out.println("Books sorted by genre.");
        }
        else if (choice == 4)
        {
            manager.sortByCost();
            System.out.println("Books sorted by computed cost.");
        }
        else
        {
            System.out.println("Invalid sort choice.");
        }
    }

    // Displays totals, averages, genre counts, and required last-N results.
    private static void displayStatistics()
    {
        System.out.println();
        System.out.printf("Total Cost: $%.2f%n", manager.getTotalCost());

        System.out.println("Books per Genre:");
        if (!manager.getBookList().isEmpty())
        {
            manager.getBookList().get(0).numberBooksPerGenre();
        }
        else
        {
            System.out.println("No genre counts available.");
        }

        System.out.printf("Average Printed Pages: %.2f%n",
                PrintedBook.getAveragePages(manager.getBookList()));
        System.out.printf("Average Audiobook Duration: %.2f minutes%n",
                AudioBook.getAverageDuration(manager.getBookList()));

        System.out.println("Last 6 Overall:");
        manager.displayLastSixOverall();
        System.out.println("Last 3 Printed:");
        PrintedBook.displayLastThreePrinted(manager.getBookList());
        System.out.println("Last 3 Audio:");
        AudioBook.displayLastThreeAudio(manager.getBookList());
    }

    // Saves books using a filename chosen by the user or the default file.
    private static void saveBooks()
    {
        System.out.print("Enter filename (press Enter for default): ");
        String filename = scanner.nextLine().trim();
        if (filename.length() == 0)
        {
            filename = FileHandler.DEFAULT_FILE;
        }
        fileHandler.saveBooks(filename, manager.getBookList());
    }

    // Loads books using a filename chosen by the user or the default file.
    private static void loadBooks()
    {
        System.out.print("Enter filename (press Enter for default): ");
        String filename = scanner.nextLine().trim();
        if (filename.length() == 0)
        {
            filename = FileHandler.DEFAULT_FILE;
        }
        fileHandler.loadBooks(filename, manager);
    }
}

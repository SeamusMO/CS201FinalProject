import java.util.ArrayList;

// Inheritance: PrintedBook extends Book and uses the shared title, author, genre, and cost fields.
public class PrintedBook extends Book
{
    // Encapsulation: The page count is stored privately and accessed through methods.
    private int pages;

    // The cost of a printed book is calculated at $0.50 per page.
    public PrintedBook(String title, String author, String genre, int pages)
    {
        super(title, author, genre, pages * 0.50, "Printed");
        this.pages = pages;
    }

    public int getPages()
    {
        return pages;
    }

    public void setPages(int pages)
    {
        this.pages = pages;
        setCost(getCost());
    }

    // Polymorphism: This method overrides getCost() with the printed-book cost rule.
    @Override
    public double getCost()
    {
        if (pages == 0)
        {
            return 0.0;
        }
        return pages * 0.50;
    }

    // Polymorphism: This method returns a printed-book detail format.
    @Override
    public String getFullDetails()
    {
        return "Title: " + getTitle()
                + " | Author: " + getAuthor()
                + " | Genre: " + getGenre()
                + " | Type: Printed"
                + " | Pages: " + pages
                + " | Cost: $" + String.format("%.2f", getCost());
    }

    // Finds every PrintedBook and calculates their average page count.
    public static double getAveragePages(ArrayList<Book> books)
    {
        int totalPages = 0;
        int count = 0;

        for (int i = 0; i < books.size(); i++)
        {
            if (books.get(i) instanceof PrintedBook)
            {
                PrintedBook printed = (PrintedBook) books.get(i);
                totalPages = totalPages + printed.getPages();
                count++;
            }
        }

        if (count == 0)
        {
            return 0.0;
        }
        return (double) totalPages / count;
    }

    // Displays the final three printed books added to the application.
    public static void displayLastThreePrinted(ArrayList<Book> books)
    {
        ArrayList<Book> printedBooks = new ArrayList<>();

        for (int i = 0; i < books.size(); i++)
        {
            if (books.get(i) instanceof PrintedBook)
            {
                printedBooks.add(books.get(i));
            }
        }

        if (printedBooks.isEmpty())
        {
            System.out.println("No printed books found.");
            return;
        }

        int start = printedBooks.size() - 3;
        if (start < 0)
        {
            start = 0;
        }

        for (int i = start; i < printedBooks.size(); i++)
        {
            System.out.println(printedBooks.get(i).getFullDetails());
        }
    }
}

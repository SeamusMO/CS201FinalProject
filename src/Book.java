import java.util.ArrayList;

// Inheritance: PrintedBook and AudioBook inherit the shared fields and methods in this base class.
// Abstraction: This class cannot be created directly because getCost() depends on the book type.
public abstract class Book implements BookOperations
{
    // Encapsulation: Shared book data is private and is changed only through methods.
    private String title;
    private String author;
    private String genre;
    private double cost;
    private String bookType;

    // Stores all books so total cost and genre counts can use the same list.
    protected static ArrayList<Book> allBooks = new ArrayList<>();

    // Saves the basic information required for every printed or audio book.
    public Book(String title, String author, String genre, double cost, String bookType)
    {
        this.title = title;
        this.author = author;
        this.genre = genre;
        this.cost = cost;
        this.bookType = bookType;
    }

    // These getters and setters allow controlled access to the private fields.
    public String getTitle()
    {
        return title;
    }

    public void setTitle(String title)
    {
        this.title = title;
    }

    public String getAuthor()
    {
        return author;
    }

    public void setAuthor(String author)
    {
        this.author = author;
    }

    public String getGenre()
    {
        return genre;
    }

    public void setGenre(String genre)
    {
        this.genre = genre;
    }

    public double getStoredCost()
    {
        return cost;
    }

    public void setCost(double cost)
    {
        this.cost = cost;
    }

    public String getBookType()
    {
        return bookType;
    }

    public void setBookType(String bookType)
    {
        this.bookType = bookType;
    }

    // Abstraction: Each subclass must calculate cost using its own cost rule.
    public abstract double getCost();

    // Adds the computed cost of every stored book.
    @Override
    public double getTotalCost()
    {
        double total = 0.0;
        for (int i = 0; i < allBooks.size(); i++)
        {
            total = total + allBooks.get(i).getCost();
        }
        return total;
    }

    // Uses case-insensitive genre names and prints one count for each genre.
    @Override
    public void numberBooksPerGenre()
    {
        if (allBooks.isEmpty())
        {
            System.out.println("No genre counts available.");
            return;
        }

        ArrayList<String> genres = new ArrayList<>();
        ArrayList<Integer> counts = new ArrayList<>();

        for (int i = 0; i < allBooks.size(); i++)
        {
            String currentGenre = allBooks.get(i).getGenre();
            int position = -1;

            for (int j = 0; j < genres.size(); j++)
            {
                if (genres.get(j).equalsIgnoreCase(currentGenre))
                {
                    position = j;
                    break;
                }
            }

            if (position == -1)
            {
                genres.add(currentGenre);
                counts.add(1);
            }
            else
            {
                counts.set(position, counts.get(position) + 1);
            }
        }

        for (int i = 0; i < genres.size(); i++)
        {
            System.out.println(genres.get(i) + ": " + counts.get(i));
        }
    }

    // Polymorphism: getCost() calls the implementation for the actual printed or audio object.
    public String getFullDetails()
    {
        return "Title: " + title
                + " | Author: " + author
                + " | Genre: " + genre
                + " | Type: " + bookType
                + " | Cost: $" + String.format("%.2f", getCost());
    }
}

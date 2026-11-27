import java.util.ArrayList;

// Abstraction: This interface defines operations that every book application must provide.
public interface BookOperations
{
    // Displays each book's full details. The default method is shared by Book subclasses.
    default void displayAllBooks(ArrayList<Book> books)
    {
        if (books.isEmpty())
        {
            System.out.println("No books found.");
            return;
        }

        for (int i = 0; i < books.size(); i++)
        {
            System.out.println(books.get(i).getFullDetails());
        }
    }

    // Counts how many books belong to each genre.
    void numberBooksPerGenre();

    // Computes the total cost of all stored books.
    double getTotalCost();
}

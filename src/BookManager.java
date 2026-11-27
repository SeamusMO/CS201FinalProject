import java.util.ArrayList;

// Encapsulation: This class manages the application's private list of books.
public class BookManager
{
    private ArrayList<Book> bookList;

    // Creates an empty library and keeps the shared book list in sync.
    public BookManager()
    {
        bookList = new ArrayList<>();
        synchronizeAllBooks();
    }

    // Returns the managed list so the other classes can read or update it.
    public ArrayList<Book> getBookList()
    {
        return bookList;
    }

    // Removes every book and updates the shared list.
    public void clearBooks()
    {
        bookList.clear();
        synchronizeAllBooks();
    }

    // Adds a book and makes it available to shared calculations.
    public void addBook(Book book)
    {
        bookList.add(book);
        synchronizeAllBooks();
    }

    // Keeps Book.allBooks synchronized with this manager's book list.
    public void synchronizeAllBooks()
    {
        Book.allBooks.clear();
        for (int i = 0; i < bookList.size(); i++)
        {
            Book.allBooks.add(bookList.get(i));
        }
    }

    // Prints every stored book by using its full detail method.
    public void displayAllBooks()
    {
        for (int i = 0; i < bookList.size(); i++)
        {
            System.out.println(bookList.get(i).getFullDetails());
        }
        if (bookList.isEmpty())
        {
            System.out.println("No books found.");
        }
    }

    // Calculates the total using each object's own getCost() implementation.
    public double getTotalCost()
    {
        synchronizeAllBooks();
        double total = 0.0;
        for (int i = 0; i < bookList.size(); i++)
        {
            total = total + bookList.get(i).getCost();
        }
        return total;
    }

    // Displays the final six books overall, or fewer if the library is smaller.
    public void displayLastSixOverall()
    {
        if (bookList.isEmpty())
        {
            System.out.println("No books found.");
            return;
        }

        int start = bookList.size() - 6;
        if (start < 0)
        {
            start = 0;
        }
        for (int i = start; i < bookList.size(); i++)
        {
            System.out.println(bookList.get(i).getFullDetails());
        }
    }

    // Searches titles using a partial, case-insensitive match.
    public void searchByTitle(String text)
    {
        String lowerText = text.toLowerCase();
        boolean found = false;
        for (int i = 0; i < bookList.size(); i++)
        {
            if (bookList.get(i).getTitle().toLowerCase().contains(lowerText))
            {
                System.out.println(bookList.get(i).getFullDetails());
                found = true;
            }
        }
        if (!found)
        {
            System.out.println("No matches found");
        }
    }

    // Searches authors using a case-insensitive match.
    public void searchByAuthor(String text)
    {
        String lowerText = text.toLowerCase();
        boolean found = false;
        for (int i = 0; i < bookList.size(); i++)
        {
            if (bookList.get(i).getAuthor().toLowerCase().contains(lowerText))
            {
                System.out.println(bookList.get(i).getFullDetails());
                found = true;
            }
        }
        if (!found)
        {
            System.out.println("No matches found");
        }
    }

    // Searches genres using a partial, case-insensitive match.
    public void searchByGenre(String text)
    {
        String lowerText = text.toLowerCase();
        boolean found = false;
        for (int i = 0; i < bookList.size(); i++)
        {
            if (bookList.get(i).getGenre().toLowerCase().contains(lowerText))
            {
                System.out.println(bookList.get(i).getFullDetails());
                found = true;
            }
        }
        if (!found)
        {
            System.out.println("No matches found");
        }
    }

    // Uses instanceof to search by PrintedBook or AudioBook type.
    public void searchByBookType(int typeChoice)
    {
        boolean found = false;
        for (int i = 0; i < bookList.size(); i++)
        {
            Book book = bookList.get(i);
            if ((typeChoice == 1 && book instanceof PrintedBook)
                    || (typeChoice == 2 && book instanceof AudioBook))
            {
                System.out.println(book.getFullDetails());
                found = true;
            }
        }
        if (!found)
        {
            System.out.println("No matches found");
        }
    }

    // Sort methods use selection sort and one shared sorting helper.
    public void sortByTitle()
    {
        selectionSort(1);
    }

    public void sortByAuthor()
    {
        selectionSort(2);
    }

    public void sortByGenre()
    {
        selectionSort(3);
    }

    public void sortByCost()
    {
        selectionSort(4);
    }

    // Moves the smallest value to the next position for the selected field.
    private void selectionSort(int sortChoice)
    {
        for (int i = 0; i < bookList.size() - 1; i++)
        {
            int minimum = i;
            for (int j = i + 1; j < bookList.size(); j++)
            {
                boolean shouldChange = false;
                if (sortChoice == 1)
                {
                    shouldChange = bookList.get(j).getTitle().compareToIgnoreCase(bookList.get(minimum).getTitle()) < 0;
                }
                else if (sortChoice == 2)
                {
                    shouldChange = bookList.get(j).getAuthor().compareToIgnoreCase(bookList.get(minimum).getAuthor()) < 0;
                }
                else if (sortChoice == 3)
                {
                    shouldChange = bookList.get(j).getGenre().compareToIgnoreCase(bookList.get(minimum).getGenre()) < 0;
                }
                else
                {
                    shouldChange = bookList.get(j).getCost() < bookList.get(minimum).getCost();
                }

                if (shouldChange)
                {
                    minimum = j;
                }
            }

            if (minimum != i)
            {
                Book temporary = bookList.get(minimum);
                bookList.set(minimum, bookList.get(i));
                bookList.set(i, temporary);
            }
        }
        synchronizeAllBooks();
    }
}

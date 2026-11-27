import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Scanner;

// Handles file persistence by saving and loading book data.
public class FileHandler
{
    // The default CSV-style text file used by the command-line menu.
    public static final String DEFAULT_FILE = "test1_last_n.txt";

    // Writes a header and one line for every book.
    public void saveBooks(String filename, ArrayList<Book> books)
    {
        PrintWriter writer = null;
        try
        {
            writer = new PrintWriter(new File(filename));
            writer.println("Title,Author,Genre,BookType,Pages,Duration_Minutes,Cost");

            for (int i = 0; i < books.size(); i++)
            {
                Book book = books.get(i);
                String pages = "null";
                String duration = "null";

                // Save type-specific values only for the matching subclass.
                if (book instanceof PrintedBook)
                {
                    pages = Integer.toString(((PrintedBook) book).getPages());
                }
                else if (book instanceof AudioBook)
                {
                    duration = Integer.toString(((AudioBook) book).getDurationMinutes());
                }

                String line = book.getTitle() + "," + book.getAuthor() + ","
                        + book.getGenre() + "," + book.getBookType() + ","
                        + pages + "," + duration + ","
                        + String.format("%.2f", book.getCost());
                writer.println(line);
            }
            System.out.println("Books saved to " + filename);
        }
        catch (FileNotFoundException e)
        {
            System.out.println("Could not save file: " + filename);
        }
        catch (Exception e)
        {
            System.out.println("An error occurred while saving the file.");
        }
        finally
        {
            if (writer != null)
            {
                writer.close();
            }
        }
    }

    // Reads lines, creates the correct subclass, and reloads the manager.
    public boolean loadBooks(String filename, BookManager manager)
    {
        manager.clearBooks();
        Scanner input = null;

        try
        {
            input = new Scanner(new File(filename));
            // The first line contains column names, so it is not book data.
            if (input.hasNextLine())
            {
                input.nextLine();
            }

            while (input.hasNextLine())
            {
                String line = input.nextLine();
                if (line.trim().length() == 0)
                {
                    continue;
                }

                String[] columns = line.split(",");
                if (columns.length != 7)
                {
                    System.out.println("Skipping malformed line: " + line);
                    continue;
                }

                String title = columns[0].trim();
                String author = columns[1].trim();
                String genre = columns[2].trim();
                String bookType = columns[3].trim();
                String pagesText = columns[4].trim();
                String durationText = columns[5].trim();

                // Polymorphism: loading creates either a PrintedBook or an AudioBook.
                if (bookType.equalsIgnoreCase("Printed"))
                {
                    if (!pagesText.equalsIgnoreCase("null"))
                    {
                        try
                        {
                            int pages = Integer.parseInt(pagesText);
                            if (pages >= 0)
                            {
                                manager.addBook(new PrintedBook(title, author, genre, pages));
                            }
                        }
                        catch (NumberFormatException e)
                        {
                            System.out.println("Skipping invalid printed book: " + title);
                        }
                    }
                }
                else if (bookType.equalsIgnoreCase("Audio"))
                {
                    if (!durationText.equalsIgnoreCase("null"))
                    {
                        try
                        {
                            int duration = Integer.parseInt(durationText);
                            if (duration >= 0)
                            {
                                manager.addBook(new AudioBook(title, author, genre, duration));
                            }
                        }
                        catch (NumberFormatException e)
                        {
                            System.out.println("Skipping invalid audiobook: " + title);
                        }
                    }
                }
            }
            System.out.println("Books loaded from " + filename);
            return true;
        }
        catch (FileNotFoundException e)
        {
            System.out.println("File not found: " + filename);
            return false;
        }
        catch (Exception e)
        {
            System.out.println("An error occurred while loading the file.");
            return false;
        }
        finally
        {
            if (input != null)
            {
                input.close();
            }
        }
    }
}

import java.util.ArrayList;

// Inheritance: AudioBook extends Book and uses the shared title, author, genre, and cost fields.
public class AudioBook extends Book
{
    // Encapsulation: The duration is stored privately and accessed through methods.
    private int durationMinutes;

    // The cost of an audiobook is calculated at $0.25 per minute.
    public AudioBook(String title, String author, String genre, int durationMinutes)
    {
        super(title, author, genre, durationMinutes * 0.25, "Audio");
        this.durationMinutes = durationMinutes;
    }

    public int getDurationMinutes()
    {
        return durationMinutes;
    }

    public void setDurationMinutes(int durationMinutes)
    {
        this.durationMinutes = durationMinutes;
        setCost(getCost());
    }

    // Polymorphism: This method overrides getCost() with the audiobook cost rule.
    @Override
    public double getCost()
    {
        if (durationMinutes == 0)
        {
            return 0.0;
        }
        return durationMinutes * 0.25;
    }

    // Polymorphism: This method returns an audiobook detail format.
    @Override
    public String getFullDetails()
    {
        return "Title: " + getTitle()
                + " | Author: " + getAuthor()
                + " | Genre: " + getGenre()
                + " | Type: Audio"
                + " | Duration Minutes: " + durationMinutes
                + " | Cost: $" + String.format("%.2f", getCost());
    }

    // Finds every AudioBook and calculates their average duration.
    public static double getAverageDuration(ArrayList<Book> books)
    {
        int totalDuration = 0;
        int count = 0;

        for (int i = 0; i < books.size(); i++)
        {
            if (books.get(i) instanceof AudioBook)
            {
                AudioBook audio = (AudioBook) books.get(i);
                totalDuration = totalDuration + audio.getDurationMinutes();
                count++;
            }
        }

        if (count == 0)
        {
            return 0.0;
        }
        return (double) totalDuration / count;
    }

    // Displays the final three audiobooks added to the application.
    public static void displayLastThreeAudio(ArrayList<Book> books)
    {
        ArrayList<Book> audioBooks = new ArrayList<>();

        for (int i = 0; i < books.size(); i++)
        {
            if (books.get(i) instanceof AudioBook)
            {
                audioBooks.add(books.get(i));
            }
        }

        if (audioBooks.isEmpty())
        {
            System.out.println("No audiobooks found.");
            return;
        }

        int start = audioBooks.size() - 3;
        if (start < 0)
        {
            start = 0;
        }

        for (int i = start; i < audioBooks.size(); i++)
        {
            System.out.println(audioBooks.get(i).getFullDetails());
        }
    }
}

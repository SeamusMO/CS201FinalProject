# CS 201 Book Application System

A zero-dependency Java command-line application that manages printed books and audiobooks.

## Features

- Add printed books or audiobooks, including 0-page and 0-minute edge cases
- Display all books and the total computed cost
- Search by title, author, genre, or book type
- Selection-sort books by title, author, genre, or cost
- View genre counts, average pages, average duration, and last-N book lists
- Save and load CSV-style text files

## Compile and Run

From the project directory:

```bat
cd src
javac *.java
java Main
```

The application uses `sample TXT Project file.txt` as the default save/load file. The file is located in the project directory, so run the program from the project directory with `java -cp src Main` or run the `cd src` commands after copying the sample file into `src`.

## OOP Design

- **Encapsulation:** `Book` keeps title, author, genre, cost, and book type private and provides getters and setters.
- **Inheritance:** `PrintedBook` and `AudioBook` extend `Book`.
- **Polymorphism:** Both subclasses override `getCost()` and `getFullDetails()` to implement type-specific behavior.
- **Abstraction:** `Book` is abstract and declares `getCost()`; `BookOperations` defines the shared interface operations.

## Cost Rules

- Printed book: pages × $0.50
- Audiobook: minutes × $0.25
- A 0-page or 0-minute book costs $0.00

class Book {
    int bookID;
    String title, author;
    double price;

   public static int count = 0;

       Book(int id, String t, String a, double p) {
        this.bookID = id;
        this.title = t;
        this.author = a;
        this.price = p;
        count++;
    }

        void display() {
        System.out.println(bookID + " " + title + " " + author + " " + price);
    }

        void search(int id) {
        if (bookID == id && b!=0)
            display();
        else
           System.out.println("Book not found");
    }

        void search(String t) {
        if (title.equalsIgnoreCase(t))
            display();
    }

        Book costlier(Book b) {
        if (price > b.price)
            return this;
        else
            return b;
    }
}

public class BookDemo {
    public static void main(String[] args) {

        Book b1 = new Book(101, "Java", "James", 500);
        Book b2 = new Book(102, "Python", "Guido", 700);
        Book b3 = new Book(103, "C", "Dennis", 400);

        System.out.println("Book Details:");
        b1.display();
        b2.display();
        b3.display();

        System.out.println("\nSearch by Book ID:");
        b1.search(101);

        System.out.println("\nSearch by Title:");
        b2.search("Python");

        Book costly = b1.costlier(b2);
        System.out.println("\nCostlier Book:");
        costly.display();

        System.out.println("\nTotal Books Created: " + Book.count);
    }
}
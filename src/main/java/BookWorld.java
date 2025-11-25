import page.Book;
import page.NewBook;

public class BookWorld {
    public static void main(String[] args) {
        Book kniga = new Book();
        kniga.author = "Иванов И.";
        kniga.title = "Цветы";
        kniga.pages = 30;

        kniga.displayInfo();

        NewBook newkniga = new NewBook("Cooking", "Ivanov I", 100);
        newkniga.displayInfo();



    }
}


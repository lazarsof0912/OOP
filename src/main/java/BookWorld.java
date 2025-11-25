import page.Book;

public class BookWorld {
    public static void main(String[] args) {
        Book kniga = new Book();
        kniga.author = "Иванов И.";
        kniga.title = "Цветы";
        kniga.pages = 30;

        kniga.displayInfo();

    }
}


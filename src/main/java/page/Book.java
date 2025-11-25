package page;

public class Book {
    public String title;
    public String author;
    public int pages;

    public void displayInfo() {
        System.out.println("Привет! Вот твоя книга! " + title + author + pages);
    }


}

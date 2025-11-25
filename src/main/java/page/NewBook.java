package page;

public class NewBook {
    private String title;
    private String author;
    private int pages;

    public NewBook(String title, String author, int pages) {
        this.title = title;
        this.author = author;
        this.pages = pages;
        System.out.println("New book created: title - " + this.title + ", author - "
                + this.author + ", pages - " + this.pages);
    }

    public void displayInfo() {
        System.out.println("Hello! This is new book  " + this.title + " I am "
                + this.author  + this.pages);
    }

}

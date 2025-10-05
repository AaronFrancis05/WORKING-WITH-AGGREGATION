public class Book {
    private String Title;
    private int Price;
    private Author BookAuthor;

    public void displayBookDetails() {
        System.out.println("Book Title " + Title);
        System.out.println("Book Price " + Price);
        System.out.println("Book Author: " + BookAuthor.getName() + " " + "Email " + BookAuthor.getEmail());
    }
}

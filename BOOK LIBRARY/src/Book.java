public class Book {
    private String Title;
    private int Price;
    private Author BookAuthor;

    public Book(String title, int price, Author bookAuthor) {
        Title = title;
        Price = price;
        BookAuthor = bookAuthor;
    }

    public void displayBookDetails() {
        System.out.println("Book Title " + Title);
        System.out.println("Book Price " + Price);
        System.out.println("Book Author: " + BookAuthor.getName() + " " + "Email " + BookAuthor.getEmail());
    }
}

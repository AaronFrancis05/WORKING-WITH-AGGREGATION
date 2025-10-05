public class Main {
    public static void main(String[] args) {
        Author auth1 = new Author("George Maxwell", "georgemaxwell@gmail.com");
        Author auth2 = new Author("Nancy Gittens", "nancygittens@yahoo.com");

        Book book1 = new Book("Harry Potter",50000,auth1);
        Book book2 = new Book("Fantastic Beasts",25000,auth2);

        System.out.println("Books in the Libray.");
        book1.displayBookDetails();
        System.out.println("");
        book2.displayBookDetails();

        System.out.println("\nAuthor existing oustide the Book container");
        System.out.println(auth1.getName());
        System.out.println(auth2.getEmail());
    }
}

public class book extends product{

    private String author;
    private String isbn;

    public book(int productID, String name, double price, String author, String isbn) {
        super(productID, name, price);
        this.author = author;
        this.isbn = isbn;
    }

    @Override
    public String getDescription() {
        return getProductInfo() + " author: " + author + " isbn: " + isbn;
    }

    @Override
    public String toString() {
        return getDescription();
    }
}

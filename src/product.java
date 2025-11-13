public abstract class product implements Comparable<product> {
    protected int productID;
    protected String name;
    double price;

    public product(int productID, String name, double price) {
        this.productID = productID;
        this.name = name;
        this.price = price;
    }

    public abstract String getDescription();

    public String getProductInfo() {
        return "product " + productID + " " + name + " is on sale for " + price + " EUR";
    }

    //zašto ne funcionira bez ovoga
    public String toString() {
        return "product " + productID + " " + name + " is on sale for " + price + " EUR";
    }

    @Override
    public int compareTo(product o) {
        return Double.compare(price, o.price);
    }
}

public class electronicItem extends product{

    private int warrantyMonths;

    public electronicItem(int productID, String name, double price, int warrantyMonths) {
        super(productID, name, price);
        this.warrantyMonths = warrantyMonths;
    }

    @Override
    public String getDescription() {
        return getProductInfo() + " warranty in months: " + warrantyMonths;
    }

    @Override
    public String toString() {
        return getDescription();
    }
}

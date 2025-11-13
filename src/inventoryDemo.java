import java.util.Collections;

public class inventoryDemo {
    public static void main(String[] args) {

        book lotr = new book(1, "lotr", 25.0, "tolkien", "123-321");
        book myth = new book (2, "myth conceptions", 15.0, "asprin", "456-654");

        electronicItem lap = new electronicItem(3, "laptop", 900.00, 24);
        electronicItem watch = new electronicItem(4, "watch", 700.00, 48);

        listCompare lC =  new listCompare();

        lC.getProducts().add(lap);
        lC.getProducts().add(watch);
        lC.getProducts().add(lotr);
        lC.getProducts().add(myth);

        for (product p : lC.getProducts()) {
            System.out.println(p.getProductInfo());
            System.out.println(p.getDescription());
        }

        System.out.println();

        Collections.sort(lC.getProducts());
        for (product p : lC.getProducts()) {
            System.out.println(p.getDescription());
        }
    }
}
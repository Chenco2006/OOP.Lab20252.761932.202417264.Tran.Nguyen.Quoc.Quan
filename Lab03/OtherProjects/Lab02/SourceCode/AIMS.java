package aims;

public class AIMS {
    public static void main(String[] args) {
        Cart cart = new Cart();

        DVDs dvd1 = new DVDs("Lion King", "Animation", "Disney", 90, 19.99f);
        DVDs dvd2 = new DVDs("Avengers", "Action", "Marvel", 120, 24.99f);

        cart.addItem(dvd1);
        cart.addItem(dvd2);

        System.out.println("Total cost: " + cart.calculateTotal());

        cart.removeItem(dvd1);

        System.out.println("Total after removal: " + cart.calculateTotal());
    }
}

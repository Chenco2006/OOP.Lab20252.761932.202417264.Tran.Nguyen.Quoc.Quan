package aims;

public class Cart {
    private DVDs[] dvdList;
    private int currentSize;
    private static final int MAX_CAPACITY = 30;

    public Cart() {
        dvdList = new DVDs[MAX_CAPACITY];
        currentSize = 0;
    }

    public void addItem(DVDs disc) {
        if (currentSize < MAX_CAPACITY) {
            dvdList[currentSize] = disc;
            currentSize++;
            System.out.println("DVD added to cart.");
        } else {
            System.out.println("Cart is full.");
        }
    }

    public void removeItem(DVDs disc) {
        for (int i = 0; i < currentSize; i++) {
            if (dvdList[i] == disc) {
                for (int j = i; j < currentSize - 1; j++) {
                    dvdList[j] = dvdList[j + 1];
                }
                dvdList[currentSize - 1] = null;
                currentSize--;
                System.out.println("DVD removed from cart.");
                return;
            }
        }
        System.out.println("DVD not found.");
    }

    public float calculateTotal() {
        float total = 0;
        for (int i = 0; i < currentSize; i++) {
            total += dvdList[i].getPrice();
        }
        return total;
    }
}
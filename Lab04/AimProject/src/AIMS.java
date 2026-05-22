package aims;

import java.util.Scanner;

public class AIMS {
    private static Store store = new Store();
    private static Cart cart = new Cart();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        initSampleData();

        int choice;
        do {
            showMenu();
            choice = scanner.nextInt();
            scanner.nextLine();
            
            switch (choice) {
                case 1: 
                    viewStoreMenuExecution(); 
                    break;
                case 2: 
                    updateStoreMenuExecution(); 
                    break;
                case 3: 
                    cartMenuExecution(); 
                    break;
                case 0: 
                    System.out.println("Cảm ơn bạn đã sử dụng hệ thống AIMS. Tạm biệt!"); 
                    break;
                default: 
                    System.out.println("Lựa chọn không hợp lệ! Vui lòng nhập lại từ 0 đến 3.");
            }
        } while (choice != 0);
    }

    private static void initSampleData() {
        store.addMedia(new DigitalVideoDisc(1, "The Lion King", "Animation", 19.95f, 87, "Roger Allers"));
        store.addMedia(new DigitalVideoDisc(2, "Star Wars", "Science Fiction", 24.95f, 124, "George Lucas"));
        
        Book book = new Book(3, "Java Programming", "Education", 29.99f);
        book.addAuthor("James Gosling");
        store.addMedia(book);
        
        CompactDisc cd = new CompactDisc(4, "Space Jam", "Soundtrack", 15.5f, "Many", "Various Artists");
        cd.addTrack(new Track("I Believe I Can Fly", 5));
        cd.addTrack(new Track("Fly Like an Eagle", 4));
        store.addMedia(cd);
    }

    public static void showMenu() {
        System.out.println("\n----------------- AIMS MENU -----------------");
        System.out.println("1. View store");
        System.out.println("2. Update store");
        System.out.println("3. See current cart");
        System.out.println("0. Exit");
        System.out.println("---------------------------------------------");
        System.out.print("Please choose a number (0-3): ");
    }

    public static void viewStoreMenuExecution() {
        store.print(); 
        int choice;
        do {
            System.out.println("\nOptions: ");
            System.out.println("---------------------------------------------");
            System.out.println("1. See a media's details");
            System.out.println("2. Add a media to cart");
            System.out.println("3. Play a media");
            System.out.println("4. See current cart");
            System.out.println("0. Back");
            System.out.println("---------------------------------------------");
            System.out.print("Please choose a number (0-4): ");
            
            choice = scanner.nextInt();
            scanner.nextLine();
            
            switch (choice) {
                case 1:
                    System.out.print("Enter media title: ");
                    String title = scanner.nextLine();
                    Media media = store.searchByTitle(title);
                    if (media != null) {
                        System.out.println("\n[DETAILS] " + media.toString());
                        mediaDetailsMenuExecution(media);
                    } else {
                        System.out.println("Media không tồn tại trong hệ thống.");
                    }
                    break;
                case 2:
                    System.out.print("Enter media title to add to cart: ");
                    String tAdd = scanner.nextLine();
                    Media mAdd = store.searchByTitle(tAdd);
                    if (mAdd != null) {
                        cart.addMedia(mAdd);
                    } else {
                        System.out.println("Media không tồn tại.");
                    }
                    break;
                case 3:
                    System.out.print("Enter media title to play: ");
                    String tPlay = scanner.nextLine();
                    Media mPlay = store.searchByTitle(tPlay);
                    if (mPlay != null) {
                        if (mPlay instanceof Playable) {
                            ((Playable) mPlay).play();
                        } else {
                            System.out.println("ERROR: Book không thể phát nhạc/video!");
                        }
                    } else {
                        System.out.println("Media không tồn tại.");
                    }
                    break;
                case 4:
                    cartMenuExecution();
                    break;
                case 0:
                    break;
                default:
                    System.out.println("Lựa chọn không hợp lệ!");
            }
        } while (choice != 0 && choice != 4); 
    }

    public static void mediaDetailsMenuExecution(Media media) {
        int choice;
        do {
            System.out.println("\nMedia Options: ");
            System.out.println("---------------------------------------------");
            System.out.println("1. Add to cart");
            if (media instanceof Playable) {
                System.out.println("2. Play");
            }
            System.out.println("0. Back");
            System.out.println("---------------------------------------------");
            System.out.print("Please choose a number: ");
            
            choice = scanner.nextInt();
            scanner.nextLine();
            
            if (choice == 1) {
                cart.addMedia(media);
                break;
            } else if (choice == 2 && media instanceof Playable) {
                ((Playable) media).play();
            } else if (choice == 0) {
                break;
            } else {
                System.out.println("Lựa chọn không hợp lệ!");
            }
        } while (choice != 0);
    }

    public static void updateStoreMenuExecution() {
        System.out.println("\n--- UPDATE STORE ---");
        System.out.println("1. Add a media to store");
        System.out.println("2. Remove a media from store");
        System.out.println("0. Back");
        System.out.print("Please choose (0-2): ");
        int choice = scanner.nextInt();
        scanner.nextLine();
        
        if (choice == 1) {
            System.out.println("Chọn loại để add: 1. DVD / 2. Book / 3. CD");
            int type = scanner.nextInt(); scanner.nextLine();
            System.out.print("Enter title: "); String title = scanner.nextLine();
            System.out.print("Enter cost: "); float cost = scanner.nextFloat(); scanner.nextLine();
            
            if (type == 1) store.addMedia(new DigitalVideoDisc((int)System.currentTimeMillis(), title, "New Category", cost, 0, "Unknown"));
            else if (type == 2) store.addMedia(new Book((int)System.currentTimeMillis(), title, "New Category", cost));
            else if (type == 3) store.addMedia(new CompactDisc((int)System.currentTimeMillis(), title, "New Category", cost, "Unknown", "Unknown"));
        } else if (choice == 2) {
            System.out.print("Enter title to remove: ");
            String title = scanner.nextLine();
            Media media = store.searchByTitle(title);
            if (media != null) {
                store.removeMedia(media);
            } else {
                System.out.println("Không tìm thấy sản phẩm cần xoá.");
            }
        }
    }

    public static void cartMenuExecution() {
        cart.print();
        int choice;
        do {
            System.out.println("\nCart Options: ");
            System.out.println("---------------------------------------------");
            System.out.println("1. Filter medias in cart");
            System.out.println("2. Sort medias in cart");
            System.out.println("3. Remove media from cart");
            System.out.println("4. Play a media");
            System.out.println("5. Place order");
            System.out.println("0. Back");
            System.out.println("---------------------------------------------");
            System.out.print("Please choose a number (0-5): ");
            
            choice = scanner.nextInt();
            scanner.nextLine();
            
            switch (choice) {
                case 1:
                    System.out.print("Filter by: 1. ID / 2. Title: ");
                    int filterOpt = scanner.nextInt(); scanner.nextLine();
                    if (filterOpt == 1) {
                        System.out.print("Enter ID: ");
                        int id = scanner.nextInt(); scanner.nextLine();
                        cart.searchById(id);
                    } else {
                        System.out.print("Enter Title: ");
                        String t = scanner.nextLine();
                        Media m = cart.searchByTitle(t);
                        if (m != null) System.out.println("Found: " + m.toString());
                        else System.out.println("Không tìm thấy item này trong giỏ.");
                    }
                    break;
                case 2:
                    System.out.print("Sort by: 1. Title / 2. Cost: ");
                    int sortOpt = scanner.nextInt(); scanner.nextLine();
                    if (sortOpt == 1) cart.sortByTitle();
                    else cart.sortByCost();
                    cart.print();
                    break;
                case 3:
                    System.out.print("Enter title to remove from cart: ");
                    String tRemove = scanner.nextLine();
                    Media mRemove = cart.searchByTitle(tRemove);
                    if (mRemove != null) cart.removeMedia(mRemove);
                    else System.out.println("Sản phẩm không có trong giỏ hàng.");
                    break;
                case 4:
                    System.out.print("Enter title to play: ");
                    String tP = scanner.nextLine();
                    Media mP = cart.searchByTitle(tP);
                    if (mP != null && mP instanceof Playable) ((Playable) mP).play();
                    else System.out.println("Sản phẩm không thể play hoặc không tồn tại.");
                    break;
                case 5:
                    System.out.println("Chúc mừng! Đơn hàng của bạn đã được khởi tạo thành công trên hệ thống.");
                    cart.clear();
                    choice = 0;
                    break;
                case 0:
                    break;
                default:
                    System.out.println("Lựa chọn không hợp lệ!");
            }
        } while (choice != 0);
    }
}
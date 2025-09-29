import java.util.*;

class LibraryItem {
    protected int itemid;
    protected int titleCode;
    protected boolean available;

    public LibraryItem(int itemid, int titleCode, int available) {
        this.itemid = itemid;
        this.titleCode = titleCode;
        this.available = (available == 1);
    }
}

class Book extends LibraryItem {
    public Book(int itemid, int titleCode, int available) {
        super(itemid, titleCode, available);
    }

    public void checkOut() {
        if (available) {
            available = false;
            System.out.println("Book Checked Out Successfully.");
        } else {
            System.out.println("Already checked out.");
        }
    }

    public void returnBook() {
        if (!available) {
            available = true;
            System.out.println("Book Returned Successfully.");
        } else {
            System.out.println("Already available.");
        }
    }

    public void displayDetails() {
        System.out.println("Book ID: " + itemid);
        System.out.println("Title Code: " + titleCode);
        System.out.println("Available: " + available);
    }

    public void processOperation(int op) {
        if (op == 1) {
            checkOut();
        } else if (op == 2) {
            returnBook();
        } else if (op == 3) {
            displayDetails();
        } else {
            System.out.println("Invalid operation.");
        }
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int itemid = sc.nextInt();
        int titleCode = sc.nextInt();
        int available = sc.nextInt();

        Book b = new Book(itemid, titleCode, available);

        while (sc.hasNextInt()) {
            int op = sc.nextInt();
            b.processOperation(op);
        }

        sc.close();
    }
}

package module2;

/*
 * Non-Static Members in Java:
 * Non-static members belong to the object of the class.
 *
 * Types:
 * 1. Non-static Variable
 * 2. Non-static Method
 * 3. Non-static Initializer Block
 */

public class NonStaticMembers {

    // ==================================
    // Non-static Variables
    // ==================================

    int bookId = 101;
    String bookName = "Java Programming";
    double bookPrice = 499.99;


    // ==================================
    // Non-static Initializer Block
    // ==================================

    {
        System.out.println("Non-static Initializer Block Executed");
    }


    // ==================================
    // Non-static Method
    // ==================================

    public void displayBookDetails() {

        System.out.println("Book ID: " + bookId);
        System.out.println("Book Name: " + bookName);
        System.out.println("Book Price: " + bookPrice);
    }


    public static void main(String[] args) {

        // Creating object
        NonStaticMembers book = new NonStaticMembers();

        // Calling non-static method
        book.displayBookDetails();
    }
}
import java.util.ArrayList;

public class ArrayListDemo {

    private ArrayList<String> list;

    public ArrayListDemo() {
        list = new ArrayList<>();
    }

    // Add element
    public void addElement(String element) {
        list.add(element);
        System.out.println(element + " added to the list.");
    }

    // Remove element
    public void removeElement(String element) {
        if (list.remove(element)) {
            System.out.println(element + " removed from the list.");
        } else {
            System.out.println(element + " not found in the list.");
        }
    }

    // Search element
    public void searchElement(String element) {
        if (list.contains(element)) {
            System.out.println(element + " found in the list.");
        } else {
            System.out.println(element + " not found in the list.");
        }
    }

    // Display all elements
    public void displayList() {
        System.out.println("Current List: " + list);
    }

    public static void main(String[] args) {
        ArrayListDemo demo = new ArrayListDemo();

        // Adding elements
        demo.addElement("Apple");
        demo.addElement("Banana");
        demo.addElement("Orange");

        demo.displayList();

        // Searching elements
        demo.searchElement("Banana");
        demo.searchElement("Mango");

        // Removing elements
        demo.removeElement("Apple");
        demo.removeElement("Grapes");

        demo.displayList();
    }
}
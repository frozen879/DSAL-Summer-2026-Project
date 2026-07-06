package isc;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Binary Search Tree Program");
        System.out.println("Choose the data type once at the start.");

        while (true) {
            System.out.println("\n1. Integer tree");
            System.out.println("2. String tree");
            System.out.print("Enter choice: ");

            String choice = scanner.nextLine();

            if (choice.equals("1")) {
                runIntegerTree(scanner);
                break;
            } else if (choice.equals("2")) {
                runStringTree(scanner);
                break;
            } else {
                System.out.println("Invalid choice. Please enter 1 or 2.");
            }
        }

        scanner.close();
    }

    private static void showMenu() {
        System.out.println("\nMenu");
        System.out.println("1. Insert");
        System.out.println("2. Delete");
        System.out.println("3. In-order traversal");
        System.out.println("4. Pre-order traversal");
        System.out.println("5. Post-order traversal");
        System.out.println("6. Size");
        System.out.println("7. Height");
        System.out.println("8. Exit");
        System.out.print("Enter choice: ");
    }

    private static void runIntegerTree(Scanner scanner) {
        BST<Integer> tree = new BST<Integer>();
        System.out.println("Integer tree selected.");

        while (true) {
            showMenu();
            String choice = scanner.nextLine();

            if (choice.equals("1")) {
                Integer value = readInteger(scanner, "Enter integer to insert: ");

                if (value != null) {
                    tree.insert(value);
                    System.out.println(value + " inserted.");
                }
            } else if (choice.equals("2")) {
                Integer value = readInteger(scanner, "Enter integer to delete: ");

                if (value != null) {
                    if (tree.size() == 0) {
                        System.out.println("Tree is empty. Nothing to delete.");
                    } else {
                        int removed = tree.delete(value);

                        if (removed == 0) {
                            System.out.println(value + " was not found.");
                        } else {
                            System.out.println("Deleted nodes: " + removed);
                        }
                    }
                }
            } else if (choice.equals("3")) {
                System.out.println("In-order: " + tree.inOrder());
            } else if (choice.equals("4")) {
                System.out.println("Pre-order: " + tree.preOrder());
            } else if (choice.equals("5")) {
                System.out.println("Post-order: " + tree.postOrder());
            } else if (choice.equals("6")) {
                System.out.println("Size: " + tree.size());
            } else if (choice.equals("7")) {
                System.out.println("Height: " + tree.height());
            } else if (choice.equals("8")) {
                System.out.println("Goodbye.");
                break;
            } else {
                System.out.println("Invalid menu choice.");
            }
        }
    }

    private static Integer readInteger(Scanner scanner, String message) {
        System.out.print(message);
        String text = scanner.nextLine();

        try {
            return Integer.parseInt(text);
        } catch (NumberFormatException e) {
            System.out.println("Invalid integer input.");
            return null;
        }
    }

    private static void runStringTree(Scanner scanner) {
        BST<String> tree = new BST<String>();
        System.out.println("String tree selected.");

        while (true) {
            showMenu();
            String choice = scanner.nextLine();

            if (choice.equals("1")) {
                String value = readString(scanner, "Enter string to insert: ");

                if (value != null) {
                    tree.insert(value);
                    System.out.println(value + " inserted.");
                }
            } else if (choice.equals("2")) {
                String value = readString(scanner, "Enter string to delete: ");

                if (value != null) {
                    if (tree.size() == 0) {
                        System.out.println("Tree is empty. Nothing to delete.");
                    } else {
                        int removed = tree.delete(value);

                        if (removed == 0) {
                            System.out.println(value + " was not found.");
                        } else {
                            System.out.println("Deleted nodes: " + removed);
                        }
                    }
                }
            } else if (choice.equals("3")) {
                System.out.println("In-order: " + tree.inOrder());
            } else if (choice.equals("4")) {
                System.out.println("Pre-order: " + tree.preOrder());
            } else if (choice.equals("5")) {
                System.out.println("Post-order: " + tree.postOrder());
            } else if (choice.equals("6")) {
                System.out.println("Size: " + tree.size());
            } else if (choice.equals("7")) {
                System.out.println("Height: " + tree.height());
            } else if (choice.equals("8")) {
                System.out.println("Goodbye.");
                break;
            } else {
                System.out.println("Invalid menu choice.");
            }
        }
    }

    private static String readString(Scanner scanner, String message) {
        System.out.print(message);
        String text = scanner.nextLine();

        if (text.length() == 0) {
            System.out.println("Empty string is not accepted.");
            return null;
        }

        return text;
    }
}
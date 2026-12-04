import java.util.ArrayList;
import java.util.Scanner;

public class ListMaker {

    private static ArrayList<String> list = new ArrayList<>();
    private static Scanner scan = new Scanner(System.in);

    public static void main(String[] args) {
        String[] starter = {"J. Cole", "Drake", "Akon", "bruno mars",
                "Fartquesha", "Vten", "Superidol",
                "Jayz", "Snoopdog", "Kanye"};
        for (String band : starter) {
            list.add(band);
        }

        System.out.println("Welcome to List Maker!\n");
        System.out.println("Current List:");
        printList();

        boolean done = false;
        while (!done) {
            String choice = InputHelper.getRegExString(scan,
                    "\nChoose an option from the menu:\n"
                            + "A - Add an item to the list\n"
                            + "D - Delete an item from the list\n"
                            + "P - Print the list\n"
                            + "Q - Quit the program",
                    "[AaDdPpQq]").toUpperCase();

            if (choice.equals("A")) {
                addItem();
            } else if (choice.equals("D")) {
                deleteItem();
            } else if (choice.equals("P")) {
                printList();
            } else {
                done = quit();
            }
        }
    }

    public static void addItem() {
        list.add(InputHelper.getNonZeroLenString(scan, "What would you like to add to the list?"));
    }

    public static void deleteItem() {
        if (list.isEmpty()) {
            System.out.println("The list is empty.");
            return;
        }
        int index = InputHelper.getRangedInt(scan,
                "What is the position of the item you would like to delete (Starting from 0)?",
                0, list.size() - 1);
        list.remove(index);
    }

    public static void printList() {
        for (int i = 0; i < list.size(); i++) {
            System.out.println(i + " - " + list.get(i));
        }
    }

    public static boolean quit() {
        return InputHelper.getYNConfirm(scan, "Are you sure you want to quit [Y/N]?");
    }
}


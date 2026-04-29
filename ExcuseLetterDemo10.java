import java.util.Scanner;

public class ExcuseLetterDemo10 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        ExcuseLetterStack10 stack = new ExcuseLetterStack10(10);
        int choice;
        
        do {
            System.out.println("\n=====================================");
            System.out.println("EXCUSE LETTER MANAGEMENT SYSTEM");
            System.out.println("=====================================");
            System.out.println("1. Submit Excuse Letter");
            System.out.println("2. Process Excuse Letter");
            System.out.println("3. View Latest Excuse Letter");
            System.out.println("4. Search for Letter by Student Name");
            System.out.println("5. View All Letters");
            System.out.println("6. Exit");
            System.out.print("Choose menu: ");
            choice = scan.nextInt();
            scan.nextLine();  // consume newline
            
            switch (choice) {
                case 1: // Submit Excuse Letter
                    if (!stack.isFull()) {
                        System.out.println("\n--- Submit New Excuse Letter ---");
                        System.out.print("Student ID: ");
                        String id = scan.nextLine();
                        System.out.print("Student Name: ");
                        String name = scan.nextLine();
                        System.out.print("Class Name: ");
                        String className = scan.nextLine();
                        System.out.print("Type of Excuse (S for Sick, I for Personal Reason): ");
                        char type = scan.nextLine().toUpperCase().charAt(0);
                        System.out.print("Duration (days): ");
                        int duration = scan.nextInt();
                        
                        ExcuseLetter10 letter = new ExcuseLetter10(id, name, className, type, duration);
                        stack.push(letter);
                        System.out.println("\n✓ Excuse letter for " + name + " has been submitted successfully!");
                    } else {
                        System.out.println("Cannot submit. Stack is full!");
                    }
                    break;
                    
                case 2: // Process Excuse Letter
                    System.out.println("\n--- Processing Latest Excuse Letter ---");
                    ExcuseLetter10 processed = stack.pop();
                    if (processed != null) {
                        System.out.println("Processing letter from: " + processed.name);
                        processed.display();
                        System.out.println("✓ Letter has been processed/verified!");
                    }
                    break;
                    
                case 3: // View Latest Excuse Letter
                    System.out.println("\n--- Latest Excuse Letter ---");
                    ExcuseLetter10 latest = stack.peek();
                    if (latest != null) {
                        latest.display();
                    }
                    break;
                    
                case 4: // Search for Letter
                    System.out.print("\nEnter student name to search: ");
                    String searchName = scan.nextLine();
                    stack.searchByName(searchName);
                    break;
                    
                case 5: // View All Letters
                    stack.printAll();
                    System.out.println("\nTotal letters in stack: " + stack.count());
                    break;
                    
                case 6: // Exit
                    System.out.println("\nThank you for using Excuse Letter System!");
                    break;
                    
                default:
                    System.out.println("Invalid choice! Please choose 1-6.");
            }
        } while (choice != 6);
        
        scan.close();
    }
}
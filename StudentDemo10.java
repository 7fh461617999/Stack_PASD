import java.util.Scanner;

public class StudentDemo10 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        StudentAssignmentStack10 stack = new StudentAssignmentStack10(5);
        int choice;
        
        do {
            System.out.println("\nMenu:");
            System.out.println("1. Submit Assignment");
            System.out.println("2. Grade Assignment");
            System.out.println("3. View Top Assignment");
            System.out.println("4. View All Assignments");
            System.out.println("Choose a menu: ");
            choice = scan.nextInt();
            scan.nextLine();  // consume newline
            
            switch (choice) {
                case 1:
                    if (!stack.isFull()) {
                        System.out.print("Name: ");
                        String name = scan.nextLine();
                        System.out.print("NIM: ");
                        String nim = scan.nextLine();
                        System.out.print("Class Name: ");
                        String className = scan.nextLine();
                        
                        Student10 student = new Student10(nim, name, className);
                        stack.push(student);
                        System.out.println(name + "'s assignment has been successfully submitted!!");
                    } else {
                        System.out.println("Stack is full! Cannot submit more assignments.");
                    }
                    break;
                    
                case 2:
                    Student10 graded = stack.pop();
                    if (graded != null) {
                        System.out.println("Grading assignment from " + graded.name);
                        System.out.print("Input grade (0-100): ");
                        int grade = scan.nextInt();
                        graded.grading(grade);
                        System.out.println("Assignment grade of " + graded.name + " is " + grade);
                    }
                    break;
                    
                case 3:
                    Student10 top = stack.peek();
                    if (top != null) {
                        System.out.println("The last assignment comes from " + top.name);
                    }
                    break;
                    
                case 4:
                    if (!stack.isEmpty()) {
                        System.out.println("Assignment list:");
                        System.out.println("Name\tNIM\tClass Name");
                        stack.print();
                    } else {
                        System.out.println("No assignments in stack.");
                    }
                    break;
                    
                default:
                    System.out.println("Invalid choice!");
            }
        } while (choice >= 1 && choice <= 4);
        
        scan.close();
    }
}
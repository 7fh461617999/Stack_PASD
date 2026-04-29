public class ExcuseLetterStack10 {
    ExcuseLetter10[] stack;
    int size;
    int top;
    
    // Constructor
    public ExcuseLetterStack10(int size) {
        this.size = size;
        this.top = -1;
        this.stack = new ExcuseLetter10[size];
    }
    
    boolean isFull() {
        return top == size - 1;
    }
    
    boolean isEmpty() {
        return top == -1;
    }
    
    void push(ExcuseLetter10 letter) {
        if (!isFull()) {
            top++;
            stack[top] = letter;
        } else {
            System.out.println("Stack is full! Cannot submit more letters.");
        }
    }
    
    ExcuseLetter10 pop() {
        if (!isEmpty()) {
            ExcuseLetter10 letter = stack[top];
            top--;
            return letter;
        } else {
            System.out.println("No excuse letters to process.");
            return null;
        }
    }
    
    ExcuseLetter10 peek() {
        if (!isEmpty()) {
            return stack[top];
        } else {
            System.out.println("No excuse letters in stack.");
            return null;
        }
    }
    
    // Search for letter by student name
    boolean searchByName(String name) {
        for (int i = 0; i <= top; i++) {
            if (stack[i].name.equalsIgnoreCase(name)) {
                System.out.println("Letter found!");
                stack[i].display();
                return true;
            }
        }
        System.out.println("Letter not found for student: " + name);
        return false;
    }
    
    // Display all letters
    void printAll() {
        if (isEmpty()) {
            System.out.println("No excuse letters in stack.");
            return;
        }
        
        System.out.println("\n=== All Excuse Letters ===");
        for (int i = 0; i <= top; i++) {
            System.out.println("\nLetter " + (i + 1) + ":");
            stack[i].display();
            System.out.println("------------------------");
        }
    }
    
    int count() {
        return top + 1;
    }
}
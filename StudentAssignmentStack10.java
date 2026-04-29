public class StudentAssignmentStack10 {
 Student10[] stack;
    int top, size;

    public StudentAssignmentStack10(int size) {
        this.size = size;
        stack = new Student10[size];
        top = -1;
    }

    boolean isFull() { return top == size - 1; }
    boolean isEmpty() { return top == -1; }

    void push(Student10 std) {
        if (!isFull()) stack[++top] = std;
        else System.out.println("Stack is full!");
    }

    Student10 pop() {
        if (!isEmpty()) return stack[top--];
        System.out.println("Stack is empty!");
        return null;
    }

    Student10 peek() {
        if (!isEmpty()) return stack[top];
        return null;
    }

    void print() {
        for (int i = 0; i <= top; i++)
            System.out.println(stack[i].nim + "\t" + stack[i].name);
    }
}

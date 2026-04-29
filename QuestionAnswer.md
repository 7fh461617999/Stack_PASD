## Experiment 1
1. Why stack instead of queue/list?  
Because grading happens LIFO — the last submitted is graded first. A stack directly models this behavior without extra complexity.  
  
2. Difference between push() and pop()?  
push(): Adds to top. Used when submitting assignment.  

pop(): Removes and returns top. Used when grading.  
  
3. Why check !isFull() before push()?  
Without it, you'd get an ArrayIndexOutOfBoundsException when exceeding stack capacity.  
  
4. How many assignments can be stored?  
Line: StudentAssignmentStack stack = new StudentAssignmentStack(5); → 5 assignments.  
  
5. Show first student submitted (bottom of stack)  
Add a method getBottom() in StudentAssignmentStack:  
  
Student01 getBottom() {  
    if (!isEmpty()) return stack[0];  
    return null;  
}  
6. Count current assignments  
int count() { return top + 1; }  
   
7. Real-world application  
Undo feature in text editors — each action is pushed, undo pops.  

## EXPERIMENT 2
1. Why use a stack for binary conversion?  

To convert 87 to binary:  
87 ÷ 2 = 43 remainder 1 (push 1)  
43 ÷ 2 = 21 remainder 1 (push 1)  
21 ÷ 2 = 10 remainder 1 (push 1)  
10 ÷ 2 = 5 remainder 0 (push 0)  
5 ÷ 2 = 2 remainder 1 (push 1)  
2 ÷ 2 = 1 remainder 0 (push 0)  
1 ÷ 2 = 0 remainder 1 (push 1)  
  
Now pop → 1010111 (correct binary)  
  
2. Why does this work?  
Because binary digits are calculated from last remainder to first — exactly LIFO.  




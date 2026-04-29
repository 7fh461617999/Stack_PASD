public class ExcuseLetter10 {
    String id;
    String name;
    String className;
    char typeOfExcuse;  // 'S' for Sick, 'I' for personal reasons
    int duration;       // length of leave period
    
    // Default constructor
    public ExcuseLetter10() {}
    
    // Parameterized constructor
    public ExcuseLetter10(String id, String name, String className, char typeOfExcuse, int duration) {
        this.id = id;
        this.name = name;
        this.className = className;
        this.typeOfExcuse = typeOfExcuse;
        this.duration = duration;
    }
    
    // Display excuse letter info
    void display() {
        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Class: " + className);
        System.out.println("Type: " + (typeOfExcuse == 'S' ? "Sick" : "Personal Reason"));
        System.out.println("Duration: " + duration + " day(s)");
    }
}
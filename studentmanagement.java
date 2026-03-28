import java.util.ArrayList;

class Student {
    int id;
    String name;
    int marks;

    Student(int id, String name, int marks) {
        this.id = id;
        this.name = name;
        this.marks = marks;
    }

    void display() {
        System.out.println("ID: " + id + ", Name: " + name + ", Marks: " + marks);
    }
}

public class StudentManagement {
    public static void main(String[] args) {

        ArrayList<Student> list = new ArrayList<>();

        list.add(new Student(101, "Ravi", 85));
        list.add(new Student(102, "Priya", 90));
        list.add(new Student(103, "Arun", 78));

        System.out.println("Student List:");
        for (Student s : list) {
            s.display();
        }

        int searchId = 102;
        boolean found = false;

        System.out.println("\nSearch Result:");
        for (Student s : list) {
            if (s.id == searchId) {
                s.display();
                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("Student not found");
        }
    }
}

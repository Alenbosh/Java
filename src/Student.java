public class Student {
    private int StudentId;
    private String StudentName;
    private int age;

    public Student() {
        this.StudentId = 0;
        this.StudentName = "No Name";
        this.age = 0;
    }

    public Student(int StudentId) {
        this.StudentId = StudentId;
        this.StudentName = "unknown";
        this.age = 0;
    }

    public Student(int StudentId, String StudentName) {
        this.StudentId = StudentId;
        this.StudentName = StudentName;
        this.age = 0;
    }

    public Student(int StudentId, String StudentName, int age) {
        this.StudentId = StudentId;
        this.StudentName = StudentName;
        this.age = age;
    }

    public void display() {
        System.out.println("student id : " + StudentId);
        System.out.println("student name : " + StudentName);
        System.out.println("student age : " + age);
    }

    public static void main(String[] args) {
        Student Student1 = new Student(101);
        Student Student2 = new Student(102, "Alice");
        Student Student3 = new Student(103, "Bob", 20);

        System.out.println("student1 information ");
        Student1.display();

        System.out.println("student2 information ");
        Student2.display();
        System.out.println("student3 information ");
        Student3.display();

    }
}

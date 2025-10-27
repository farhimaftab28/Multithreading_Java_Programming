//Write a program that creates a thread, prints its default name, then renames it using setName() and prints the new name.

public class RenameThread {
    public static void main(String[] args) {
        Thread t = Thread.currentThread();
        System.out.println("Default Thread Name: " + t.getName());
        t.setName("MyMainThread");
        System.out.println("New Thread Name: " + t.getName());
    }
}

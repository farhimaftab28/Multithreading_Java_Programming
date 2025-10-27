//Write a Java program to display the current thread name, priority, and thread state using the Thread class methods.

public class ThreadInfo {
    public static void main(String[] args) {
        Thread t = Thread.currentThread();
        System.out.println("Thread Name: " + t.getName());
        System.out.println("Thread Priority: " + t.getPriority());
        System.out.println("Thread State: " + t.getState());
    }
}

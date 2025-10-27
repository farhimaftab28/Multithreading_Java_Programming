//Create three threads that perform different tasks simultaneously: Thread 1 prints numbers 1–5, Thread 2 prints alphabets A–E, and Thread 3 prints symbols #–%.

class Task1 extends Thread {
    public void run() {
        for (int i = 1; i <= 5; i++) System.out.println("Number: " + i);
    }
}

class Task2 extends Thread {
    public void run() {
        for (char c = 'A'; c <= 'E'; c++) System.out.println("Alphabet: " + c);
    }
}

class Task3 extends Thread {
    public void run() {
        for (char c = '#'; c <= '%'; c++) System.out.println("Symbol: " + c);
    }
}

public class MultiTask {
    public static void main(String[] args) {
        new Task1().start();
        new Task2().start();
        new Task3().start();
    }
}

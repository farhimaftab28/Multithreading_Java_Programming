//Create a class Printer with a synchronized method printTable(int n) that prints a multiplication table. Start two threads that call this method with different values.

class Printer {
    synchronized void printTable(int n) {
        for (int i = 1; i <= 5; i++) {
            System.out.println(n + " x " + i + " = " + (n * i));
            try { Thread.sleep(500); }
            catch (Exception e) {
                System.out.println(e);
            }
        }
    }
}

class ThreadA extends Thread {
    Printer p;
    ThreadA(Printer p) { this.p = p; }
    public void run() { p.printTable(5); }
}

class ThreadB extends Thread {
    Printer p;
    ThreadB(Printer p) { this.p = p; }
    public void run() { p.printTable(7); }
}

public class SyncDemo {
    public static void main(String[] args) {
        Printer p = new Printer();
        new ThreadA(p).start();
        new ThreadB(p).start();
    }
}

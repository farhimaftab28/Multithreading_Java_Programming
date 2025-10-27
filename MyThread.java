//Write a Java program to create a thread by extending the Thread class. The thread should print "Hello from Thread" five times along with the thread name.
class MyThread extends Thread {
    public void run() {
        for (int i = 1; i <= 5; i++) {
            System.out.println("Hello from Thread - " + getName());
        }
    }

    public static void main(String[] args) {
        MyThread t1 = new MyThread();
        t1.start();
    }
}

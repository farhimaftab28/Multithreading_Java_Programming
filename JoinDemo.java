//Write a program to demonstrate the use of the join() method. One thread should finish its execution before the next thread starts.

class JoinDemo extends Thread {
    public void run() {
        for (int i = 1; i <= 3; i++)
            System.out.println(getName() + " = " + i);
    }

    public static void main(String[] args) throws InterruptedException {
        JoinDemo t1 = new JoinDemo();
        JoinDemo t2 = new JoinDemo();

        t1.start();
        t1.join(); // Wait for t1 to finish before starting t2
        t2.start();
    }
}

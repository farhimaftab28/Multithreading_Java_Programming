//Write a program to display messages showing different states of a thread (New, Runnable, Running, Waiting, Terminated).

class StateDemo extends Thread {
    public void run() {
        System.out.println("Thread is running...");
        try { Thread.sleep(1000); } catch (Exception e) {}
        System.out.println("Thread finished.");
    }

    public static void main(String[] args) throws InterruptedException {
        StateDemo t = new StateDemo();
        System.out.println("State after creation: " + t.getState());
        t.start();
        System.out.println("State after start(): " + t.getState());
        Thread.sleep(500);
        System.out.println("State while running: " + t.getState());
        t.join();
        System.out.println("State after termination: " + t.getState());
    }
}

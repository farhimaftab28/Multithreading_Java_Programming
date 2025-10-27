//Write a Java program to demonstrate a daemon thread that prints a message continuously in the background while the main thread sleeps for a few seconds

class DaemonExample extends Thread {
    public void run() {
        while (true) {
            System.out.println("Daemon thread running...");
            try { Thread.sleep(1000); } catch (Exception e) {
                System.out.println(e);
            }
        }
    }

    public static void main(String[] args) {
        DaemonExample d = new DaemonExample();
        d.setDaemon(true); // Make it daemon
        d.start();

        try { Thread.sleep(5000); } catch (Exception e) {
            System.out.println(e);
        }
        System.out.println("Main thread exiting...");
    }
}

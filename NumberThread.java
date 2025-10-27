//Write a program to create a thread that prints numbers from 1 to 5 with a delay of 1 second between each number using the sleep() method.

class NumberThread extends Thread {
    public void run() {
        try {
            for (int i = 1; i <= 5; i++) {
                System.out.println("Number: " + i);
                Thread.sleep(1000);
            }
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        new NumberThread().start();
    }
}

class Main {
    public static void main(String[] args) {
        // SingleThread singleThread = new SingleThread();
        // singleThread.createMenu();

        MultiThread multiThread = new MultiThread();
        MultiThread multiThread2 = new MultiThread();
        MultiThread multiThread3 = new MultiThread();

        multiThread.start();
        multiThread2.start();
        multiThread3.start();

    }
}
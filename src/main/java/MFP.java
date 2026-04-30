public class MFP {
    private final Object scanMonitor = new Object();
    private final Object printMonitor = new Object();


    public void scan(int pages) {
        synchronized (scanMonitor) {
            try {
                for (int i = 1; i < pages + 1; i++) {
                    Thread.sleep(1000);
                    System.out.println("Scanned " + i + "pages");
                }
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
    }

    public void print(int pages) {
        synchronized (printMonitor) {
            try {
                for (int i = 1; i < pages + 1; i++) {
                    Thread.sleep(1000);
                    System.out.println("Printed " + i + "pages");
                }
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }

        }
    }

}

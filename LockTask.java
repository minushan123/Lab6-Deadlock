class LockTask extends Thread {
    private final Object A;
    private final Object B;
    private final Object C;
    private final String name;

    LockTask(String name, Object A, Object B, Object C) {
        this.name = name;
        this.A = A;
        this.B = B;
        this.C = C;
    }

    public void run() {
        synchronized (A) {
            System.out.println(name + " acquired Lock A");
            synchronized (B) {
                System.out.println(name + " acquired Lock B");
                synchronized (C) {
                    System.out.println(name + " acquired Lock C");
                    System.out.println(name + " released all Locks");
                }
            }
        }
    }
}
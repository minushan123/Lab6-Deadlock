class LockDemo {
    public static void main(String[] args) {
        Object A = new Object();
        Object B = new Object();
        Object C = new Object();

        LockTask t1 = new LockTask("Minu Shah", A, B, C);
        LockTask t2 = new LockTask("010", A, B, C);
        LockTask t3 = new LockTask("Thread-3", A, B, C);

        t1.start();
        t2.start();
        t3.start();
    }
}
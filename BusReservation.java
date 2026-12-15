class BusReservation {
    boolean booked = false;

    synchronized void book() {
        if (!booked) {
            booked = true;
            System.out.println(Thread.currentThread().getName() + " booked seat");
        } else {
            System.out.println("Seat already booked");
        }
    }

    public static void main(String[] args) {
        BusReservation b = new BusReservation();

        // Without synchronization
        System.out.println("Without Synchronization:");

        Thread t1 = new Thread(() -> {
            if (!b.booked) {
                System.out.println("Customer 1 checking seat");
                try { Thread.sleep(100); } catch (Exception e) {}
                b.booked = true;
                System.out.println("Customer 1 booked seat");
            }
        });

        Thread t2 = new Thread(() -> {
            if (!b.booked) {
                System.out.println("Customer 2 checking seat");
                try { Thread.sleep(100); } catch (Exception e) {}
                b.booked = true;
                System.out.println("Customer 2 booked seat");
            }
        });

        t1.start();
        t2.start();

        try {
            t1.join();
            t2.join();
        } catch (Exception e) {}

        // With synchronization
        System.out.println("\nWith Synchronization:");
        b.booked = false;

        Thread t3 = new Thread(() -> b.book());
        Thread t4 = new Thread(() -> b.book());

        t3.start();
        t4.start();
    }
}
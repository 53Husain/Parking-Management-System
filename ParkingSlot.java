public class ParkingSlot {

    private static final int MAX_SLOTS = 10;
    private static int currentSlots = 0;

    public static boolean isFull() {
        return currentSlots >= MAX_SLOTS;
    }

    public static String assignSlot() {
        currentSlots++;
        return "SLOT-" + currentSlots;
    }

    public static void freeSlot() {
        if (currentSlots > 0) {
            currentSlots--;
        }
    }

    public static int getAvailableSlots() {
        return MAX_SLOTS - currentSlots;
    }
}

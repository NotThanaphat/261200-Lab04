//680610754 ธนภัทร ปิงแก้ว

public class HealthRecord {
    // Instance field to store an individual's height (in cm)
    private int height;

    // Constants defining permitted height bounds and the default fallback value (in cm)
    private static final int MIN_PERMITTED_HEIGHT = 30;
    private static final int MAX_PERMITTED_HEIGHT = 275;
    private static final int DEFAULT_HEIGHT = 165;

    // Class-level (static) fields tracking tallest, shortest, count, and average heights
    private static int tallestHeight = MIN_PERMITTED_HEIGHT;
    private static int shortestHeight = MAX_PERMITTED_HEIGHT;
    private static int counter = 0;            // Count number of HealthRecord objects
    private static double averageHeight = 0.0; // Track average height across all records

    // Constructor that initializes the record's height via setHeight and increments the counter
    public HealthRecord(int height) {
        this.setHeight(height);
        counter++;
    }

    // Returns the height of this record
    public int getHeight() {
        return height;
    }

    // Validates and sets the height, then updates global tallest, shortest, and average heights
    public void setHeight(int height) {
        // Save current height (0 if called for the first time inside the constructor)
        int previousHeight = this.height;

        // Assign the given height if within the permitted range; otherwise use DEFAULT_HEIGHT
        if (MIN_PERMITTED_HEIGHT <= height && height <= MAX_PERMITTED_HEIGHT) {
            this.height = height;
        } else {
            this.height = DEFAULT_HEIGHT;
        }

        // Update tallestHeight if this record's height is greater
        if (this.height > tallestHeight) {
            tallestHeight = this.height;
        }
        // Update shortestHeight if this record's height is smaller
        if (this.height < shortestHeight) {
            shortestHeight = this.height;
        }

        // Update averageHeight using double arithmetic to preserve precision
        if (previousHeight == 0) {
            // New object created from constructor: handle first entry vs. subsequent entries
            if (counter == 0) {
                averageHeight = this.height;
            } else {
                // y' = (y * n + x) / (n + 1), where n = counter, y = averageHeight, x = this.height
                averageHeight = (averageHeight * counter + this.height) / (counter + 1);
            }
        } else {
            // Updating an existing object: replace old height contribution without changing counter
            averageHeight = (averageHeight * counter - previousHeight + this.height) / counter;
        }
    }

    // Returns the tallest height recorded across all HealthRecord instances
    public static int getTallestHeight() {
        return tallestHeight;
    }

    // Returns the shortest height recorded across all HealthRecord instances
    public static int getShortestHeight() {
        return shortestHeight;
    }

    // Returns the average height recorded across all HealthRecord instances
    public static double getAverageHeight() {
        return averageHeight;
    }

    // Returns a formatted string containing this record's height details
    public String getDetails() {
        return "Height (cm): " + getHeight();
    }

    // Returns a formatted string showing the tallest, shortest, and average heights overall
    public static String getClassDetails() {
        return "The tallest height (cm): " + getTallestHeight() + "\n" +
                "The shortest height (cm): " + getShortestHeight() + "\n" +
                "The average height (cm): " + getAverageHeight();
    }

    // Prints the class-level height summary to the console
    public static void displayClassDetails() {
        System.out.println(getClassDetails());
    }
}
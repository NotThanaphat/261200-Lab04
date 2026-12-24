//680610754 ธนภัทร ปิงแก้ว

public class Main {
    public static void main(String[] args) {

        // Initial values before any object is created
        System.out.println(HealthRecord.getTallestHeight());  // Expected: 30
        System.out.println(HealthRecord.getShortestHeight()); // Expected: 275
        System.out.println(HealthRecord.getAverageHeight());  // Expected: 0.0

        // First valid record
        HealthRecord student1 = new HealthRecord(120);
        System.out.println(HealthRecord.getTallestHeight());  // Expected: 120
        System.out.println(HealthRecord.getShortestHeight()); // Expected: 120
        System.out.println(HealthRecord.getAverageHeight());  // Expected: 120.0

        // Second valid record (updates shortest)
        HealthRecord student2 = new HealthRecord(55);
        System.out.println(HealthRecord.getTallestHeight());  // Expected: 120
        System.out.println(HealthRecord.getShortestHeight()); // Expected: 55
        System.out.println(HealthRecord.getAverageHeight());  // Expected: 87.5

        // Invalid height (> 275): defaults to 165, updates tallest to 165
        HealthRecord student3 = new HealthRecord(280);
        System.out.println(HealthRecord.getTallestHeight());  // Expected: 165
        System.out.println(HealthRecord.getShortestHeight()); // Expected: 55
        System.out.println(HealthRecord.getAverageHeight());  // Expected: 113.33333333333333

        // Invalid height (< 30): defaults to 165
        HealthRecord student4 = new HealthRecord(20);
        System.out.println(HealthRecord.getTallestHeight());  // Expected: 165
        System.out.println(HealthRecord.getShortestHeight()); // Expected: 55
        System.out.println(HealthRecord.getAverageHeight());  // Expected: 126.25

        // Exact maximum permitted height (275)
        HealthRecord student5 = new HealthRecord(275);
        System.out.println(HealthRecord.getTallestHeight());  // Expected: 275
        System.out.println(HealthRecord.getShortestHeight()); // Expected: 55
        System.out.println(HealthRecord.getAverageHeight());  // Expected: 156.0

        // Exact minimum permitted height (30)
        HealthRecord student6 = new HealthRecord(30);
        System.out.println(HealthRecord.getTallestHeight());  // Expected: 275
        System.out.println(HealthRecord.getShortestHeight()); // Expected: 30
        System.out.println(HealthRecord.getAverageHeight());  // Expected: 135.0

        System.out.println();

        // Display individual records
        System.out.println(student1.getDetails()); // Expected: Height (cm): 120
        System.out.println(student2.getDetails()); // Expected: Height (cm): 55
        System.out.println(student3.getDetails()); // Expected: Height (cm): 165 (default, as 280 is invalid)
        System.out.println(student4.getDetails()); // Expected: Height (cm): 165 (default, as 20 is invalid)
        System.out.println(student5.getDetails()); // Expected: Height (cm): 275
        System.out.println(student6.getDetails()); // Expected: Height (cm): 30

        System.out.println();

        // Display class statistics (works with both methods)
        System.out.println(HealthRecord.getClassDetails());
        // Expected: tallest=275, shortest=30, average=135.0

        System.out.println();

        // Test updating an existing student's height (120 -> 180)
        student1.setHeight(180);
        HealthRecord.displayClassDetails();
        // Expected: tallest=275, shortest=30, average=145.0
    }
}
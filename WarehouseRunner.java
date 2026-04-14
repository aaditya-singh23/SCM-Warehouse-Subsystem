/**
 * TEST RUNNER: Entry point to verify all core warehouse logic.
 * This simulates how the system behaves without needing the real DB team yet.
 */
public class WarehouseRunner {
    public static void main(String[] args) {
        
        // Mock Implementation of Database ( No direct SQL)
        IDatabaseManager mockDb = new IDatabaseManager() {
            public int getBinCapacity(String id) { return 50; }
            public void updateStock(String s, String b, int q) {
                System.out.println("[DB] Stock " + s + " updated at " + b);
            }
            public void recordMovement(String m, String f, String t, int q) {
                System.out.println("[DB] Move " + m + " recorded: " + f + " -> " + t);
            }
        };

        // Mock Implementation of Exceptions ( Log only)
        IExceptionLogger mockLogger = (code, sev, msg) -> 
            System.out.println("[LOG] Exception: " + code + " | Severity: " + sev + " | Info: " + msg);

        // Initialize our modules
        InventoryTracker tracker = new InventoryTracker(mockDb, mockLogger);
        StorageManager storage = new StorageManager(mockDb, mockLogger);
        DispatchManager dispatch = new DispatchManager(mockDb, mockLogger);

        System.out.println("--- Starting Warehouse Core Simulation ---");

        // Test Case 1: Standard Stock Move
        tracker.moveStock("STK-101", "BIN-A", "BIN-B", 20);

        // Test Case 2: Triggering 'STOCK_UNDERFLOW'
        tracker.moveStock("STK-101", "BIN-A", "BIN-B", -5);

        // Test Case 3: Triggering 'BIN_CAPACITY_EXCEEDED'
        // Strategy finds a bin with capacity 50 (from mock), we try to put 100
        storage.allocateSpace("PROD-X", 100);

        // Test Case 4: Dispatch staging
        dispatch.stageOrder("ORD-555", "DOCK-01");

        System.out.println("--- Simulation Complete ---");
    }
}
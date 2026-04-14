public interface IDatabaseManager {
    /**
     * These methods map to our WarehouseManagementDD.csv file.
     * We use these interfaces to avoid writing direct SQL queries.
     */
    int getBinCapacity(String binId);
    void updateStock(String stockId, String binId, int quantity);
    void recordMovement(String moveId, String fromBin, String toBin, int qty);
}
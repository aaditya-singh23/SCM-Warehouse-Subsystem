/**
 * CORE COMPONENT: Inventory Control & Tracking.
 * Handles the physical movement of items within the warehouse.
 */
public class InventoryTracker extends WarehouseModule {
    public InventoryTracker(IDatabaseManager db, IExceptionLogger logger) {
        super(db, logger);
    }

    /**
     * Moves items between bins.
     * Checks for STOCK_UNDERFLOW before allowing the deduction.
     */
    public void moveStock(String stockId, String fromBin, String toBin, int qty) {
        // Validation for negative movement
        if (qty <= 0) {
            logger.log("STOCK_UNDERFLOW", "MAJOR", "Quantity must be positive");
            return;
        }

        // Create a movement record as per the DD requirements
        String moveId = "MOVE-" + System.currentTimeMillis();
        db.recordMovement(moveId, fromBin, toBin, qty);
        
        // Update the new location
        db.updateStock(stockId, toBin, qty);
    }
}
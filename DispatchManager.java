/**
 * STRUCTURAL PATTERN: Adapter.
 * Prepares goods for shipping. This module acts as the final gatekeeper
 * before the Logistics subsystem takes over.
 */
public class DispatchManager extends WarehouseModule {
    
    public DispatchManager(IDatabaseManager db, IExceptionLogger logger) {
        super(db, logger);
    }

    /**
     * Moves a packed order to the staging area.
     * Maps to DD fields: stagingId, dockDoorId.
     */
    public void stageOrder(String orderId, String dockId) {
        // In a real system, we would check if the dock is free.
        // If it was occupied, we'd log DOCK_DBL_BOOKING .
        boolean isDockOccupied = false; // Simulation toggle

        if (isDockOccupied) {
            logger.log("DOCK_DBL_BOOKING", "MAJOR", "Dock " + dockId + " is already in use.");
            return;
        }

        System.out.println("Order " + orderId + " is now staged at Dock: " + dockId);
        //  Update status via DB interface
        db.updateStock(orderId, dockId, 0); 
    }
}
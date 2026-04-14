/**
 * BEHAVIORAL PATTERN: Strategy.
 * We use this to decide which bin to use based on logic that can change.
 */
interface IStorageStrategy {
    String findBin(String productId);
}

class DefaultStorageStrategy implements IStorageStrategy {
    public String findBin(String productId) {
        return "BIN-001"; // Placeholder until actual layout is ready
    }
}

public class StorageManager extends WarehouseModule {
    private IStorageStrategy strategy;

    public StorageManager(IDatabaseManager db, IExceptionLogger logger) {
        super(db, logger);
        this.strategy = new DefaultStorageStrategy();
    }

    /**
     * Logic to allocate space for new stock.
     * Checks capacity to avoid the BIN_CAPACITY_EXCEEDED exception.
     */
    public void allocateSpace(String productId, int qty) {
        String targetBin = strategy.findBin(productId);
        int capacity = db.getBinCapacity(targetBin);

        if (qty > capacity) {
            // Mapping to our Exception List PDF
            logger.log("BIN_CAPACITY_EXCEEDED", "MAJOR", "Not enough space in " + targetBin);
        } else {
            // Record the stock update through the DB interface
            db.updateStock("NEW-STK", targetBin, qty);
        }
    }
}
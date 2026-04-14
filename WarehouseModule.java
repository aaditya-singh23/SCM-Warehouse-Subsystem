/**
 *  Using an abstract class to connect our 
 * modules to the Database and Exception subsystems.
 */
public abstract class WarehouseModule {
    protected IDatabaseManager db;
    protected IExceptionLogger logger;

    public WarehouseModule(IDatabaseManager db, IExceptionLogger logger) {
        this.db = db;
        this.logger = logger;
    }
}
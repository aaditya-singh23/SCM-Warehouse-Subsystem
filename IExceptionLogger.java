public interface IExceptionLogger {
    /** *  We just log the issues here. 
     * No corrective action is taken by this subsystem.
     */
    void log(String errorCode, String severity, String message);
}
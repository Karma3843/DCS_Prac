import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;

/**
 * This class implements the remote interface.
 * It extends UnicastRemoteObject to become a remote object.
 * This is the class that does the actual work (reversing the string).
 */
public class Reverse extends UnicastRemoteObject implements RemoteInterface {

    /**
     * The constructor for the remote object.
     * It must throw RemoteException because the superclass (UnicastRemoteObject)
     * constructor does.
     * @throws RemoteException
     */
    protected Reverse() throws RemoteException {
        // Call the superclass constructor
        super();
    }

    /**
     * The implementation of the remote method defined in the interface.
     * This method is called by the client.
     */
    @Override
    public String reverseString(String str) throws RemoteException {
        // Create a StringBuilder with the input string
        StringBuilder sb = new StringBuilder(str);
        
        // Use the built-in reverse() method
        sb.reverse();
        
        // Convert the StringBuilder back to a String and return it
        return sb.toString();
    }
}
import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;

/**
 * This is the RMI Server.
 * It creates an instance of the remote object (Reverse)
 * and binds it to a name in the RMI registry.
 */
public class Server {

    public static void main(String[] args) {
        try {
            // 1. Create the RMI Registry
            // This will start the registry on the default port (1099)
            Registry registry = LocateRegistry.createRegistry(1099);
            System.out.println("RMI Registry created.");

            // 2. Create an instance of the remote object
            Reverse robj = new Reverse();
            System.out.println("Remote object implementation created.");

            // 3. Bind the remote object to a name in the registry
            // The client will use this name ("ReverseService") to look it up.
            registry.rebind("ReverseService", robj);
            
            System.out.println("Server is running and waiting for client connections...");
            System.out.println("Bound remote object to name 'ReverseService'");

        } catch (Exception e) {
            // Handle exceptions
            System.err.println("Server exception: " + e.toString());
            e.printStackTrace();
        }
    }
}
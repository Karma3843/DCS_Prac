import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;
import java.util.Scanner;

/**
 * This is the RMI Client.
 * It looks up the remote object in the RMI registry
 * and invokes its remote method(s).
 */
public class Client {

    public static void main(String[] args) {
        
        // The client will run on the same machine as the server (localhost)
        String host = "localhost";
        
        try (Scanner sc = new Scanner(System.in)) {
            // Get the RMI Registry
            // We specify the host (localhost) and port (1099)
            Registry registry = LocateRegistry.getRegistry(host, 1099);
            System.out.println("Located RMI Registry at " + host + ":1099");

            // Look up the remote object by its bound name ("ReverseService")
            // This returns a "stub" (a proxy object) that implements the remote interface.
            RemoteInterface stub = (RemoteInterface) registry.lookup("ReverseService");
            System.out.println("Looked up remote object 'ReverseService'");

            // Prompt user for input
            System.out.print("Enter a string to reverse: ");
            String input = sc.nextLine();

            // Call the remote method on the stub
            // This is where the RMI magic happens!
            // The stub handles network communication to the server,
            // the server executes the method, and the stub returns the result.
            String reversedString = stub.reverseString(input);

            // Print the result
            System.out.println("---------------------------------");
            System.out.println("Original string: " + input);
            System.out.println("Reversed string: " + reversedString);
            System.out.println("---------------------------------");

        } catch (Exception e) {
            // Handle exceptions
            System.err.println("Client exception: " + e.toString());
            e.printStackTrace();
        }
    }
}
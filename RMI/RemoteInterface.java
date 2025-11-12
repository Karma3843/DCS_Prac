import java.rmi.Remote;
import java.rmi.RemoteException;



 
public interface RemoteInterface extends Remote {
    
     
    public String reverseString(String str) throws RemoteException;
}
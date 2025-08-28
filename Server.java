import java.rmi.Naming;
import java.rmi.registry.LocateRegistry;

public class Server {
    public static void main(String[] args) {
        try {
            // Start RMI registry on port 6000
            LocateRegistry.createRegistry(6000);

            // Create calculator object
            Calculator calculator = new CalculatorImpl();

            // Bind service in registry
            Naming.rebind("rmi://localhost:6000/CalculatorService", calculator);

            System.out.println("Server --> Calculator Service bound.");
        } catch (Exception e) {
            System.out.println("Server exception: " + e);
            e.printStackTrace();
        }
    }
}

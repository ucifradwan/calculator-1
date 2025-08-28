import java.rmi.Naming;

public class Client {
    public static void main(String[] args) {
        try {
            // Lookup calculator service from registry
            Calculator calculator = (Calculator) Naming.lookup("rmi://localhost:6000/CalculatorService");

            int result1 = calculator.add(5, 3);
            int result2 = calculator.subtract(10, 4);

            System.out.println("Client --> 5 + 3 = " + result1);
            System.out.println("Client --> 10 - 4 = " + result2);
        } catch (Exception e) {
            System.out.println("Client exception: " + e);
            e.printStackTrace();
        }
    }
}

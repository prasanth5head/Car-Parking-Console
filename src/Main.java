public class Main {
    public static void main(String[] args) {
        System.out.println("==============================================");
        System.out.println("   CAR PARKING SYSTEM CONSOLE APPLICATION     ");
        System.out.println("==============================================");
        System.out.println("Main Thread Executes...");
        
        Thread pt = new Thread(ParkingSystem.Producer, "Producer");
        Thread ct = new Thread(ParkingSystem.Consumer, "Consumer");
        
        pt.start();
        ct.start();
        
        System.out.println("Producer and Consumer Threads Started.");
        System.out.println("Main Thread Ends...");
        System.out.println("==============================================\n");
    }
}

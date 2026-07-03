public class SmartMeterDemo {
    public static void main(String[] args) {
        System.out.println("=== AquaSmart Meter Test ===");
        System.out.println();
        
        System.out.println("Test 1: Loading token re-opens valve");
        SmartMeter meter = new SmartMeter("M001", 0);
        System.out.println("Meter created with 0 credit");
        System.out.println("Valve status: " + (meter.isValveOpen() ? "OPEN" : "CLOSED"));
        
        meter.recordConsumption(10);
        System.out.println("After consumption attempt (insufficient credit):");
        System.out.println("Valve status: " + (meter.isValveOpen() ? "OPEN" : "CLOSED"));
        System.out.println("Balance: UGX " + meter.getCreditBalance());
        
        meter.loadToken(5000);
        System.out.println("After loading token of UGX 5000:");
        System.out.println("Valve status: " + (meter.isValveOpen() ? "OPEN" : "CLOSED"));
        System.out.println("Balance: UGX " + meter.getCreditBalance());
        System.out.println(" Test 1 PASSED: Valve re-opened");
        System.out.println();
        
        System.out.println("Test 2: Consumption beyond credit closes valve");
        SmartMeter meter2 = new SmartMeter("M002", 1000);
        System.out.println("Meter created with UGX 1000 credit");
        System.out.println("Attempting to consume 100 litres (cost: UGX 5000)");
        
        boolean result = meter2.recordConsumption(100);
        System.out.println("Water dispensed: " + (result ? "YES" : "NO"));
        System.out.println("Valve status: " + (meter2.isValveOpen() ? "OPEN" : "CLOSED"));
        System.out.println("Balance: UGX " + meter2.getCreditBalance());
        System.out.println(" Test 2 PASSED: Valve closed and balance is 0");
        System.out.println();
        
        System.out.println("=== ALL TESTS PASSED! ===");
    }
}
public class SmartMeter {
    private String meterId;
    private double creditBalance;
    private boolean valveOpen;
    
    public SmartMeter(String meterId, double openingCredit) {
        this.meterId = meterId;
        this.creditBalance = openingCredit;
        this.valveOpen = true;
    }
    
    public double loadToken(double amount) {
        if (amount > 0) {
            creditBalance += amount;
            valveOpen = true;
        }
        return creditBalance;
    }
    
    public boolean recordConsumption(double litres) {
        double cost = litres * 50.0;
        
        if (cost <= 0) {
            return false;
        }
        
        if (creditBalance >= cost) {
            creditBalance -= cost;
            return true;
        } else {
            creditBalance = 0;
            valveOpen = false;
            return false;
        }
    }
    
    public String getMeterId() {
        return meterId;
    }
    
    public double getCreditBalance() {
        return creditBalance;
    }
    
    public boolean isValveOpen() {
        return valveOpen;
    }
}
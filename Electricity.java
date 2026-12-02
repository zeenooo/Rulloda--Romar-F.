import javax.swing.JOptionPane;
public class Electricity {
    public static void main(String[] args) {
        String name;
        int PreviousReading, CurrentReading;
        double ElectricityConsumption,ElectricityCharge,TotalAmountToPay;

        name =JOptionPane.showInputDialog("Enter your name: ");
        PreviousReading = Integer.parseInt(JOptionPane.showInputDialog("Enter your previous reading: "));
        CurrentReading = Integer.parseInt(JOptionPane.showInputDialog("Enter your current reading: "));

        ElectricityConsumption = calculateConsumption(PreviousReading, CurrentReading);
        ElectricityCharge = calculateCharge(ElectricityConsumption);
        TotalAmountToPay = calculateTotalBillWithServiceCharge(ElectricityCharge

        JOptionPane.showMessageDialog(null, "Name: " + name + "\nPrevious Reading: " + PreviousReading + "\nCurrent Reading: " + CurrentReading + "\nElectricity Consumption: " + ElectricityConsumption + "\nElectricity Charge: " + ElectricityCharge + "\nTotal Amount to Pay: " + TotalAmountToPay);
    }
    public static int calculateConsumption(int previousReading, int currentReading) {
        return currentReading - previousReading;
    }
    public static double calculateCharge(double consumption) {
        return consumption * 12.50;
    }
    public static double calculateTotalBillWithServiceCharge(double totalBill, double serviceCharge) {
        return totalBill + serviceCharge;
    }
}
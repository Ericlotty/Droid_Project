package Droid_Project;

public class Droid {
  String name;
  int batteryLevel;
  // Constructor
  public Droid(String droidName) {
    name = droidName;
    batteryLevel = 100;
  }
  // Perform Task method
  public void performTask(String task) {
    System.out.println(name + " is performing task: " + task);
    batteryLevel -= 10;
  }
  // Energy report method
  public void energyReport() {
    System.out.println("Battery level: " + batteryLevel);
  }

  // Energy transfer method
  public void energyTransfer(Droid otherDroid) {
    this.batteryLevel -= 10;
    otherDroid.batteryLevel += 10;
    System.out.println(this.name + " transferred 10 energy to: " + otherDroid.name);
    System.out.println(this.name + "'s new battery level: " + this.batteryLevel);
    System.out.println(otherDroid.name + "'s new battery level: " + otherDroid.batteryLevel);
  }

  // Main method
  public static void main(String[] args) {
    // Instance creation
    Droid codey = new Droid("Codey");
    Droid brodey = new Droid("Brodey");
    System.out.println(codey);
    codey.performTask("Dancing");
    codey.performTask("Vacuuming");
    codey.energyReport();
    System.out.println(brodey);
    brodey.performTask("Vacuuming");
    brodey.energyReport();
    codey.energyTransfer(brodey);
  }

  public String toString() {
    return "Hello, I'm the droid: " + name;
  }
}
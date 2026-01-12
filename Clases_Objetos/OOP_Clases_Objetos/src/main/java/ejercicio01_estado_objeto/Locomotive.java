package ejercicio01_estado_objeto;

import java.util.concurrent.ThreadLocalRandom;

/**
 *
 * @author user
 */
public class Locomotive {

    // private fields
    private String manufacturer;
    private int yearManufacture;
    private int power;
    private static final double maxSpeed = 300;
    private EnergySource energySource;
    private ServiceCategory serviceCategory;
    private int numCars;
    private int totalCapacity;
    private Color color;
    private static double currentSpeed;

    static {
        currentSpeed = ThreadLocalRandom.current().nextDouble(0.0, 300.0);
    }

    public Locomotive() {
    }

    // Parametrizer constructor
    public Locomotive(String manufacturer, int yearManufacture, int power, EnergySource energySource, ServiceCategory serviceCategory, int numCars, int totalCapacity, Color color) {
        this.manufacturer = manufacturer;
        this.yearManufacture = yearManufacture;
        this.power = power;
        this.energySource = energySource;
        this.serviceCategory = serviceCategory;
        this.numCars = numCars;
        this.totalCapacity = totalCapacity;
        this.color = color;
    }

    /// --- GETTER and SETTER---
    public String getManufacturer() {
        return manufacturer;
    }

    public void setManufacturer(String manufacturer) {
        this.manufacturer = manufacturer;
    }

    public int getYearManufacture() {
        return yearManufacture;
    }

    public void setYearManufacture(int yearManufacture) {
        this.yearManufacture = yearManufacture;
    }

    public int getPower() {
        return this.power;
    }

    public void setPower(int power) {
        this.power = power;
    }

    public double getMaxSpeed() {
        return maxSpeed;
    }

    public EnergySource getEnergySource() {
        return energySource;
    }

    public void setEnergySource(EnergySource energySource) {
        this.energySource = energySource;
    }

    public ServiceCategory getServiceCategory() {
        return serviceCategory;
    }

    public void setServiceCategory(ServiceCategory serviceCategory) {
        this.serviceCategory = serviceCategory;
    }

    public int getNumCars() {
        return numCars;
    }

    public void setNumCars(int numCars) {
        this.numCars = numCars;
    }

    public int getTotalCapacity() {
        return totalCapacity;
    }

    public void setTotalCapacity(int totalCapacity) {
        this.totalCapacity = totalCapacity;
    }

    public Color getColor() {
        return color;
    }

    public void setColor(Color color) {
        this.color = color;
    }

    // método para obtener la velocidad actual
    public double getCurrentSpeed() {

        return currentSpeed;
    }

    // método paa acelerar
    public void accelerate(double amount) {

        double newSpeed = getCurrentSpeed() + amount;

        if (newSpeed > maxSpeed) {
            currentSpeed = this.maxSpeed;
            System.out.println("Warning: Speed limited to max capacity: " + currentSpeed + " km/h");

        } else {
            currentSpeed = newSpeed;
            System.out.println(
                    String.format("Accelerating to: %.2f km/h", currentSpeed)
            );
        }
    }

    // método para desacelerar
    public void decelerate(double amount) {
        double newSpeed = getCurrentSpeed() - amount;

        if (newSpeed > 0) {
            currentSpeed = newSpeed;
            System.out.println(
                    String.format("Decelerate to: %.2f km/h", currentSpeed)
            );
        } else {
            System.out.println("Warning: Not decelerate to negative speed");
        }
    }

    // método para frenar de emergencia
    public void breake() {
        currentSpeed = 0;
        System.out.println("Emergency Stop: Speed update to: " + currentSpeed + "km/h");
    }

    // metodo para calcular el tiempo de llegada
    public double calculateArrivalTime(double distance) {

        if (distance <= 0) {
            throw new IllegalArgumentException("Distance must be positive");

        }

        double speed = getCurrentSpeed();

        if (speed <= 0) {
            throw new IllegalStateException("Speed must be greater than zero");
        }
        double calculate = distance / speed;
        calculate = Math.round(calculate * 1000.0) / 1000.0;
        System.out.println(
                String.format("Arrival time is: %.3f hours", calculate)
        );

        return calculate;
    }

    // Método para mostrar en pantalla los valores de los atribuos 
    public void print() {
        System.out.println("Manufacturer= " + this.manufacturer);
        System.out.println("yearManufactue= " + this.yearManufacture);
        System.out.println("Power= " + this.power);
        System.out.println("Energy source= " + this.energySource);
        System.out.println("ServiceCategory= " + this.serviceCategory);
        System.out.println("Num cars= " + this.numCars);
        System.out.println("Total capacity= " + this.totalCapacity);
        System.out.println("Maxim Speed= " + this.maxSpeed + " km/h");
        System.out.println("Color= " + this.color);

    }

}

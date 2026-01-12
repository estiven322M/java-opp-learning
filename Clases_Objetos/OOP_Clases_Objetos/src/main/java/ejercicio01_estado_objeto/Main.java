/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejercicio01_estado_objeto;

/**
 *
 * @author user
 */
public class Main {

    public static void main(String[] args) {
        

        Locomotive train = new Locomotive(
                "Alstom", // manufacturer (String)
                2023, // yearManufacture (int)
                12000, // power (CV) - Mucha potencia
                EnergySource.ELECTRIC, // energySource (Enum)
                ServiceCategory.HIGH_SPEED, // serviceCategory (Enum)
                12, // numCars (12 vagones)
                550, // totalCapacity (550 pasajeros)
                Color.WHITE // color (Enum)
        );
        
        System.out.println(String.format("Current speed: %.2f km/h", train.getCurrentSpeed()));
        train.accelerate(80);
        train.decelerate(50);
       
        train.calculateArrivalTime(200);
        train.print();
        
        System.out.println("End to travel. Congratulations");
        train.breake();

        
    }

}

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package proyectoadapter;

/**
 *
 * @author carlosmamut1
 */
public class Main {
    public static void main(String[] args) {
        LegacyWeighingMachine oldMachine = new LegacyWeighingMachine();
        WeightInKg adapter = new WeighingMachineAdapter(oldMachine);

        ShippingCalculator calculator = new ShippingCalculator();
        double cost = calculator.calculateShipping(adapter);

        System.out.println("Shipping cost: $" + cost);
    }
}

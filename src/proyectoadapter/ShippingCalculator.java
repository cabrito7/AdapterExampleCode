/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package proyectoadapter;

/**
 *
 * @author carlosmamut1
 */
public class ShippingCalculator {
    public double calculateShipping(WeightInKg weight) {
        double weightKg = weight.getWeightInKg();
        // Calculo aleatorio, digamos que son 5 dolares por el kilito
        return weightKg * 5.0;
    }
}

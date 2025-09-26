/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package proyectoadapter;

/**
 *
 * @author carlosmamut1
 */
//Clase Adaptadora
public class WeighingMachineAdapter implements WeightInKg {
    private LegacyWeighingMachine adaptee;

    public WeighingMachineAdapter(LegacyWeighingMachine machine) {
        this.adaptee = machine;
    }

    @Override
    public double getWeightInKg() {
        double pounds = adaptee.getWeightInLbs();
        // Convierte libras a kilogramos (1 lb = 0.453592 kg)
        return pounds * 0.453592;
    }
}
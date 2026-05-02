/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package labsem04;

/**
 *
 * @author sistemas
 */
public class DroneAdaptadorDemo {
    
    public static void main(String[] args) {
        
        System.out.println("El Drone hace...");
        Drone drone = new SuperDrone();
        drone.beep();
        drone.girarRotor();
        drone.despegar();
        
        System.out.println("\nEl pato hace...");
        Pato pato = new PatoReal();
        pato.cuaquear();
        pato.volar();
        
        System.out.println("\nEl adaptador Drone hace...");
        Pato adaptador = new AdaptadorDrone(new SuperDrone());
        adaptador.cuaquear();
        adaptador.volar();

    }
}
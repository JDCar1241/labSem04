/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Other/File.java to edit this template
 */
package labsem04;

/**
 *
 * @author sistemas
 */
public class AdaptadorDrone implements Pato {
    
    private final Drone drone;
    
    public AdaptadorDrone(Drone drone) {
        this.drone = drone;
    }
    
    @Override
    public void cuaquear() {
        drone.beep();   
    }
    
    @Override
    public void volar() {
        drone.girarRotor();
        drone.despegar();
    }
}
    

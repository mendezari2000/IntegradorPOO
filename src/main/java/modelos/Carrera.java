/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelos;

public class Carrera
{
    // instance variables - replace the example below with your own
    private String nombre;
    private PlanDeEstudio plan_de_estudio;

    /**
     * @param nombre nombre de la carrera
     * @param plan_de_estudio plan de estudio de la carrera
     */
    public Carrera(String nombre, PlanDeEstudio plan_de_estudio)
    {
        // initialise instance variables
        this.nombre = nombre;
        this.plan_de_estudio = plan_de_estudio;
    }

    
    public String getNombre()
    {
        return nombre;
    }
    
    public PlanDeEstudio getPlanDeEstudio(){
        return plan_de_estudio;
    }
    
    @Override
    public String toString(){
        return "Nombre de carrera: " + nombre;
    }
}


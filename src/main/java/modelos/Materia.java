/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelos;
import java.util.*;

/**
 * Write a description of class Materia here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class Materia
{
    // instance variables - replace the example below with your own
    private String nombre;
    private boolean obligatoria;
    private byte anio;
    private byte cuatrimestre;
    private Set<Materia> correlativas = new HashSet<>();
    /**
     * @param nombre nombre de la materia
     * @param obligatoria boolean si es obligatoria u opcional
     * @param anio anio al que pertenece la materia
     * @param cuatrimestre numero de cuatrimestre al que pertenece la materia
     */
    public Materia(String nombre, boolean obligatoria, byte anio, byte cuatrimestre)
    {
        this.nombre = nombre;
        this.obligatoria = obligatoria;
        this.anio = anio;
        this.cuatrimestre = cuatrimestre;
    }

    
    public String getNombre()
    {
        return nombre;
    }
    
    @Override
    public String toString(){
        return nombre + "(Año " + anio + ", Cuatri. " + cuatrimestre + ")";
    }
    
    public boolean esObligatoria(){
        return obligatoria;
    }
    
    public byte getAnio(){
        return anio;
    }
    
    public byte getCuatrimestre(){
        return cuatrimestre;
    }
    
    public Set<Materia> getCorrelativas(){
        return Collections.unmodifiableSet(correlativas);

    }
    
    public void agregarCorrelativa(Materia m){
        if (m!=null && m!= this){
            correlativas.add(m);
        }
    }
}

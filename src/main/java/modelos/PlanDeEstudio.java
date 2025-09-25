/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelos;
import java.util.*;
import planes.*;
public class PlanDeEstudio
{
    // instance variables - replace the example below with your own
    public enum TipoDePlan {A, B, C, D, E};
    
    private TipoDePlan tipo;
    private Set<Materia> obligatorias = new HashSet<>();
    private Set<Materia> optativas = new HashSet<>();
    private int cantOptativas;
    private Strategy estrategia;
    /**
     * @param tipo tipo de plan de estudio
     * @param cantOptativas cantidad de optativas que tiene el plan de estudio
     */
    public PlanDeEstudio(TipoDePlan tipo, int cantOptativas)
    {
        this.tipo = tipo;
        this.cantOptativas = cantOptativas;
        
        switch (tipo){
            case A -> estrategia = new TipoA();
            case B -> estrategia = new TipoB();
            case C -> estrategia = new TipoC();
            case D -> estrategia = new TipoD();
            case E -> estrategia = new TipoE();
        }
    
    }

    
    
    public TipoDePlan getTipoPlan()
    {
        return tipo;
    }
    
    public int getCantidad(){
        return cantOptativas;
    }
    
    public void agregarObligatoria(Materia m){
        if (m!=null)
            obligatorias.add(m);
    }
    
    public void agregarOptativa (Materia m){
        if (m!=null)
            optativas.add(m);
    }
    
    public Set<Materia> getObligatorias(){
        return Collections.unmodifiableSet(obligatorias);
    }
    
    public Set<Materia> getOptativas(){
        return Collections.unmodifiableSet(optativas);
    }
    
    public Strategy getEstrategia(){
        return estrategia;
    }
    
    @Override
    public String toString(){
        return "Tipo de plan: " + tipo;
    }
}


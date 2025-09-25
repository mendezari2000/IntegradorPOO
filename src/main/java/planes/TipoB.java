/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package planes;
import modelos.Strategy;
import modelos.Alumno;
import modelos.Materia;

public class TipoB implements Strategy
{   @Override
    public boolean puedeCursar(Alumno alumno, Materia materia){
        if (alumno.getMateriasAprobadas().containsAll(materia.getCorrelativas())){
            System.out.println("El alumno puede cursar la materia " + materia.getNombre());
            return true;
        }
        else{
            System.out.println("El alumno no puede cursar la materia" + materia.getNombre());
            return false;
        } 
    }
}

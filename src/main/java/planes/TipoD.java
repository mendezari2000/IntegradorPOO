/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package planes;

import java.util.HashSet;
import java.util.Set;
import modelos.Alumno;
import modelos.Materia;
import modelos.PlanDeEstudio;
import modelos.Strategy;
/**
 *
 * @author mende
 */
public class TipoD implements Strategy{
    @Override
     public boolean puedeCursar(Alumno alumno, Materia materia){
    
    // correlativas regularizadas
        if (!alumno.getMateriasRegularizadas().containsAll(materia.getCorrelativas()))
            return false;

    // finales aprobados de todas las materias del plan en los 5 cuatrimestres previos
        PlanDeEstudio plan = alumno.getCarrera().getPlanDeEstudio();
        Set<Materia> previas3 = materiasPrevias(plan, materia, 3);
        return alumno.getMateriasAprobadas().containsAll(previas3);
    }

    private Set<Materia> materiasPrevias(PlanDeEstudio plan, Materia mat, int nPrevios) {
        int cuatObj = mat.getCuatrimestre();  
        Set<Materia> todas = new HashSet<>();
        todas.addAll(plan.getObligatorias());
        todas.addAll(plan.getOptativas()); 

        Set<Materia> res = new HashSet<>();
        for (Materia m : todas) {
            if (m == mat) continue; 
            int delta = cuatObj - m.getCuatrimestre(); 
            if (delta >= 1 && delta <= nPrevios) res.add(m);
        }
        return res;
    }
}

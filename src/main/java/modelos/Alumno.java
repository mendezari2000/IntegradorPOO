/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelos;
import java.util.Set;
import java.util.HashSet;

public class Alumno
{
    private String nombre;
    private String apellido;
    private boolean finalizoCarrera;
    private Carrera carrera;
    private Set<Materia> materiasAprobadas = new HashSet<>();
    private Set<Materia> materiasRegularizadas= new HashSet<>();
    private Set<Materia> materiasCursando= new HashSet<>();
    
    /**
     * @param nombre nombre del alumno
     * @param apellido apellido del alumno
     * @param carrera carrera del alumno
     */
    public Alumno(String nombre, String apellido, Carrera carrera)
    {
        this.nombre = nombre;
        this.apellido = apellido;
        this.carrera = carrera;
    }

    
    public void regularizar (Materia m){
        if (m!=null){
            materiasRegularizadas.add(m);
        }
    }
    
    public void aprobar (Materia m){
        if (m!=null){
            materiasAprobadas.add(m);
            materiasRegularizadas.remove(m);
        }
    }
    public boolean puedeCursar(Materia m){
        if (carrera==null) return false;
        return carrera.getPlanDeEstudio().getEstrategia().puedeCursar(this, m);
    }
    
    public boolean inscribirAMateria(Materia m){
        if (m == null) return false;
        if (puedeCursar(m)){
            materiasCursando.add(m);
            return true;
        }
        return false;
    }
    
    public Set<Materia> materiasHabilitadas() {
        Set<Materia> res = new HashSet<>();
        if (carrera==null || carrera.getPlanDeEstudio() == null) return res;
        PlanDeEstudio p = carrera.getPlanDeEstudio();
        for (Materia m : p.getObligatorias()) if (puedeCursar(m)) res.add(m);
        for (Materia m : p.getOptativas())   if (puedeCursar(m)) res.add(m);
        return res;
}

    public boolean terminoCarrera() {
        if (carrera==null || carrera.getPlanDeEstudio() == null) return false;
        PlanDeEstudio p = carrera.getPlanDeEstudio();
        if (!getMateriasAprobadas().containsAll(p.getObligatorias())) return false;
        int optAprob = 0;
        for (Materia opt : p.getOptativas()) if (getMateriasAprobadas().contains(opt)) optAprob++;
        return optAprob >= p.getCantidad();
}
    public void aprobarCursada(Materia m){
        if (m == null) return;
        regularizar(m);
    }
    
    public void aprobarFinal (Materia m){
        if (m == null) return;
        aprobar(m);
    }
    
    public void promocionar (Materia m){
        if (m == null) return;
        aprobar(m);
    }
    
    public boolean tieneCursadaAprobada(Materia m){
        return materiasRegularizadas.contains(m) || materiasAprobadas.contains(m);
    }

    public boolean tieneMateriaAprobada(Materia m){
        return materiasAprobadas.contains(m);
    }
    
    public void setCarrera (Carrera carrera){
        this.carrera = carrera;
    }
    @Override
    public String toString(){
        return nombre + " " + apellido;
    }
    
    public boolean getFinalizoCarrera(){
        return finalizoCarrera;
    }
    
    public Carrera getCarrera(){
        return carrera;
    }
    
    public Set<Materia> getMateriasAprobadas(){
        return materiasAprobadas;
    }
    
    public Set<Materia> getMateriasRegularizadas(){
        return materiasRegularizadas;
    }
    public Set<Materia> getMateriasCursando(){
        return materiasCursando;
    }
}
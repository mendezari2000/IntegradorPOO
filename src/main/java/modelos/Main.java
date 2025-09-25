package modelos;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        
        List<Alumno> alumnos = new ArrayList<>();
        List<Materia> materias = new ArrayList<>();
        List<PlanDeEstudio> planes = new ArrayList<>();
        List<Carrera> carreras = new ArrayList<>();

        

        Materia prog1 = new Materia("Programación I", true, (byte)1, (byte)1);
        Materia prog2 = new Materia("Programación II", true, (byte)1, (byte)2);
        prog2.agregarCorrelativa(prog1);
        
        materias.add(prog1);
        materias.add(prog2);

        PlanDeEstudio plan = new PlanDeEstudio(PlanDeEstudio.TipoDePlan.A, 0);
        plan.agregarObligatoria(prog1);
        plan.agregarObligatoria(prog2);
        
        planes.add(plan);

        System.out.println("DEBUG Plan creado: tipo=" + plan.getTipoPlan() +
            " estrategia=" + (plan.getEstrategia() == null ? "<NULL>" : plan.getEstrategia().getClass().getSimpleName()));

        Carrera sistemas = new Carrera("Lic. en Sistemas", plan);
        carreras.add(sistemas);

        Alumno juan = new Alumno("Juan", "Perez", sistemas);
        alumnos.add(juan);
       

        juan.regularizar(prog1);

        System.out.println("Tras regularizar Prog I...");
        System.out.println("¿Juan puede cursar Prog I? " + juan.puedeCursar(prog1));
        System.out.println("¿Juan puede cursar Prog II? " + juan.puedeCursar(prog2));
        
        System.out.println("prog1 ref=" + System.identityHashCode(prog1));
        System.out.println("correlativas de Prog2:");
        for (Materia c : prog2.getCorrelativas()) {
            System.out.println("  - " + c.getNombre() + " ref=" + System.identityHashCode(c));
        }

        juan.regularizar(prog1);

        System.out.println("regularizadas de Juan:");
        for (Materia r : juan.getMateriasRegularizadas()) {
            System.out.println("  - " + r.getNombre() + " ref=" + System.identityHashCode(r));
        }

        System.out.println("Test containsAll? " + 
            juan.getMateriasRegularizadas().containsAll(prog2.getCorrelativas()));

        javax.swing.SwingUtilities.invokeLater(() ->
            new iu.MenuPrincipal(alumnos, materias, planes, carreras).setVisible(true)
        );
    }
    
        
}

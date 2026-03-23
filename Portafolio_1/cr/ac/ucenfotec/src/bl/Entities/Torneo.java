package bl.Entities;
import java.util.*;

public class Torneo {
    private static int contador = 1;

    //Encapsulamiento
    private int id;
    private String nombre;
    private String premio;
    private ArrayList<Participante> participantes; //agregacion
    private ArrayList<Competencia> competencias; //composicion

    Torneo(){}

    public Torneo(String nombre, String premio) {
        this.id = contador++;
        this.nombre = nombre;
        this.premio = premio;
        this.participantes = new ArrayList<>();
        this.competencias = new ArrayList<>();
    }

    public void agregarParticipante(Participante p){
        participantes.add(p);
    }

    //Composicion: la competencia se crea dentro
    public void crearCompetencia(ArrayList<Participante> participantesCompetencia, int duracionMinutos){
        ArrayList<Participante> copia = new ArrayList<>(participantesCompetencia);

        Competencia c = new Competencia(copia, duracionMinutos);
        competencias.add(c);
    }

    public int getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getPremio() {
        return premio;
    }

    public void setPremio(String premio) {
        this.premio = premio;
    }

    public ArrayList<Participante> getParticipantes() {
        return participantes;
    }

    public ArrayList<Competencia> getCompetencias() {
        return competencias;
    }

    @Override
    public String toString() {
        return "Torneo{" +
                "ID: " + id +
                "\nNombre del torneo:" + nombre +
                "\nPremio: " + premio +
                "\nParticipantes del torneo: " + participantes +
                "\nCompetencias: " + competencias +
                '}';
    }
}

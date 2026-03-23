package bl.Entities;
import java.util.*;

public class Competencia {

    //Encapsulamiento
    private static int contador = 1;

    private int id;
    private ArrayList<Participante> participantes; //Asociacion con jugador
    private int duracionMinutos;

    public Competencia(){}

    public Competencia(ArrayList<Participante> participantes, int duracionMinutos) {
        this.id = contador++;
        this.participantes = participantes;
        this.duracionMinutos = duracionMinutos;
    }

    public ArrayList<Participante> getParticipantes() {
        return participantes;
    }

    public int getDuracionMinutos() {
        return duracionMinutos;
    }

    @Override
    public String toString() {
        return "Competencia{" +
                "ID: " + id +
                "\nParticipantes: " + participantes +
                "\nDuracion de la competencia: " + duracionMinutos + " minutos" +
                '}';
    }
}

package dl;
import bl.Entities.*;

import java.lang.reflect.Array;
import java.util.*;

public class Data {

    static Data db = new Data();
    private ArrayList<Participante> totalParticipantes;
    private ArrayList<Torneo> totalTorneos;

    public Data(){
        totalParticipantes = new ArrayList<>();
        totalTorneos = new ArrayList<>();
    }

    //REGISTAR DATOS
    public void registrarParticipante(Participante p){
        totalParticipantes.add(p);
    }

    public void registrarTorneo(Torneo t){
        totalTorneos.add(t);
    }

    //IMPRIMIR DATOS
    public ArrayList<Participante> getTotalParticipantes(){
        return totalParticipantes;
    }

    public ArrayList<Torneo> getTotalTorneos(){
        return totalTorneos;
    }
}
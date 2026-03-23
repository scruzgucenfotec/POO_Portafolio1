package bl.Logic;

import bl.Entities.*;
import dl.Data;

import java.util.ArrayList;

public class Service {

    private Data db;

    public Service() {
    }

    public void setDb(){
        if (db == null){
            db = new Data();
        }
    }

    //INSERTAR PARTICIPANTE
    public void insertarParticipante(String nombre, int cedula){
        setDb(); //Verifica si existe una base de datos activa
        Participante tmpParticipante = new Participante(nombre, cedula); //Se crea el nuevo objeto
        db.registrarParticipante(tmpParticipante); //Envia el objeto instanciado a Data
    }

    //INSERTAR TORNEO
    public void insertarTorneo(String nombre, String premio){
        setDb(); //Verifica si existe una base de datos activa
        Torneo tmpTorneo = new Torneo(nombre, premio); //Se crea el nuevo objeto
        db.registrarTorneo(tmpTorneo); //Envia el objeto instanciado a Data
    }

    //BUSCAR TORNEO (TRABAJA PARA INSERTAR COMPETENCIA)
    public Torneo buscarTorneo(int id){
        for (Torneo t : db.getTotalTorneos()){ //Recorre el ArrayList de los torneos registrados
            if (t.getId() == id){ //Si el id ingresado por el usuario coincide con el id de algun torneo,
                return t; //retorna el id del torneo.
            }
        }
        return null; //retorna null, lo que significa que no existe el id.
    }

    //INSERTAR COMPETENCIA
    public Boolean insertarCompetencia(int idTorneo, int duracion){//Es boolean para que retorne validaciones a la UI
        setDb(); //Verifica si existe una base de datos activa

        Torneo t = buscarTorneo(idTorneo); //t toma el valor del resultado de buscarTorneo

        if (t == null){ //Si es null, retorna falso y no completa el registro de la competencia.
            return false;
        }

        if (participantesTemp.size() < 2){ //Si no hay al menos 2 jugadores, retorna falso.
            return false;
        }

        //Se crea la competencia dentro del torneo
        t.crearCompetencia(participantesTemp, duracion); //Llama el metodo de Torneo
        for (Participante p : participantesTemp){ //Por cada participante en el ArrayList temporal
            t.agregarParticipante(p);//agrega la competencia al torneo
        }
        participantesTemp.clear(); //Limpia el ArrayList para el proximo registro
        return true; //Retorna verdadero (Se completa el registro).
    }

    //LISTAR PARTICIPANTES
    public ArrayList<String> listarParticipantes(){
        ArrayList<String> lista = new ArrayList<>();
        if (db.getTotalParticipantes().size() > 0) { //Si hay al menos un participante registrado
            for (Participante p : db.getTotalParticipantes()){ //Recorre los usuarios registrados
                lista.add(p.toString());
            }
        } else {
            lista.add("No hay participantes registrados.");
        }
        return lista;
    }

    //LISTAR TORNEOS
    public ArrayList<String> listarTorneos(){

        ArrayList<String> lista = new ArrayList<>();
        if (db.getTotalTorneos().size() > 0) { //Si hay al menos un participante registrado
            for (Torneo t : db.getTotalTorneos()){ //Recorre los usuarios registrados
                lista.add(t.toString());
            }
        } else {
            lista.add("No hay torneos registrados.");
        }
        return lista;
    }

    //-----------------------------------------------------------------------------------------------------------------
    //Los métodos siguientes ayudan en la funcionalidad del sistema.
    //-----------------------------------------------------------------------------------------------------------------

    //VERIFICAR SI HAY TORNEOS REGISTRADOS
    public boolean hayTorneos(){
        setDb(); //Verifica si existe una base de datos activa
        if (db.getTotalTorneos().isEmpty()){ //Si no hay torneos registrados
            return false;
        }
        return true;
    }

    //VERIFICAR SI EXISTE TORNEO POR ID
    public boolean verificarTorneoId(int id){
        setDb(); //Verifica si existe una base de datos
        for (Torneo t: db.getTotalTorneos()){ //Recorre la lista
            if (t.getId() == id){ //Si el id ingresado por el usuario coincide
                return true; //Si existe
            }
        }
        return false; //No existe
    }

    //BUSCAR PARTICIPANTE
    public boolean buscarParticipante(int cedula){
        setDb(); //Verifica si hay una base de datos activa
        for (Participante p: db.getTotalParticipantes()){ //Recorre la lista
            if (p.getCedula() == cedula){ //Si la cedula ingresada coincide
                return true;
            }
        }
        return false;
    }

    //VERIFICAR QUE LA DURACION NO SEA UN VALOR NEGATIVO
    public boolean verificarDuracion(int duracion){
        if (duracion <= 0){
            return false;
        }
        return true;
    }

    //VERIFICAR CANTIDAD DE PARTICIPANTES PARA UNA COMPETENCIA
    public boolean verificarCantidadParticipantes(int cantidad){
        if (db.getTotalParticipantes().size() < cantidad){ //Si el usuario ingresa una cantidad mayor a la del total de registrados
            return false;
        }
        return true;
    }

    //VERIFICAR SI HAY AL MENOS 2 PARTICIPANTES REGISTRADOS
    public boolean minimoDosParticipantes(){
        if (db.getTotalParticipantes().size() >= 2){ //Si hay al menos 2 participantes registrados
            return true;
        }
        return false;
    }

    //Este ArrayList temporal nos permitira agregar los participantes a las competencias.
    private ArrayList<Participante> participantesTemp = new ArrayList<>();

    //AGREGAR PARTICIPANTES A COMPETENCIA
    public void agregarParticipanteCompetencia(int cedula){
        setDb(); //Verifica si hay base de datos activa
        for (Participante p : db.getTotalParticipantes()){ //Recorre la lista
            if (p.getCedula() == cedula){ //Si la cedula ingresada coincide
                participantesTemp.add(p); //Agrega el participante al ArrayList temporal
                break;
            }
        }
    }

    //VERIFICAR QUE NO HAYAN PARTICIPANTES REPETIDOS EN COMPETENCIAS
    public boolean verificarCedulaCompetencia(int cedula){
        setDb(); //Verifica si hay base de datos activa
        for (Participante p : participantesTemp){ //Recorre la lista
            if (p.getCedula() == cedula){ //Si la cedula coincide
                return true;
            }
        }
        return false;
    }
}
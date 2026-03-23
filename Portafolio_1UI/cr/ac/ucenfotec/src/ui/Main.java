package ui;

import bl.Logic.Service;
import java.io.*;

public class Main {

    static BufferedReader in = new BufferedReader(new InputStreamReader(System.in));
    static PrintStream out = System.out;
    static Service myService = new Service();

    //MAIN
    public static void main(String[] args) throws IOException {
        while (true) {
            mostrarMenu();
        }
    }

    //RUTINA PARA MOSTRAR MENU
    public static void mostrarMenu() throws IOException {

        int opcion = -1;

        do {
            out.println("----------MENU----------");
            out.println("1. Registrar participante");
            out.println("2. Registrar torneo");
            out.println("3. Registrar partida");
            out.println("4. Ver datos");
            out.println("0. Salir");
            out.println("------------------------");
            out.println("Digite la opción: ");

            opcion = Integer.parseInt(in.readLine());
            procesarOpcion(opcion);

        } while (opcion != 0);
    }

    //RUTINA PARA PROCESAR OPCION
    public static void procesarOpcion(int opcion) throws IOException {
        switch (opcion) {
            case 1:
                registrarParticipante();
                break;
            case 2:
                registrarTorneo();
                break;
            case 3:
                registrarCompetencia();
                break;
            case 4:
                verDatos();
                break;
            case 0:
                out.println("Fin del programa...");
                System.exit(opcion);
            default:
                out.println("Por favor, ingrese una opcion valida");
                break;
        }
    }

    //REGISTRAR JUGADOR
    public static void registrarParticipante() throws IOException{

        out.println("Ingrese el nombre del participante: ");
        String nombre = in.readLine();

        out.println("Ingrese la identificación: ");
        int cedula = Integer.parseInt(in.readLine());

        if (myService.buscarParticipante(cedula)){ //Si el resultado de Service es true (Si ya hay un participante registrado con la cedula ingresada).
            out.println("Ya hay un usuario registrado con esa identificación.");
            return;
        }

        myService.insertarParticipante(nombre, cedula);
        out.println("Participante registrado correctamente.");
    }

    //REGISTRAR TORNEO
    public static void registrarTorneo() throws IOException{

        out.println("Ingrese el nombre del torneo: ");
        String nombre = in.readLine();

        out.println("Ingrese el premio: ");
        String premio = in.readLine();

        myService.insertarTorneo(nombre, premio);
        out.println("Torneo registrado correctamente.");
    }

    //REGISTRAR COMPETENCIA
    public static void registrarCompetencia() throws IOException{

        if (!myService.hayTorneos()){ //Si Service confirma que no hay torneos registrados
            out.println("Necesita registrar un torneo.");
            return;
        }

        verTorneos(); //Imprime la lista de torneos registrados
        out.println("Seleccione un torneo por su ID: "); //Los torneos se separan por ID
        int id = Integer.parseInt(in.readLine());

        if (!myService.verificarTorneoId(id)){ //Si Service confirma que el ID ingresado no existe
            out.println("El ID ingresado no existe.");
            return;
        }

        out.println("Ingrese la cantidad de minutos que durará la competencia: ");
        int duracion = Integer.parseInt(in.readLine());

        //Si Service confirma que el ingreso de duración fue mayor o igual a 0
        if (!myService.verificarDuracion(duracion)){
            out.println("Ingreso de duración invalida.");
            return;
        }

        out.println("Ingrese la cantidad de participantes para la competencia: ");
        int cantidad = Integer.parseInt(in.readLine());

        //Si Service confirma que se ingreso una cantidad de participantes que no existe (ejemplo: usuario ingresa 3 cuando hay solo 2).
        if (!myService.verificarCantidadParticipantes(cantidad)){
            out.println("No existe esa cantidad de participantes registrados.");
            return;
        }

        //Si Service confirma que no hay 2 participantes registrados
        if (!myService.minimoDosParticipantes()){
            out.println("Necesitas al menos 2 participantes registrados.");
            return;
        }

        //Registra los participantes a la competencia según la cantidad
        for (int i = 1; i <= cantidad; i++){
            verParticipantes();
            out.println("Seleccione un participante por su cédula: ");
            int cedula = Integer.parseInt(in.readLine());

            //Si Service confirma que la cedula ingresada ya esta registrada en la competencia.
            if (myService.verificarCedulaCompetencia(cedula)){
                out.println("No se pueden repetir participantes.");
                i--; //Cuando ponemos i--, vuelve a repetir el ciclo para que se ingrese una opcion valida.
                continue;
            }

            //Si Service confirma que la cedula ingresada no existe
            if (!myService.buscarParticipante(cedula)){
                out.println("El participante no se encuentra registrado.");
                i--; //Cuando ponemos i--, vuelve a repetir el ciclo para que se ingrese una opcion valida.
                continue;
            } else {
                myService.agregarParticipanteCompetencia(cedula);
                out.println("Se registro el participante a la competencia ("+(i+"/"+cantidad)+").");
            }
        }
        myService.insertarCompetencia(id, duracion);
    }

    //VER DATOS
    public static void verDatos(){
        out.println("--PARTICIPANTES--");
        for (String p : myService.listarParticipantes()){
            out.println(p);
        }
        out.println("--TORNEOS--");
        for (String t : myService.listarTorneos()){
            out.println(t);
        }
    }

    //Estas rutinas son para listar los datos registrados para seleccionarlos.
    public static void verParticipantes(){
        for (String p : myService.listarParticipantes()){
            out.println(p);
        }
    }

    public static void verTorneos(){
        out.println(myService.listarTorneos());
    }
}
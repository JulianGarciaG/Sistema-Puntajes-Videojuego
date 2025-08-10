import java.util.Scanner;

/**
 * @autor: Julian Andres Garcia Galeano
 * @fecha: 15/10/2024
 * @descripcion: Prograa que simula las operaciones basicas un guardado de puntajes de un videojuego
 */
public class PuntajeJugador {
    private static String[] sJugadoresJAGG = new String[10];//almacena el nombre de los jugadores

    private static int[] iPuntajesJAGG = {Integer.MIN_VALUE, Integer.MIN_VALUE,Integer.MIN_VALUE,Integer.MIN_VALUE,
                           Integer.MIN_VALUE,Integer.MIN_VALUE,Integer.MIN_VALUE,Integer.MIN_VALUE,
                           Integer.MIN_VALUE,Integer.MIN_VALUE};//almacena la cantidad de jugadores

    public static void main(String[] args) {
        String sRespuestaJAGG;
        String sNombreJugadorJAGG;
        int iPuntajeJAGG;
        Scanner scJAGG = new Scanner(System.in);

        System.out.println("Programa que almcaena los 10 primeros puntajes de un juego en linea");
        System.out.print("desea ingresar el puntaje de un jugador? [S/N] ");
        sRespuestaJAGG = validarRespuestaJAGG();
        while (sRespuestaJAGG.equalsIgnoreCase("S")) {
            System.out.print("Ingrese el nombre del jugador: ");
            sNombreJugadorJAGG = scJAGG.nextLine();

            System.out.print("Ingrese el puntaje del jugador: ");
            iPuntajeJAGG = validarPuntuacionJAGG();

            insertarPuntajeJAGG(iPuntajeJAGG, sNombreJugadorJAGG);

            System.out.print("desea ingresar el puntaje de un jugador? [S/N] ");
            sRespuestaJAGG = validarRespuestaJAGG();

        }
        System.out.print("Has elegido la respuesta: " + sRespuestaJAGG);
    }//fin del metodo main

    private static void insertarPuntajeJAGG(int iPuntajeJAGG, String sNombreJugadorJAGG){
        int iIndiceJAGG;

        iIndiceJAGG = 0;

        while (iIndiceJAGG < iPuntajesJAGG.length && iPuntajesJAGG[iIndiceJAGG] != Integer.MIN_VALUE) {
            iIndiceJAGG ++;
            System.out.println(iIndiceJAGG);
        }
        if (iIndiceJAGG < iPuntajesJAGG.length) {
            iPuntajesJAGG[iIndiceJAGG] = iPuntajeJAGG;
            sJugadoresJAGG[iIndiceJAGG] = sNombreJugadorJAGG;
            ordenarpuntajesJAGG(iPuntajesJAGG);
        }else{
            if (iPuntajeJAGG > iPuntajesJAGG[iPuntajesJAGG.length-1]) {
                iPuntajesJAGG[iPuntajesJAGG.length-1] = iPuntajeJAGG;
                ordenarpuntajesJAGG(iPuntajesJAGG);
            }
            System.out.println("El arreglo se encuentra almorzado");

        }
        imprimirJugadoresJAGG(iPuntajeJAGG, sNombreJugadorJAGG);
        // for (int i = 0; i < iPuntajesJAGG.length; i++){
        //     if (iPuntajesJAGG[i] != Integer.MIN_VALUE) {
        //         System.out.printf("Puntaje %d = %s: %d\n", i+ 1, sJugadoresJAGG[i], iPuntajesJAGG[i]); 
        //     }else{
        //         break;
        //     }

        // }
    }//fin del metodo Insertr puntaje

    private static void imprimirJugadoresJAGG(int iPuntajeJAGG, String sNombreJugadorJAGG){
        for (int i = 0; i < iPuntajesJAGG.length; i++) {
            if (iPuntajesJAGG[i] != Integer.MIN_VALUE) {
                // Imprime el encabezado de la tabla una sola vez
                if (i == 0) {
                    System.out.println("+-----------------+--------+");
                    System.out.println("|     NOMBRE      | PUNTAJE|");
                    System.out.println("+-----------------+--------+");
                }
                // Imprimir cada fila de la tabla
                System.out.printf("| %-15s | %6d |\n", sJugadoresJAGG[i], iPuntajesJAGG[i]);
            } else {
                break;
            }
        }
        // Imprimir la línea final de la tabla
        System.out.println("+-----------------+--------+");
        
    }

    private static void ordenarpuntajesJAGG(int[] iPuntajesJAGG){
        int iTemporalJAGG;
        String sTempNombreJAGG;
        
        //ordamiento tipo burbuja
        for(int i = 0; i < iPuntajesJAGG.length - 1; i++){
            for(int j = i+1; j < iPuntajesJAGG.length; j++){
                if (iPuntajesJAGG[j] > iPuntajesJAGG[i]) {
                    iTemporalJAGG = iPuntajesJAGG[i];
                    iPuntajesJAGG[i] = iPuntajesJAGG[j];
                    iPuntajesJAGG[j] = iTemporalJAGG;

                    //ordenar nombres
                    sTempNombreJAGG = sJugadoresJAGG[j];
                    sJugadoresJAGG[j] = sJugadoresJAGG[j + 1];
                    sJugadoresJAGG[j + 1] = sTempNombreJAGG;


                }

            }
        }
    }
        


    private static int validarPuntuacionJAGG(){
        Scanner scJAGG;
        String sPuntJAGG;
        int iPuntJAGG;

        scJAGG = new Scanner(System.in);
        sPuntJAGG = scJAGG.nextLine();
        while (true) {
            try{
                iPuntJAGG = Integer.parseInt(sPuntJAGG);
                break;
            }catch (NumberFormatException nfex){
                System.out.println("Error: Puntaje no valido... Intentelo denuevo");
            }
            System.out.print("Ingrese el puntaje del jugador: ");
            sPuntJAGG = scJAGG.nextLine();
        }
        return iPuntJAGG;
    }//fin del metodo validarPuntuacion


    private static String validarRespuestaJAGG(){
        Scanner scJAGG;
        String sRespuestaJAGG;

        scJAGG = new Scanner(System.in);
        sRespuestaJAGG = scJAGG.nextLine();

        while ((!sRespuestaJAGG.equalsIgnoreCase("N")) && (!sRespuestaJAGG.equalsIgnoreCase("S"))) {
            System.out.println("Respuesta no valida intentalo de nuevo...");
            System.out.print("Desea ingresar el puntaje de un jugador?: ");
        }
        return sRespuestaJAGG;
    }//Fin del metodo validar Respuesta
}//fin de la clase 

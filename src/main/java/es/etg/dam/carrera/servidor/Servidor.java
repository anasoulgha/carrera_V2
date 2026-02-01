package es.etg.dam.carrera.servidor;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.ServerSocket;
import java.net.Socket;

import es.etg.dam.carrera.partida.Carrera;
import es.etg.dam.carrera.partida.Jugador;

public class Servidor {

 
    private static final int PUERTO = 8080;
    private static final int NUM_JUGADORES = 4;

    private static final String MSG_ESPERA = "Servidor esperando jugadores...";
    private static final String MSG_CONECTADO = "Jugador conectado: ";
    private static final String MSG_OK = "OK\n";
    private static final String MSG_INICIO_CARRERA = "Comienza la carrera...";

    public static void main(String[] args) {

        try (ServerSocket server = new ServerSocket(PUERTO)) {

            Jugador[] jugadores = new Jugador[NUM_JUGADORES];
            int contador = 0;

            System.out.println(MSG_ESPERA);

            while (contador < NUM_JUGADORES) {

                Socket socket = server.accept();
                BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));

                String nombre = in.readLine();

                Jugador jugador = new Jugador(nombre, 0, socket);
                jugadores[contador] = jugador;

                socket.getOutputStream().write(MSG_OK.getBytes());

                System.out.println(MSG_CONECTADO + nombre);
                contador++;
            }

            System.out.println(MSG_INICIO_CARRERA);
            Thread hiloCarrera = new Thread(new Carrera(jugadores));
            hiloCarrera.start();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

package co.edu.unipiloto.gaschat;

import java.util.ArrayList;

public class ChatStorage {

    public static ArrayList<String> mensajes = new ArrayList<>();

    public static void agregarMensaje(String mensaje){
        mensajes.add(mensaje);
    }

    public static String obtenerHistorial(){
        StringBuilder historial = new StringBuilder();

        for(String m : mensajes){
            historial.append(m).append("\n");
        }

        return historial.toString();
    }
}
package es.etg.dam;

import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;

public class Emisor {

    public static int PUERTO = 8888;

    public static void main(String[] args) throws IOException {
        //Obtener la dirección del equipo
        try (DatagramSocket sSocket = new DatagramSocket()) {
            //Obtener la dirección del equipo
            InetAddress equipo = InetAddress.getByName("localhost");

            byte[] mensaje = "Hola Mundo!".getBytes();
            DatagramPacket msg = new DatagramPacket(mensaje, mensaje.length, equipo, PUERTO);

            sSocket.send(msg);
        }
    }
}

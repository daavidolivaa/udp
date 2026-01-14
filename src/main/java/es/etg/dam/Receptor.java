package es.etg.dam;

import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;

public class Receptor {

    public static int PUERTO = 8888;

    public static void main(String[] args) throws IOException {

        try (DatagramSocket sSocket = new DatagramSocket(PUERTO)) {
            byte[] cadena = new byte[20];

            DatagramPacket msg = new DatagramPacket(cadena, cadena.length);

            sSocket.receive(msg);

            String datos = new String(msg.getData(), 0, msg.getLength());

            System.out.println("\tMensaje: " + datos);
        }
    }
}

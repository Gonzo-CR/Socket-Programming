import exercise.DataMessage;
import org.junit.Test;
import solution.RetransmissionDatagramSocket;

import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.net.SocketTimeoutException;
import java.util.*;

import static junit.framework.TestCase.assertEquals;
import static org.junit.Assert.*;

public class RetransmissionSocketTest {

    @Test
    public void testSocket() throws Exception {
        try (DatagramSocket senderSocket = new RetransmissionDatagramSocket();
             DatagramSocket receiverSocket = new DatagramSocket()) {

            senderSocket.send(new DatagramPacket(new byte[32], 32, InetAddress.getLoopbackAddress(), receiverSocket.getLocalPort()));

            byte[] data = new byte[1024];
            DatagramPacket packet = new DatagramPacket(data, data.length);
            receiverSocket.receive(packet);

            receiverSocket.setSoTimeout(600);

            byte[] dataRetransmission = new byte[1024];
            DatagramPacket retransmissionPacket = new DatagramPacket(dataRetransmission, dataRetransmission.length);
            receiverSocket.receive(retransmissionPacket);

            assertArrayEquals(DataMessage.demarshalling(packet.getData()).getData(), DataMessage.demarshalling(retransmissionPacket.getData()).getData());
        }
    }

}

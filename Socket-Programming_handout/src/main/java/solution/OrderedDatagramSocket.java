package solution;

import exercise.DataMessage;

import java.io.IOException;
import java.net.*;
import java.util.Comparator;
import java.util.PriorityQueue;

public class OrderedDatagramSocket extends DatagramSocket {
    // Variables
    private int nextSendID = 0;
    private int nextExpectedID = 0;

    private final PriorityQueue<DataMessage> receiveBuffer = new PriorityQueue<>(
            Comparator.comparing(DataMessage::getID)
    );

    public OrderedDatagramSocket() throws SocketException {
        super();
    }

    public OrderedDatagramSocket(int port) throws SocketException {
        super(port);
    }

    public OrderedDatagramSocket(int port, InetAddress laddr) throws SocketException {
        super(port, laddr);
    }

    protected OrderedDatagramSocket(DatagramSocketImpl impl) {
        super(impl);
    }

    public OrderedDatagramSocket(SocketAddress bindaddr) throws SocketException {
        super(bindaddr);
    }

    @Override
    public void send(DatagramPacket datagramPacket) throws IOException {
        // TODO
    }

    @Override
    public void receive(DatagramPacket datagramPacket) throws IOException {
        // TODO
    }
}

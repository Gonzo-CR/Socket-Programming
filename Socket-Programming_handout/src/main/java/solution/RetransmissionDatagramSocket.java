package solution;

import exercise.DataMessage;

import java.io.IOException;
import java.net.*;

public class RetransmissionDatagramSocket extends DatagramSocket {
    private final int timeout = 500;
    // Variables

    public RetransmissionDatagramSocket() throws SocketException {
        super();
    }

    public RetransmissionDatagramSocket(int port) throws SocketException {
        super(port);
    }

    public RetransmissionDatagramSocket(int port, InetAddress laddr) throws SocketException {
        super(port, laddr);
    }

    protected RetransmissionDatagramSocket(DatagramSocketImpl impl) {
        super(impl);
    }

    public RetransmissionDatagramSocket(SocketAddress bindaddr) throws SocketException {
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

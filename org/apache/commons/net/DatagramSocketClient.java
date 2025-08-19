package org.apache.commons.net;

import java.net.DatagramSocket;
import java.net.SocketException;
import java.nio.charset.Charset;

/* loaded from: classes3.dex */
public abstract class DatagramSocketClient {
    public static final DatagramSocketFactory __DEFAULT_SOCKET_FACTORY = new DefaultDatagramSocketFactory();
    public Charset charset = Charset.defaultCharset();
    public DatagramSocket _socket_ = null;
    public int _timeout_ = 0;
    public boolean _isOpen_ = false;
    public DatagramSocketFactory _socketFactory_ = __DEFAULT_SOCKET_FACTORY;

    public boolean isOpen() {
        return this._isOpen_;
    }

    public void open() throws SocketException {
        DatagramSocket datagramSocketCreateDatagramSocket = this._socketFactory_.createDatagramSocket();
        this._socket_ = datagramSocketCreateDatagramSocket;
        datagramSocketCreateDatagramSocket.setSoTimeout(this._timeout_);
        this._isOpen_ = true;
    }

    public void setDefaultTimeout(int i) {
        this._timeout_ = i;
    }
}

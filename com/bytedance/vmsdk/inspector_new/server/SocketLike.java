package com.bytedance.vmsdk.inspector_new.server;

import android.net.LocalSocket;
import java.io.InputStream;
import java.io.OutputStream;

/* loaded from: classes40.dex */
public class SocketLike {
    public final LeakyBufferedInputStream mLeakyInput;
    public final LocalSocket mSocket;

    public InputStream getInput() {
        return this.mLeakyInput.leakBufferAndStream();
    }

    public OutputStream getOutput() {
        return this.mSocket.getOutputStream();
    }

    public SocketLike(SocketLike socketLike, LeakyBufferedInputStream leakyBufferedInputStream) {
        this(socketLike.mSocket, leakyBufferedInputStream);
    }

    public SocketLike(LocalSocket localSocket, LeakyBufferedInputStream leakyBufferedInputStream) {
        this.mSocket = localSocket;
        this.mLeakyInput = leakyBufferedInputStream;
    }
}

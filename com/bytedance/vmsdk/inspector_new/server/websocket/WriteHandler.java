package com.bytedance.vmsdk.inspector_new.server.websocket;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.BufferedOutputStream;
import java.io.IOException;
import java.io.OutputStream;

/* loaded from: classes40.dex */
public class WriteHandler {
    public final BufferedOutputStream mBufferedOutput;

    public WriteHandler(OutputStream outputStream) {
        this.mBufferedOutput = new BufferedOutputStream(outputStream, 1024);
    }

    public synchronized void write(Frame frame, WriteCallback writeCallback) {
        try {
            frame.writeTo(this.mBufferedOutput);
            this.mBufferedOutput.flush();
            writeCallback.onSuccess();
        } catch (IOException e) {
            CatcherTrace.reportThrowable(e, "c.b.vms.ins15.ser4.web3.WriteHandler", "wr", "java/io/IOException", ProfileManager.VERSION);
            writeCallback.onFailure(e);
        }
    }
}

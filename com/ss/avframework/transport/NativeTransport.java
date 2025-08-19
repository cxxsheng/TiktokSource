package com.ss.avframework.transport;

import android.util.AndroidRuntimeException;
import com.ss.avframework.engine.Transport;
import java.nio.Buffer;

/* loaded from: classes8.dex */
public class NativeTransport extends Transport {
    @Override // com.bytedance.velivepusher.engine.NativeObject
    public synchronized void release() {
        super.release();
    }

    public static boolean isNativeTransportInstence(Object obj) {
        return obj instanceof NativeTransport;
    }

    @Override // com.ss.avframework.engine.Transport
    public void registerFeedbackObserber(Transport.FeedbackObserver feedbackObserver) {
        throw new AndroidRuntimeException("Should not be here");
    }

    @Override // com.ss.avframework.engine.Transport
    public void unRegisterFeedbackObserber(Transport.FeedbackObserver feedbackObserver) {
        throw new AndroidRuntimeException("Should not be here");
    }

    @Override // com.ss.avframework.engine.Transport
    public void sendPacket(Buffer buffer, int i) {
        throw new AndroidRuntimeException("Should not be here");
    }
}

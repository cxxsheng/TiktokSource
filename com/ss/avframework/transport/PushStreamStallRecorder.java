package com.ss.avframework.transport;

import com.bytedance.velivepusher.engine.NativeObject;
import com.ss.avframework.utils.TEBundle;

/* loaded from: classes8.dex */
public class PushStreamStallRecorder extends NativeObject {
    public Listener mListener;

    public interface Listener {
        void onMessage(int i, int i2, long j, String str);
    }

    private native int nativeCreate(TEBundle tEBundle);

    private native void nativeSetAudioProfile(String str);

    private native void nativeStartRecorder();

    private native void nativeStopRecorder();

    public void start() {
        nativeStartRecorder();
    }

    public void stop() {
        nativeStopRecorder();
    }

    @Override // com.bytedance.velivepusher.engine.NativeObject
    public synchronized void release() {
        this.mListener = null;
        super.release();
    }

    public void setAudioProfile(String str) {
        nativeSetAudioProfile(str);
    }

    public PushStreamStallRecorder(TEBundle tEBundle, Listener listener) {
        this.mListener = listener;
        nativeCreate(tEBundle);
    }

    private void onMessage(int i, int i2, long j, String str) {
        Listener listener = this.mListener;
        if (listener != null) {
            listener.onMessage(i, i2, j, str);
        }
    }
}

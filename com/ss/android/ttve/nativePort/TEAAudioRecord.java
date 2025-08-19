package com.ss.android.ttve.nativePort;

import X.C0R6G;
import X.InterfaceC1763680vt5;
import X.InterfaceC1763810vtI;
import X.InterfaceC1763860vtN;
import android.os.Handler;
import com.ss.android.vesdk.VEAudioCaptureSettings;

/* loaded from: classes30.dex */
public class TEAAudioRecord implements InterfaceC1763860vtN {
    public static final String TAG = "TEAAudioRecord";
    public long mAudioCallbackHandle;
    public VEAudioCaptureSettings mAudioCaptureSettings;
    public InterfaceC1763810vtI mCallback;
    public long mHandle;

    public void dataCallback(byte[] bArr, int i) {
    }

    @Override // X.InterfaceC1763880vtP
    public int init(VEAudioCaptureSettings vEAudioCaptureSettings) {
        return 0;
    }

    public void release() {
    }

    @Override // X.InterfaceC1763880vtP
    public void release(Object obj) {
    }

    @Override // X.InterfaceC1763860vtN
    public void setAudioCallback(InterfaceC1763810vtI interfaceC1763810vtI) {
    }

    public void setAudioDevice(C0R6G c0r6g) {
    }

    @Override // X.InterfaceC1763860vtN
    public void setHandler(Handler handler) {
    }

    @Override // X.InterfaceC1763860vtN
    public void setNativeAudioDataCallback(InterfaceC1763680vt5 interfaceC1763680vt5) {
    }

    public int start() {
        return 0;
    }

    @Override // X.InterfaceC1763880vtP
    public int start(Object obj) {
        return 0;
    }

    public int stop() {
        return 0;
    }

    @Override // X.InterfaceC1763880vtP
    public int stop(Object obj) {
        return 0;
    }

    static {
        TENativeLibsLoader.loadRecorder();
    }
}

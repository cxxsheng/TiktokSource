package com.ss.android.ttve.nativePort;

import X.C0R6G;
import X.InterfaceC1763680vt5;
import X.InterfaceC1763810vtI;
import X.InterfaceC1763860vtN;
import android.os.Handler;
import com.ss.android.ttve.model.VEAudioDeviceType;
import com.ss.android.vesdk.VEAudioCaptureSettings;
import com.ss.android.vesdk.VEInfo;

/* loaded from: classes30.dex */
public class TEAudioCaptureInterface implements InterfaceC1763860vtN {
    public InterfaceC1763810vtI mCallback;
    public long mHandle;

    private native long nativeCreate(boolean z, boolean z2);

    private native int nativeDestroy(long j);

    private native int nativeInit(long j, int i, int i2, int i3, int i4);

    private native int nativeStart(long j);

    private native int nativeStop(long j);

    public void setAudioDevice(C0R6G c0r6g) {
    }

    @Override // X.InterfaceC1763860vtN
    public void setHandler(Handler handler) {
    }

    @Override // X.InterfaceC1763860vtN
    public void setNativeAudioDataCallback(InterfaceC1763680vt5 interfaceC1763680vt5) {
    }

    static {
        TENativeLibsLoader.loadRecorder();
    }

    public void release() {
        release(null);
    }

    public int start() {
        return start(null);
    }

    public int stop() {
        return stop(null);
    }

    @Override // X.InterfaceC1763860vtN
    public void setAudioCallback(InterfaceC1763810vtI interfaceC1763810vtI) {
        this.mCallback = interfaceC1763810vtI;
    }

    @Override // X.InterfaceC1763880vtP
    public int stop(Object obj) {
        return nativeStop(this.mHandle);
    }

    @Override // X.InterfaceC1763880vtP
    public void release(Object obj) {
        nativeDestroy(this.mHandle);
        this.mHandle = 0L;
    }

    @Override // X.InterfaceC1763880vtP
    public int start(Object obj) {
        int iNativeStart = nativeStart(this.mHandle);
        InterfaceC1763810vtI interfaceC1763810vtI = this.mCallback;
        if (interfaceC1763810vtI != null) {
            interfaceC1763810vtI.LIZ(VEInfo.TE_INFO_RECORD_AUDIO_CAPTURE_START, iNativeStart, "");
        }
        return iNativeStart;
    }

    @Override // X.InterfaceC1763880vtP
    public int init(VEAudioCaptureSettings vEAudioCaptureSettings) {
        boolean z;
        if (TESystemUtils.getOutputAudioDeviceType() == VEAudioDeviceType.WIRED.ordinal()) {
            z = true;
        } else {
            z = false;
        }
        long jNativeCreate = nativeCreate(vEAudioCaptureSettings.isEnableSysKaraoke(), z);
        this.mHandle = jNativeCreate;
        int iNativeInit = nativeInit(jNativeCreate, vEAudioCaptureSettings.getSampleRate(), vEAudioCaptureSettings.getChannel(), vEAudioCaptureSettings.getBitSamples(), vEAudioCaptureSettings.getFramesPerBuffer());
        InterfaceC1763810vtI interfaceC1763810vtI = this.mCallback;
        if (interfaceC1763810vtI != null) {
            interfaceC1763810vtI.LIZ(VEInfo.TE_INFO_RECORD_AUDIO_CAPTURE_INIT, iNativeInit, vEAudioCaptureSettings);
        }
        return iNativeInit;
    }

    public void onNativeExtCallback(int i, int i2) {
        InterfaceC1763810vtI interfaceC1763810vtI = this.mCallback;
        if (interfaceC1763810vtI != null) {
            int i3 = VEInfo.TE_ERROR_RECORD_AUDIO_CAPTURE;
            if (i == i3) {
                interfaceC1763810vtI.onError(i3, i2, "");
            } else {
                interfaceC1763810vtI.LIZ(i, i2, "");
            }
        }
    }
}

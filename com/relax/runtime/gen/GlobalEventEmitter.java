package com.relax.runtime.gen;

/* loaded from: classes16.dex */
public class GlobalEventEmitter {
    public final long LIZ;

    private native long nativeCreate(long j);

    private native void nativeDestroy(long j);

    private native void nativeaddListener(long j, String str, GlobalEventCallback globalEventCallback, String str2);

    private native void nativeremoveAllListeners(long j, String str);

    private native void nativeremoveListener(long j, String str, GlobalEventCallback globalEventCallback);

    private native void nativetrigger(long j, String str, Object obj);

    public GlobalEventEmitter() {
    }

    public GlobalEventEmitter(long j) {
        this.LIZ = nativeCreate(j);
    }

    public final void LIZIZ(String str, GlobalEventCallback globalEventCallback) {
        nativeremoveListener(this.LIZ, str, globalEventCallback);
    }

    public final void LIZJ(String str, Object obj) {
        nativetrigger(this.LIZ, str, obj);
    }

    public final void LIZ(String str, GlobalEventCallback globalEventCallback, Object obj) {
        nativeaddListener(this.LIZ, str, globalEventCallback, (String) obj);
    }
}
